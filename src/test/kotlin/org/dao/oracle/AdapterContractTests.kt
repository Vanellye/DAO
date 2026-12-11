package org.dao.oracle

import kotlin.test.*

class AdapterContractTests {
 private fun contract(id:String="mock-library",enabled:Boolean=false,ops:Set<Permission> = setOf(Permission.READ_LIBRARY,Permission.WRITE_LIBRARY)) =
  AdapterContract(id,"0.1",dataDirection=AdapterDataDirection.BIDIRECTIONAL,allowedOperations=ops,requiresConsent=true,enabledByDefault=enabled)

 @Test fun adaptersAreDisabledByDefault(){
  val registry=AdapterRegistry();registry.register(contract(),DaoAdapter{"ok"})
  assertIs<AdapterOutcome.Rejected>(registry.dispatch(AdapterInvocation("mock-library",Permission.READ_LIBRARY,"{}")))
 }
 @Test fun explicitApprovalEnablesOnlyLocalMock(){
  val registry=AdapterRegistry();registry.register(contract(),DaoAdapter{"read:${it.payload}"})
  assertFalse(registry.enable("mock-library",false));assertTrue(registry.enable("mock-library",true))
  assertEquals(AdapterOutcome.Accepted("mock-library","read:fixture"),registry.dispatch(AdapterInvocation("mock-library",Permission.READ_LIBRARY,"fixture")))
 }
 @Test fun writesRequireExplicitConsent(){
  val registry=AdapterRegistry();registry.register(contract(enabled=true),DaoAdapter{"written"})
  assertIs<AdapterOutcome.Rejected>(registry.dispatch(AdapterInvocation("mock-library",Permission.WRITE_LIBRARY,"data")))
  assertIs<AdapterOutcome.Accepted>(registry.dispatch(AdapterInvocation("mock-library",Permission.WRITE_LIBRARY,"data",true)))
 }
 @Test fun outOfScopeAndGovernanceOperationsAreRejected(){
  val registry=AdapterRegistry();registry.register(contract(enabled=true),DaoAdapter{"should-not-run"})
  assertIs<AdapterOutcome.Rejected>(registry.dispatch(AdapterInvocation("mock-library",Permission.PROPOSE_LEARNING,"proposal")))
  assertFailsWith<IllegalArgumentException>{contract(ops=setOf(Permission.MODIFY_GOVERNANCE))}
 }
 @Test fun externalAdaptersCannotBeEnabledOrDispatched(){
  val registry=AdapterRegistry()
  val external=AdapterContract("future-http","0.1",AdapterTransport.EXTERNAL,AdapterDataDirection.OUTBOUND,setOf(Permission.READ_LIBRARY),enabledByDefault=true)
  registry.register(external,DaoAdapter{"must-not-run"})
  assertFalse(registry.enable("future-http",true))
  assertIs<AdapterOutcome.Rejected>(registry.dispatch(AdapterInvocation("future-http",Permission.READ_LIBRARY,"{}")))
 }
 @Test fun invalidContractsAndDuplicateIdsAreRejected(){
  assertFailsWith<IllegalArgumentException>{AdapterContract("","0.1",dataDirection=AdapterDataDirection.INBOUND,allowedOperations=setOf(Permission.READ_LIBRARY))}
  assertFailsWith<IllegalArgumentException>{AdapterContract("bad-timeout","0.1",dataDirection=AdapterDataDirection.INBOUND,allowedOperations=setOf(Permission.READ_LIBRARY),timeoutMillis=0)}
  val registry=AdapterRegistry();registry.register(contract(),DaoAdapter{"one"})
  assertFailsWith<IllegalArgumentException>{registry.register(contract(),DaoAdapter{"two"})}
  assertNotNull(registry.contract("mock-library"))
 }
 @Test fun adapterFailuresReturnBoundedRejection(){
  val registry=AdapterRegistry();registry.register(contract(enabled=true),DaoAdapter{error("private detail")})
  assertEquals(AdapterOutcome.Rejected("Adapter invocation failed: IllegalStateException"),registry.dispatch(AdapterInvocation("mock-library",Permission.READ_LIBRARY,"{}")))
 }
 @Test fun disableRevokesFutureInvocations(){
  val registry=AdapterRegistry();registry.register(contract(enabled=true),DaoAdapter{"ok"});registry.disable("mock-library")
  assertIs<AdapterOutcome.Rejected>(registry.dispatch(AdapterInvocation("mock-library",Permission.READ_LIBRARY,"{}")))
 }
}
