# Authz

A Java library for managing roles, permissions, policies, and assignments with validation and persistent storage.

> [!IMPORTANT]
> The [PRD](PRD.md) is AI-generated. The library implementation will be written entirely by hand as a personal side project for fun and learning.

## Requirements

- Create, retrieve, update, delete, and list roles, permissions, and policies.
- Manage role-permission links and subject assignments.
- Validate input, prevent duplicates, and protect relationships.
- Preserve committed data across application restarts.
- Handle concurrent changes, report clear errors, and record changes for audit.

Version 1.0 covers access management, not authentication or runtime access enforcement. See the [PRD](PRD.md) for full requirements and acceptance criteria.

## Status

**Current stage: planning.** No authorization features are implemented yet.

| Milestone | Status |
| --- | --- |
| PRD | Draft; approval pending |
| Scope and compatibility decisions | Planned |
| Library implementation | Not started |
| Validation and release | Not started |

## Roadmap

- [ ] Confirm scope, Java support, policy format, and persistence requirements.
- [ ] Implement role, permission, and policy management.
- [ ] Implement assignments and validation.
- [ ] Add persistence and restart recovery.
- [ ] Add concurrency protection, error handling, and audit records.
- [ ] Complete tests, performance checks, and integration documentation.
- [ ] Validate and publish Version 1.0.

Estimated duration: 10 implementation weeks plus 2 contingency weeks at 30 to 35 productive hours per week. No release date is committed.

## Author

LinkedIn: **[Sreenivas Gunasekaran](https://www.linkedin.com/in/sreenivas-gunasekaran-854584192)**

## Build

Requires JDK 25. The Maven wrapper downloads Maven 3.9.11 on first use; a separate Maven installation is not required. Import the project as a Maven project in your IDE.

Set `JAVA_HOME` to a JDK 25 installation before building. In PowerShell, run `.\mvnw.cmd verify` to compile and package the project. Run `.\mvnw.cmd dependency:tree` to inspect dependencies. On Linux or macOS, use `sh ./mvnw verify`. No tests are implemented yet.

Jackson Databind is included for JSON processing. Jackson Core and Annotations are included as transitive dependencies.

The initial coordinates are `dev.authz:authz:0.1.0-SNAPSHOT` for local development. No package publishing is configured.
