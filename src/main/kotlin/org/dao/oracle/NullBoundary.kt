package org.dao.oracle

enum class Permission { READ_LIBRARY, PROPOSE_LEARNING, WRITE_LIBRARY, MODIFY_GOVERNANCE }

data class AdapterRequest(
    val adapterId: String,
    val operation: Permission,
    val consentGranted: Boolean = false
)

class NullBoundary(
    private val allowedAdapters: Map<String, Set<Permission>> = emptyMap()
) {
    fun authorize(request: AdapterRequest): Boolean {
        val allowed = allowedAdapters[request.adapterId]?.contains(request.operation) == true
        if (!allowed) return false
        if (request.operation == Permission.MODIFY_GOVERNANCE) return false
        if (request.operation == Permission.WRITE_LIBRARY && !request.consentGranted) return false
        return true
    }
}
