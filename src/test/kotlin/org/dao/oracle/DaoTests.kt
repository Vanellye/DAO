package org.dao.oracle

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DaoTests {
    @Test fun registersAllSeventeenFaculties() {
        assertEquals(17, Faculties.all().size)
        assertEquals(7, Faculties.core.size)
        assertEquals(10, Faculties.expanded.size)
    }

    @Test fun libraryRequiresProvenanceAndRejectsDuplicates() {
        val library = KnowledgeLibrary()
        val record = KnowledgeRecord("K1", "Creation", "A philosophical model", EpistemicClass.PHILOSOPHICAL, "spec:test")
        library.add(record)
        kotlin.test.assertFailsWith<IllegalArgumentException> { library.add(record) }
        kotlin.test.assertFailsWith<IllegalArgumentException> {
            library.add(record.copy(id = "K2", source = ""))
        }
    }

    @Test fun unknownQuestionDoesNotInventAnAnswer() {
        val engine = OracleEngine(KnowledgeLibrary())
        val response = engine.answer(OracleRequest("What is beyond the library?"))
        assertEquals(EpistemicClass.UNKNOWN, response.epistemicClass)
        assertTrue(response.supportingRecordIds.isEmpty())
        assertTrue(response.uncertainty.contains("High"))
    }

    @Test fun mixedEpistemicClassesRemainMixed() {
        val library = KnowledgeLibrary()
        library.add(KnowledgeRecord("E1", "Creation evidence", "creation observation", EpistemicClass.EMPIRICAL, "source:paper"))
        library.add(KnowledgeRecord("S1", "Creation symbol", "creation archetype", EpistemicClass.SYMBOLIC, "source:myth"))
        val response = OracleEngine(library).answer(OracleRequest("creation"))
        assertEquals(EpistemicClass.UNKNOWN, response.epistemicClass)
        assertTrue(response.uncertainty.contains("Mixed"))
    }

    @Test fun nullBoundaryDeniesGovernanceAndUnconsentedWrites() {
        val boundary = NullBoundary(mapOf("adapter-a" to Permission.entries.toSet()))
        assertFalse(boundary.authorize(AdapterRequest("adapter-a", Permission.MODIFY_GOVERNANCE, true)))
        assertFalse(boundary.authorize(AdapterRequest("adapter-a", Permission.WRITE_LIBRARY, false)))
        assertTrue(boundary.authorize(AdapterRequest("adapter-a", Permission.READ_LIBRARY)))
    }
}
