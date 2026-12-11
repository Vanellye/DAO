package org.dao.oracle

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class DaoTests {
 @Test fun registersAllSeventeenFaculties(){ assertEquals(17,Faculties.all().size); assertEquals(7,Faculties.core.size); assertEquals(10,Faculties.expanded.size); assertEquals(17,Faculties.all().map{it.id}.distinct().size) }
 @Test fun libraryRequiresProvenanceAndRejectsDuplicates(){
  val library=KnowledgeLibrary(); val record=KnowledgeRecord("K1","Creation","A philosophical model",EpistemicClass.PHILOSOPHICAL,"spec:test"); library.add(record)
  assertFailsWith<IllegalArgumentException>{library.add(record)}
  assertFailsWith<IllegalArgumentException>{library.add(record.copy(id="K2",source=""))}
  assertFailsWith<IllegalArgumentException>{library.add(record.copy(id="",source="spec:test"))}
 }
 @Test fun unknownQuestionDoesNotInventAnAnswer(){
  val response=OracleEngine(KnowledgeLibrary()).answer(OracleRequest("What is beyond the library?"))
  assertEquals(EpistemicClass.UNKNOWN,response.epistemicClass); assertTrue(response.supportingRecordIds.isEmpty()); assertTrue(response.uncertainty.contains("High"))
 }
 @Test fun blankOracleQuestionIsRejected(){ assertFailsWith<IllegalArgumentException>{OracleEngine(KnowledgeLibrary()).answer(OracleRequest("  "))} }
 @Test fun mixedEpistemicClassesRemainMixed(){
  val library=KnowledgeLibrary()
  library.add(KnowledgeRecord("E1","Creation evidence","creation observation",EpistemicClass.EMPIRICAL,"source:paper"))
  library.add(KnowledgeRecord("S1","Creation symbol","creation archetype",EpistemicClass.SYMBOLIC,"source:myth"))
  val response=OracleEngine(library).answer(OracleRequest("creation"))
  assertEquals(EpistemicClass.UNKNOWN,response.epistemicClass); assertTrue(response.uncertainty.contains("Mixed")); assertEquals(setOf("E1","S1"),response.supportingRecordIds.toSet())
 }
 @Test fun nullBoundaryDeniesGovernanceAndUnconsentedWrites(){
  val boundary=NullBoundary(mapOf("adapter-a" to Permission.entries.toSet()))
  assertFalse(boundary.authorize(AdapterRequest("adapter-a",Permission.MODIFY_GOVERNANCE,true)))
  assertFalse(boundary.authorize(AdapterRequest("adapter-a",Permission.WRITE_LIBRARY,false)))
  assertTrue(boundary.authorize(AdapterRequest("adapter-a",Permission.READ_LIBRARY)))
  assertFalse(NullBoundary().authorize(AdapterRequest("unknown",Permission.READ_LIBRARY)))
 }
 @Test fun knowledgeGraphRequiresDistinctEndpointsAndProvenance(){
  val graph=KnowledgeGraph(); val edge=KnowledgeEdge("A","B",RelationType.SUPPORTS,"fixture:source-1"); graph.connect(edge); graph.connect(edge)
  assertEquals(1,graph.allEdges().size); assertEquals(listOf(edge),graph.outgoing("A"))
  assertFailsWith<IllegalArgumentException>{graph.connect(edge.copy(fromId="A",toId="A"))}
  assertFailsWith<IllegalArgumentException>{graph.connect(edge.copy(provenance=" "))}
  assertFailsWith<IllegalArgumentException>{graph.connect(edge.copy(fromId=" "))}
 }
 @Test fun dreamscapeReturnsPluralCaveatedReadings(){
  val readings=DreamscapeInterpreter().interpret(listOf("river","threshold","river"))
  assertEquals(3,readings.size); assertEquals(3,readings.map{it.label}.distinct().size); assertTrue(readings.all{it.caveat.isNotBlank()}); assertTrue(readings.last().caveat.contains("not evidence"))
 }
 @Test fun emptyDreamscapeInputMakesNoInference(){
  val reading=DreamscapeInterpreter().interpret(listOf(" ","")).single()
  assertEquals("Open inquiry",reading.label); assertTrue(reading.caveat.contains("No inference"))
 }
 @Test fun creationLabRequiresPurposeAndRequiresReview(){
  val proposal=CreationLab().propose(" Seed "," Explore an idea ",listOf(" assumption "," "))
  assertEquals("Seed",proposal.title); assertEquals("Explore an idea",proposal.purpose); assertEquals(listOf("assumption"),proposal.assumptions); assertTrue(proposal.reviewRequired)
  assertFailsWith<IllegalArgumentException>{CreationLab().propose("","purpose",emptyList())}
  assertFailsWith<IllegalArgumentException>{CreationLab().propose("title"," ",emptyList())}
 }
 @Test fun auditLedgerSequencesEventsAndReturnsDetachedSnapshot(){
  val ledger=AuditLedger(); val first=ledger.record("reviewer","proposal","created"); val snapshot=ledger.snapshot(); val second=ledger.record("reviewer","approval","pending")
  assertEquals(1L,first.sequence); assertEquals(2L,second.sequence); assertEquals(1,snapshot.size); assertEquals(2,ledger.snapshot().size)
  assertFailsWith<IllegalArgumentException>{ledger.record("","action","outcome")}
 }
 @Test fun orchestratorBoundsWorkAndDefersExternalTasks(){
  val tasks=(1..6).map{WaveTask("T$it","task $it")}+WaveTask("NET","external integration",true)
  val result=WaveOrchestrator().plan(WaveCadence.PULSE,tasks)
  assertEquals(listOf("T1","T2"),result.accepted); assertEquals(setOf("T3","T4","T5","T6","NET"),result.deferred.toSet()); assertTrue(result.note.contains("disabled"))
 }
 @Test fun orchestratorRejectsDuplicateTaskIds(){
  assertFailsWith<IllegalArgumentException>{WaveOrchestrator().plan(WaveCadence.STANDARD,listOf(WaveTask("same","one"),WaveTask("same","two")))}
 }
 @Test fun orchestratorHonorsEveryCadenceCap(){
  val tasks=(1..20).map{WaveTask("T$it","task $it")}
  WaveCadence.entries.forEach{cadence->val result=WaveOrchestrator().plan(cadence,tasks);assertEquals(cadence.maxWorkItems,result.accepted.size);assertEquals(20-cadence.maxWorkItems,result.deferred.size)}
 }
}
