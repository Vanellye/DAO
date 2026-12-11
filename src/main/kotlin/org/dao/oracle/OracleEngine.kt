package org.dao.oracle

class KnowledgeLibrary {
    private val records = linkedMapOf<String, KnowledgeRecord>()

    fun add(record: KnowledgeRecord) {
        require(record.id.isNotBlank()) { "Record ID is required" }
        require(record.source.isNotBlank()) { "Provenance source is required" }
        require(record.id !in records) { "Duplicate record ID: ${record.id}" }
        records[record.id] = record
    }

    fun search(query: String): List<KnowledgeRecord> {
        val terms = query.lowercase().split(Regex("\\W+")).filter(String::isNotBlank).toSet()
        if (terms.isEmpty()) return emptyList()
        return records.values.filter { record ->
            val haystack = "${record.title} ${record.content}".lowercase()
            terms.any(haystack::contains)
        }
    }

    fun get(id: String): KnowledgeRecord? = records[id]
}

class VerificationGate {
    fun validate(record: KnowledgeRecord): Boolean =
        record.id.isNotBlank() && record.source.isNotBlank() && record.content.isNotBlank()

    fun classify(records: List<KnowledgeRecord>): EpistemicClass =
        records.map { it.epistemicClass }.distinct().singleOrNull() ?: EpistemicClass.UNKNOWN
}

class OracleEngine(
    private val library: KnowledgeLibrary,
    private val verification: VerificationGate = VerificationGate()
) {
    fun answer(request: OracleRequest): OracleResponse {
        require(request.question.isNotBlank()) { "Question must not be blank" }
        val matches = library.search(request.question)
            .filter(verification::validate)
            .filter { request.mode == null || it.epistemicClass == request.mode }

        if (matches.isEmpty()) {
            return OracleResponse(
                answer = "No supporting knowledge records were found. Treat any further exploration as a hypothesis, not an established conclusion.",
                epistemicClass = EpistemicClass.UNKNOWN,
                supportingRecordIds = emptyList(),
                uncertainty = "High: the library contains no matching, validated records."
            )
        }

        val classes = matches.map { it.epistemicClass }.distinct()
        val epistemic = if (classes.size == 1) classes.first() else EpistemicClass.UNKNOWN
        val summary = matches.joinToString("\n") { "- ${it.title}: ${it.content}" }
        return OracleResponse(
            answer = "Relevant library material:\n$summary",
            epistemicClass = epistemic,
            supportingRecordIds = matches.map { it.id },
            uncertainty = if (classes.size > 1) {
                "Mixed epistemic classes; do not collapse them into a single factual claim."
            } else {
                "Records are retrieved, not independently proven by retrieval."
            },
            interpretationLabel = if (epistemic == EpistemicClass.SYMBOLIC) "Symbolic interpretation" else null
        )
    }
}
