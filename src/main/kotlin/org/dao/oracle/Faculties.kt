package org.dao.oracle

object Faculties {
    val core = listOf(
        FacultyContract("SOURCE", "Foundational assumptions and origin concepts"),
        FacultyContract("GENESIS", "Emergence, formation, and possibility"),
        FacultyContract("AETHER", "Relationships, resonance, and connected systems"),
        FacultyContract("LIBRARY", "Knowledge storage and provenance"),
        FacultyContract("ORACLE", "Evidence-aware synthesis and response"),
        FacultyContract("VERIFICATION", "Evidence classification and uncertainty"),
        FacultyContract("ASCENSION", "Reviewed, versioned learning")
    )

    val expanded = listOf(
        FacultyContract("COSMOLOGY", "Cosmological models and evidence status"),
        FacultyContract("ARCHETYPE", "Recurring symbolic patterns"),
        FacultyContract("HARMONY", "Balance, trade-offs, and relationships"),
        FacultyContract("DREAMSCAPE", "Plural, non-clinical symbolic interpretation"),
        FacultyContract("MEMORY", "Consented, reviewable continuity", requiresConsent = true),
        FacultyContract("CREATION_LAB", "Creative concept generation"),
        FacultyContract("SENTINEL", "Security and authorization enforcement"),
        FacultyContract("EVOLUTION", "Versioned improvement proposals"),
        FacultyContract("MULTIVERSE", "Comparison of hypothetical models"),
        FacultyContract("GENESIS_ENGINE", "Approved concepts into structured plans")
    )

    fun all(): List<FacultyContract> = core + expanded
}
