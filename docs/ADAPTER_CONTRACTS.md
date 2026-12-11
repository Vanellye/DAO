# DAO v0.2 Adapter Contracts

## Scope
This release defines local/mock adapter contracts only. It does not connect to networks, other repositories, accounts, devices, or external services.

## Contract fields
Each adapter declares a stable ID and version, transport class, data direction, explicit operation allowlist, consent requirement, disabled-by-default setting, and bounded timeout metadata.

## Authorization sequence
1. Resolve a registered adapter ID.
2. Confirm it is enabled.
3. Reject EXTERNAL transport in v0.2.
4. Check the requested operation against the declared allowlist.
5. Reject governance mutation unconditionally.
6. Require operation-specific consent for library writes and learning proposals.
7. Invoke only the registered local adapter implementation.
8. Convert implementation exceptions into bounded rejection results.

## Security constraints
- No ambient filesystem, network, credential, or DAO service handles are provided to adapter implementations.
- No adapter may mutate DAO governance.
- External adapters cannot be activated or dispatched in v0.2, even if metadata says enabled by default.
- Timeout metadata is declarative in this release; synchronous local mocks are not preemptively interrupted. Future asynchronous runners must enforce cancellation at the execution boundary.
- Registration is in-memory and does not persist trust.
- A consent boolean is a call-level gate, not a full consent ledger. Production consent must bind user, purpose, scope, operation, timestamp, expiry, and revocation state.

## Future adapter release gate
External transport requires a separately authorized milestone with a threat model, secret handling outside source control, network allowlists, request signing where applicable, timeout/cancellation enforcement, audit persistence, consent revocation, and isolated integration tests.
