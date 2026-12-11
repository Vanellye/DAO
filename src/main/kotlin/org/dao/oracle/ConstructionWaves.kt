package org.dao.oracle

/** Cadence profiles describe review depth, not radio/EM exposure or magical frequencies. */
enum class WaveCadence(val reviewDepth: Int, val maxWorkItems: Int) {
    PULSE(1, 2), RAPID(2, 4), STANDARD(3, 8), DEEP(5, 12), CONTINUOUS_REVIEW(5, 4)
}

enum class RelationType { SUPPORTS, CONTRADICTS, DERIVES_FROM, SYMBOLICALLY_RESEMBLES }

data class KnowledgeEdge(
    val fromId: String,
    val toId: String,
    val relation: RelationType,
    val provenance: String
)

class KnowledgeGraph {
    private val edges = linkedSetOf<KnowledgeEdge>()
    fun connect(edge: KnowledgeEdge) {
        require(edge.fromId.isNotBlank() && edge.toId.isNotBlank())
        require(edge.fromId != edge.toId) { "Self-edges are not accepted" }
        require(edge.provenance.isNotBlank()) { "Relationship provenance is required" }
        edges.add(edge)
    }
    fun outgoing(id: String): List<KnowledgeEdge> = edges.filter { it.fromId == id }
    fun allEdges(): List<KnowledgeEdge> = edges.toList()
}

data class InterpretationHypothesis(val label: String, val reading: String, val caveat: String)

class DreamscapeInterpreter {
    /** Returns plural symbolic readings; never a diagnosis, prediction, or factual claim. */
    fun interpret(symbols: List<String>): List<InterpretationHypothesis> {
        val clean = symbols.map(String::trim).filter(String::isNotBlank).distinct()
        if (clean.isEmpty()) return listOf(
            InterpretationHypothesis("Open inquiry", "No symbols were supplied; invite the user to describe what matters to them.", "No inference is justified.")
        )
        val subject = clean.joinToString(", ")
        return listOf(
            InterpretationHypothesis("Personal association", "Explore what $subject mean to the person describing them.", "Meaning is individual and context-dependent."),
            InterpretationHypothesis("Cultural motif", "Compare $subject with motifs in relevant cultural or literary traditions.", "Traditions differ; no single reading is universal."),
            InterpretationHypothesis("Creative metaphor", "Use $subject as prompts for a story, image, or reflective exercise.", "This is imaginative exploration, not evidence or prediction.")
        )
    }
}

data class CreationProposal(val title: String, val purpose: String, val assumptions: List<String>, val reviewRequired: Boolean = true)

class CreationLab {
    fun propose(title: String, purpose: String, assumptions: List<String>): CreationProposal {
        require(title.isNotBlank() && purpose.isNotBlank())
        return CreationProposal(title.trim(), purpose.trim(), assumptions.map(String::trim).filter(String::isNotBlank))
    }
}

data class AuditEvent(val sequence: Long, val actor: String, val action: String, val outcome: String)

class AuditLedger {
    private val events = mutableListOf<AuditEvent>()
    fun record(actor: String, action: String, outcome: String): AuditEvent {
        require(actor.isNotBlank() && action.isNotBlank() && outcome.isNotBlank())
        val event = AuditEvent((events.lastOrNull()?.sequence ?: 0L) + 1L, actor, action, outcome)
        events.add(event)
        return event
    }
    fun snapshot(): List<AuditEvent> = events.toList()
}

data class WaveTask(val id: String, val description: String, val requiresExternalAccess: Boolean = false)
data class WaveResult(val cadence: WaveCadence, val accepted: List<String>, val deferred: List<String>, val note: String)

class WaveOrchestrator(private val boundary: NullBoundary = NullBoundary()) {
    /** Deterministic, bounded planning only. It does not launch background jobs or fetch the network. */
    fun plan(cadence: WaveCadence, tasks: List<WaveTask>): WaveResult {
        require(tasks.map { it.id }.distinct().size == tasks.size) { "Wave task IDs must be unique" }
        val eligible = tasks.filterNot { it.requiresExternalAccess }
        val accepted = eligible.take(cadence.maxWorkItems).map { it.id }
        val deferred = tasks.map { it.id }.filterNot(accepted::contains)
        return WaveResult(
            cadence,
            accepted,
            deferred,
            "Bounded local plan only; external access, autonomous mutation, and background execution remain disabled."
        )
    }
}
