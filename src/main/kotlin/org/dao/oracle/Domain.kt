package org.dao.oracle

enum class EpistemicClass {
    EMPIRICAL, LOGICAL, PHILOSOPHICAL, SYMBOLIC, IMAGINATIVE, UNKNOWN
}

data class KnowledgeRecord(
    val id: String,
    val title: String,
    val content: String,
    val epistemicClass: EpistemicClass,
    val source: String,
    val reviewed: Boolean = false
)

data class OracleRequest(val question: String, val mode: EpistemicClass? = null)

data class OracleResponse(
    val answer: String,
    val epistemicClass: EpistemicClass,
    val supportingRecordIds: List<String>,
    val uncertainty: String,
    val interpretationLabel: String? = null
)

data class FacultyContract(
    val id: String,
    val responsibility: String,
    val mayWriteGovernance: Boolean = false,
    val requiresConsent: Boolean = false
)
