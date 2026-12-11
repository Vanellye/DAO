package org.dao.oracle

/** Local/mock-only adapter surface. EXTERNAL transports are described but cannot execute in v0.2. */
enum class AdapterTransport { LOCAL_MOCK, EXTERNAL }
enum class AdapterDataDirection { INBOUND, OUTBOUND, BIDIRECTIONAL }

data class AdapterContract(
 val adapterId:String,val version:String,val transport:AdapterTransport=AdapterTransport.LOCAL_MOCK,
 val dataDirection:AdapterDataDirection,val allowedOperations:Set<Permission>,
 val requiresConsent:Boolean=true,val enabledByDefault:Boolean=false,val timeoutMillis:Long=2000
){
 init{
  require(adapterId.isNotBlank()){"Adapter ID is required"}
  require(version.isNotBlank()){"Adapter version is required"}
  require(allowedOperations.isNotEmpty()){"At least one operation must be declared"}
  require(timeoutMillis in 1..30000){"Timeout must be between 1 and 30000 ms"}
  require(Permission.MODIFY_GOVERNANCE !in allowedOperations){"Adapters cannot declare governance mutation"}
 }
}

data class AdapterInvocation(val adapterId:String,val operation:Permission,val payload:String,val consentGranted:Boolean=false)
sealed class AdapterOutcome{
 data class Accepted(val adapterId:String,val output:String):AdapterOutcome()
 data class Rejected(val reason:String):AdapterOutcome()
}
/** Implementations receive only an explicit invocation; no ambient DAO service handles are exposed. */
fun interface DaoAdapter{fun invoke(invocation:AdapterInvocation):String}

class AdapterRegistry{
 private data class Entry(val contract:AdapterContract,val adapter:DaoAdapter)
 private val entries=linkedMapOf<String,Entry>()
 private val enabled=mutableSetOf<String>()

 fun register(contract:AdapterContract,adapter:DaoAdapter){
  require(contract.adapterId !in entries){"Duplicate adapter ID: ${contract.adapterId}"}
  entries[contract.adapterId]=Entry(contract,adapter)
  if(contract.enabledByDefault&&contract.transport==AdapterTransport.LOCAL_MOCK)enabled.add(contract.adapterId)
 }
 /** External adapters remain disabled in v0.2 even if caller supplies approval. */
 fun enable(adapterId:String,humanApproved:Boolean):Boolean{
  val entry=entries[adapterId]?:return false
  if(!humanApproved||entry.contract.transport!=AdapterTransport.LOCAL_MOCK)return false
  enabled.add(adapterId);return true
 }
 fun disable(adapterId:String){enabled.remove(adapterId)}
 fun contract(adapterId:String):AdapterContract?=entries[adapterId]?.contract
 fun dispatch(invocation:AdapterInvocation):AdapterOutcome{
  val entry=entries[invocation.adapterId]?:return AdapterOutcome.Rejected("Unknown adapter")
  val contract=entry.contract
  if(contract.transport!=AdapterTransport.LOCAL_MOCK)return AdapterOutcome.Rejected("External adapters are not executable in v0.2")
  if(invocation.adapterId !in enabled)return AdapterOutcome.Rejected("Adapter is disabled")
  if(invocation.operation !in contract.allowedOperations)return AdapterOutcome.Rejected("Operation is outside the declared scope")
  if(invocation.operation==Permission.MODIFY_GOVERNANCE)return AdapterOutcome.Rejected("Governance mutation is prohibited")
  if(contract.requiresConsent&&invocation.operation in setOf(Permission.WRITE_LIBRARY,Permission.PROPOSE_LEARNING)&&!invocation.consentGranted)
   return AdapterOutcome.Rejected("Explicit operation consent is required")
  return try{AdapterOutcome.Accepted(contract.adapterId,entry.adapter.invoke(invocation))}
  catch(failure:Exception){AdapterOutcome.Rejected("Adapter invocation failed: ${failure::class.simpleName}")}
 }
}
