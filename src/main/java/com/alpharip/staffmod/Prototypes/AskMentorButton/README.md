# Ask Mentor Button — Prototype

## Purpose
A standalone, local prototype for creating and managing structured mentor requests. It expands the original idea's request creation and immutable snapshot API without assuming how Alpha authenticates users or grants Trial Moderator/mentor access.

## Included
- Compatibility facade preserving `NAME`, `CATEGORY`, `STATUS`, `REQUIRED_ACCESS`, `create(id, author, question)`, and `snapshot()`.
- Immutable request model and explicit lifecycle states: OPEN, CLAIMED, ANSWERED, CLOSED.
- Input validation and duplicate-ID protection.
- Repository interface with a process-local in-memory implementation.
- Service methods for creating, claiming, answering, closing, and retrieving requests.
- Separate access-policy contract and a deny-by-default placeholder while actual permissions remain unconfirmed.
- Status/text filtering, request summaries, settings, formatting, and event model.

## Lifecycle
1. A request is created with an ID, author label, and question.
2. An open request may be claimed by a mentor.
3. Only the assigned mentor ID can answer a claimed request in this local service.
4. A request may be closed.
5. Search and summary helpers expose local snapshots.

## Important boundaries
- The original source marks required access as `Unconfirmed`. This prototype does not decide which Alpha rank can ask, claim, answer, or close requests.
- The access-policy interface and deny-by-default placeholder are reference boundaries only; they are not wired into the local service. The prototype does not authenticate or authorize any actor, and must not be used as a live staff permission system.
- No actual button, GUI, chat delivery, notifications, mentor discovery, live account lookup, or Forge event integration is connected.
- Storage is process-local and is lost when the process ends.
- No Supabase, network calls, credentials, migrations, production registration, AlphaClient Core, `development`, or Alpha Launcher changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.

## Package
`com.alpharip.staffmod.askmentorbutton`
