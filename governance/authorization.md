# Authorization Model

- External adapters are disabled by default.
- Each adapter must be explicitly allowlisted with named operations.
- Library writes require explicit, operation-specific consent.
- Governance mutation is denied to adapters.
- Missing identity, scope, or consent fails closed.
- Consent must be revocable and auditable before persistent integrations are enabled.
