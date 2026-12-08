# Authz

A Java library for managing RBAC subjects, roles, policies, and associations with validation and persistent storage.

> [!IMPORTANT]
> The [PRD](PRD.md) is AI-generated. The library implementation will be written entirely by hand as a personal side project for fun and learning.

## Requirements

- Create, retrieve, update, delete, and list subjects, roles, and policies.
- Manage subject-role and role-policy associations.
- Validate data, prevent duplicates, and protect relationships.
- Preserve committed data across application restarts.
- Handle concurrent changes, report clear errors, and record changes for audit.

**V1.0.0 manages RBAC data only.** It does not authenticate subjects, make authorization decisions, or enforce access. Authorization interaction is a V2.0.0 candidate; ABAC is a V3.0.0 candidate. See the [PRD](PRD.md) for versioned epics, tasks, and acceptance checks.

## Status

**Current stage: planning.** No authorization features are implemented yet.

| Milestone | Status |
| --- | --- |
| PRD | Draft |
| V1.0.0 RBAC management | Planned |
| V2.0.0 authorization interaction | Future candidate |
| V3.0.0 ABAC enhancements | Future candidate |

## Roadmap

- [ ] Approve V1.0.0 scope, Java support, policy format, persistence, and audit requirements.
- [ ] Complete EPIC-V1.0.0-01 through EPIC-V1.0.0-04: project, subject, role, and policy management.
- [ ] Complete EPIC-V1.0.0-05 through EPIC-V1.0.0-08: associations, validation, persistence, concurrency, and audit.
- [ ] Complete EPIC-V1.0.0-09: verification, consumer documentation, and V1.0.0 release readiness.
- [ ] Define and approve V2.0.0 authorization interaction requirements.
- [ ] Define and approve V3.0.0 ABAC requirements after V2.0.0 scope review.

V1.0.0 estimate: 10 implementation weeks plus 2 contingency weeks at 30 to 35 productive hours per week. No release date is committed. Later versions are not included in this estimate.

## Author

LinkedIn: **[Sreenivas Gunasekaran](https://www.linkedin.com/in/sreenivas-gunasekaran-854584192)**

## Build

Requires JDK 25. The Maven wrapper downloads Maven 3.9.11 on first use; a separate Maven installation is not required. Import the project as a Maven project in your IDE.

Set `JAVA_HOME` to a JDK 25 installation before building. In PowerShell, run `.\mvnw.cmd verify` to compile and package the project. Run `.\mvnw.cmd dependency:tree` to inspect dependencies. On Linux or macOS, use `sh ./mvnw verify`. No tests are implemented yet.

Jackson Databind is included for JSON processing. Jackson Core and Annotations are included as transitive dependencies.

The initial coordinates are `dev.authz:authz:0.1.0-SNAPSHOT` for local development. No package publishing is configured.
