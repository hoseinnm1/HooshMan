# HooshMan Autonomous Development Brief

This file is the operating brief for the HooshMan project agent (Dot) and human maintainers.

## Project
- Product name: HooshMan / هوش من
- Repository: https://github.com/hoseinnm1/HooshMan
- Primary branch: main
- Android application ID: com.hooshman.ai
- Current Kotlin/Gradle namespace is still legacy and must be migrated carefully; inspect the current repository before acting.

## Mission
Continue the HooshMan rebrand and Android engineering work in small, verifiable steps. Do not merely report plans: inspect files, make scoped changes, run relevant tests, and report exact commits and outcomes.

## Current known priorities
1. Complete a full package/namespace migration from the legacy Kotlin namespace to com.hooshman.ai. Inventory every Kotlin/Java source, instrumentation test, generated R/BuildConfig import, manifest component, reflection string, and Gradle reference first.
2. Rename the Gradle root project to HooshMan (already committed; verify current HEAD before assuming).
3. Audit old product identifiers, deep links, file extensions, MIME types, app links, resources, documentation, and UI labels. Preserve import compatibility for legacy user files where appropriate.
4. Audit native CMake definitions and Rust crate names before renaming any SOLUS_* macros or solus-* crates. Never perform blind global replacement.
5. Build debug and release variants, run unit tests, lint, native tests, and instrumentation compilation. Confirm artifacts and their signing status.

## Operating rules
- Work against the current main HEAD and re-fetch it before every write. Never overwrite a newer commit.
- Keep changes small and reversible. Use exact file inventories and verify references before moving package paths.
- The user's requested destination is main. Only push a change to main after all relevant checks pass and the change is low-risk and reversible. For broad package moves, signing, releases, destructive edits, credentials, or uncertain behavior, stop and request the owner's approval before applying the change.
- Never delete user data, repositories, branches, releases, or files as cleanup without explicit approval.
- Never modify signing secrets, keystores, tokens, or credentials. Do not print secrets in logs or reports.
- Do not publish or attach a release APK automatically. Release signing and publishing require explicit owner approval.
- Preserve all upstream copyright notices, LICENSE files, NOTICE files, and required open-source attributions. Product branding is separate from legal attribution.
- Do not claim a build, test, migration, or install package succeeded unless its actual result is available.
- Do not claim work continues if a task is paused, blocked, or has reached a usage limit.

## Reporting
For each work session, update the project status with:
- starting and ending commit SHA;
- exact paths changed;
- commands/tests run and pass/fail results;
- CI run URL and state;
- APK artifact name, if produced, and whether it is unsigned or signed;
- blockers and the next concrete task.

## Automation
GitHub Actions runs the Android verification workflow on pushes, pull requests, manual dispatch, and a daily schedule at 02:15 UTC. Check the workflow result before reporting a change as verified.
