# HooshMan Remote Bridge — Architecture and Security Plan

Status: design baseline (not yet deployed)

## Goal

Allow an explicitly enrolled HooshMan Android device to receive narrowly-scoped tasks from a remote MCP service and return results, without exposing an inbound port on the phone.

## Selected deployment shape

- Cloud edge: Cloudflare Worker serving the remote MCP endpoint over HTTPS.
- Per-device mailbox: Cloudflare Durable Object with SQLite storage, keyed by a random device identifier.
- Android transport: HooshMan-initiated outbound HTTPS long-poll/poll requests. No public listener on Android.
- ChatGPT integration: remote MCP over Streamable HTTP, with OAuth-based authorization where supported by the selected ChatGPT surface.
- Existing Termux MCP remains a separate local integration. The cloud bridge must not expose the Termux endpoint or arbitrary shell access.

Cloudflare is the initial implementation target because it supports HTTPS Workers and Durable Objects and has a documented Free plan. Actual usage, limits, and any paid requirements must be checked in the account before deployment.

## Security model (v1)

1. TLS 1.2+ / HTTPS for every network hop; reject cleartext URLs.
2. Separate credentials for ChatGPT-to-relay authorization and device-to-relay authentication.
3. Device enrollment uses a short-lived, single-use pairing code. The resulting device credential is generated randomly, stored in Android Keystore-backed storage, and can be revoked.
4. The relay stores only bounded, short-lived task envelopes and results. Add expiry, maximum payload size, request rate limits, replay protection, and per-device isolation.
5. The relay must not accept arbitrary shell commands, arbitrary URLs, or arbitrary tool names.
6. Tools are allowlisted and schema-validated. Read-only device diagnostics are the first enabled capability.
7. Mutating operations remain disabled until a separate per-tool approval and explicit confirmation flow is implemented in HooshMan.
8. Audit events contain task IDs, tool IDs, timestamps, and outcomes only; avoid recording message bodies or personal content.
9. Disconnect/revoke must immediately stop task delivery to the device.
10. No cloud bridge starts automatically after installation. The user must explicitly enable it and accept the data-flow disclosure.

### Important encryption distinction

V1 provides transport encryption (HTTPS/TLS) and encrypted-at-rest storage for relay secrets and persisted data where supported by the platform. The relay must process MCP tool arguments to route and validate tasks, so this version is **not end-to-end encrypted against the relay operator**. Do not describe it as E2EE. True end-to-end payload encryption would require a compatible client-side key exchange and encryption/decryption on both the ChatGPT-side client and HooshMan; ordinary ChatGPT custom MCP calls do not provide that device-specific cryptographic client automatically.

## Protocol outline

### Device enrollment
- User enables Remote Bridge in HooshMan.
- HooshMan requests a short-lived pairing code from the relay using a one-time bootstrap flow.
- User completes the pairing step in the authorized MCP account/app.
- Relay binds the resulting device identity to a new random device credential.
- HooshMan stores the credential using Android Keystore-backed encryption.
- Pairing code expires quickly and cannot be reused.

### Device channel
- Device opens an authenticated outbound HTTPS request to fetch the next pending task.
- Relay returns either a bounded task envelope or an empty/heartbeat response.
- Device validates task ID, expiry, protocol version, tool ID, and JSON schema before execution.
- Device posts a bounded result with the same task ID and idempotency key.
- Relay marks the task completed and exposes the result to the requesting MCP session.
- Device retries use exponential backoff with jitter and never replay an expired task.

### Initial allowlisted tools
- `device_status`: Android model/version and HooshMan bridge status.
- `battery_status`: battery percentage, charging state, temperature, health.
- `storage_status`: aggregate free/total storage only.
- `network_status`: connection type and connectivity state, no traffic capture.
- `list_installed_apps`: defer until privacy review and user opt-in.

No arbitrary terminal, SMS sending, calls, file deletion, app installation, or settings mutation is included in the first milestone.

## Delivery milestones

1. **Design baseline:** this document, threat model, protocol, and explicit encryption claims.
2. **Relay service:** Worker + Durable Object, authentication boundaries, task queue, expiry, replay/idempotency tests, MCP Streamable HTTP endpoint.
3. **Android client:** opt-in settings, pairing UX, Keystore credential storage, foreground/background lifecycle, polling and result submission.
4. **Read-only tools:** connect a small allowlist to existing HooshMan/Android service implementations.
5. **Safety gates:** per-tool approval, confirmation UI for mutations, local audit history, disconnect and revoke.
6. **Integration validation:** MCP Inspector and ChatGPT connection tests, Android CI, and real-device testing.

## ChatGPT availability constraint

A public remote MCP endpoint does not by itself guarantee that every ChatGPT account or client can connect to it. OpenAI's current ChatGPT help documentation describes custom MCP server connections as available on ChatGPT Business and Enterprise/Edu on the web, with workspace permissions applying. Confirm account eligibility and the current connection UI before promising direct use from a particular account. The OpenAI API Responses API can also call remote MCP servers, but that is a separate API integration and is not the same as connecting this ChatGPT conversation.

## Privacy and release requirements

Before enabling the feature in a release:
- Update the privacy policy to explain the optional relay data flow, categories of data, retention, hosting provider, and revocation.
- Add an in-app opt-in screen that names the relay host and describes exactly what leaves the device.
- Keep the bridge off by default.
- Never silently upload chat history, documents, microphone audio, images, or model data.
- Add a user-visible disconnect and credential-revocation action.
- Verify that disabling the bridge stops background traffic.

## Non-goals

- Exposing the phone's localhost MCP server to the public Internet.
- Running model-generated shell commands.
- Bypassing Android permission prompts, scoped storage, or OS security boundaries.
- Claiming end-to-end encryption in v1.
