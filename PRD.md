# Authz Product Requirements Document

| Field | Value |
| --- | --- |
| Document version | 2.0 |
| Document date | 2026-12-08 |
| Document status | Draft |
| Product | Java library for RBAC data management |
| Current implementation status | Planning; library features are not implemented |
| Current scope | V1.0.0 |
| Future scope | V2.0.0 authorization integration; V3.0.0 ABAC enhancements |
| Development model | One developer; hand-written implementation; personal side project |

> [!IMPORTANT]
> This PRD is AI-generated. The library implementation will be written entirely by hand as a personal side project for fun and learning.

## 1. Product Purpose

Authz manages role-based access control (RBAC) definitions and relationships. It gives a Java application a consistent way to create and maintain subjects, roles, policies, and their associations. It validates data and stores committed changes.

V1.0.0 is a management library. It does not authenticate subjects. It does not decide whether a subject can perform an operation. It does not enforce access to application resources. The consuming application owns authentication and authorization decisions.

## 2. Domain Terms

| Term | Definition |
| --- | --- |
| Subject | A stable external identity reference recorded by the consuming application. Authz stores the reference; it does not establish or verify identity. |
| Role | A named group that can be assigned to subjects and associated with policies. |
| Policy | A versioned definition that contains permission statements. V1.0.0 stores and validates its structure; it does not evaluate its meaning. |
| Permission statement | A declaration of an operation and a resource scope within a policy. V1.0.0 treats it as policy data, not as an access decision. |
| Action | An operation name defined by the consuming application and referenced by a permission statement. |
| Resource scope | A resource identifier or scope label defined by the consuming application and referenced by a permission statement. |
| Association | A managed link. V1.0.0 supports subject-to-role and role-to-policy associations. |
| Authentication | Verification of a subject's identity. It is outside V1.0.0 scope. |
| Authorization decision | A permit or deny result for a subject, operation, and resource request. It is outside V1.0.0 scope. |
| Committed change | A change that the persistence system confirms as successful. |
| Actor | The identity value supplied by the consuming application to identify the caller of a management operation. Authz does not verify it. |

### 2.1 Domain Understanding And Boundaries

The V1.0.0 domain is a management graph, not an authorization engine:

`Subject -> Role -> Policy -> Permission statement`

The arrows represent stored associations or containment only. A subject may have multiple roles, and a role may be assigned to multiple subjects. A role may be associated with multiple policies, and a policy may be associated with multiple roles. A policy may contain multiple permission statements. V1.0.0 does not create direct subject-to-policy associations or infer them as stored relationships.

These relationships do not prove that a subject has effective access. V1.0.0 does not combine policies, calculate effective permissions, resolve conflicts, apply deny-overrides rules, or return permit or deny decisions. The terms operation and resource scope describe application-owned values in policy data. Authz does not verify that those actions or resources exist, or enforce access to them.

| Boundary | V1.0.0 responsibility | Outside V1.0.0 |
| --- | --- | --- |
| Identity | Store the subject reference and caller-supplied actor value. | Login, credentials, tokens, identity proof, identity-provider synchronization, and actor verification. |
| RBAC data | Create and maintain subjects, roles, policies, permission statements, and supported associations. | Role hierarchy, direct subject-policy association, and derived or effective permissions. |
| Policy | Validate the documented data structure and internal references. | Determine whether a policy is secure, meaningful, applicable, or sufficient. |
| Authorization | No authorization operation is provided. | Request evaluation, permit/deny results, policy combination, and application-resource enforcement. These may be considered for V2.0.0. |
| Attribute-based rules | No attribute model is provided. | Attribute evaluation and ABAC rules. These may be considered for V3.0.0 after V2.0.0 scope approval. |
| Administration security | Accept caller-supplied actor context and record management changes. | Decide whether that actor is allowed to perform a management operation. The consuming application owns that check. |

The consuming application owns the meaning and lifecycle of subject identities, operation names, resource identifiers, and authorization enforcement. V1.0.0 owns the integrity and persistence of the RBAC data that it stores.

## 3. Version Scope

| Version | Scope | Status |
| --- | --- | --- |
| V1.0.0 | Create and manage RBAC data: subjects, roles, policies, associations, validation, persistence, and audit history. No authentication or authorization decisions. | Planned release |
| V2.0.0 | Optional authorization interaction based on V1 RBAC data. Define and evaluate authorization requests, and return a decision with an explanation. No authentication. | Future candidate |
| V3.0.0 | ABAC enhancement. Add subject, resource, operation, and environment attributes to authorization rules and requests. | Future candidate; depends on V2.0.0 scope approval |

V2.0.0 and V3.0.0 are candidates, not commitments. Each requires approved requirements, compatibility review, and its own acceptance criteria before implementation.

## 4. V1.0.0 Requirements: Epics And Tasks

Every task ID includes its target release. A task is complete when its acceptance checks pass and its documentation is updated.

### EPIC-V1.0.0-01: Maven Project And Consumer Documentation

**Goal:** Provide a reproducible Java library build and clear consumer documentation.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-001 | Define the supported Java version, artifact identity, and build command. | A clean checkout builds with the documented JDK and Maven wrapper. The artifact has the documented coordinates. |
| TASK-V1.0.0-002 | Document the public library purpose, RBAC scope, exclusions, and dependency requirements. | A Java developer can identify supported operations and understand that V1 does not authenticate, authorize, or enforce requests. |
| TASK-V1.0.0-003 | Document public management behavior and error outcomes. | Public APIs have Javadoc for inputs, results, errors, and compatibility expectations. |

### EPIC-V1.0.0-02: Subject Management

**Goal:** Manage subject records without authenticating or validating external identities.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-004 | Create, retrieve, update, delete, and list subject records. | Valid subject records can be managed by stable identifier. List results are bounded and have documented ordering. |
| TASK-V1.0.0-005 | Validate subject identifiers and required fields. | Missing or invalid values are rejected with field-specific errors. Duplicate identifiers are rejected. |
| TASK-V1.0.0-006 | Protect subject records that have active associations. | Deletion of an associated subject is rejected or follows an explicitly documented removal rule; no association is silently lost. |

### EPIC-V1.0.0-03: Role Management

**Goal:** Manage named RBAC roles.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-007 | Create, retrieve, update, delete, and list role records. | Valid roles can be managed by stable identifier. Updates preserve identifiers. |
| TASK-V1.0.0-008 | Validate role names and required fields. | Duplicate names under documented comparison rules and invalid values are rejected. |
| TASK-V1.0.0-009 | Protect roles that have subject or policy associations. | A role with associations cannot be deleted without an explicit, documented removal operation. |

### EPIC-V1.0.0-04: Policy Management

**Goal:** Store and maintain policy definitions as RBAC data without evaluating their meaning.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-010 | Create, retrieve, update, delete, and list policy definitions. | Valid policy data can be managed by stable identifier; a failed update preserves the last committed version. |
| TASK-V1.0.0-011 | Define and document the V1 policy data format and format version. | Required fields, allowed fields, value limits, and format version are documented. |
| TASK-V1.0.0-012 | Validate policy structure and references. | Malformed data, unsupported fields, and invalid internal references are rejected with specific errors. Validation does not claim that a policy is secure or effective. |
| TASK-V1.0.0-013 | Protect policies that have role associations. | A policy with associations cannot be deleted without an explicit, documented removal operation. |

### EPIC-V1.0.0-05: RBAC Associations

**Goal:** Maintain subject-role and role-policy associations.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-014 | Associate a subject with a role and remove that association. | Valid associations can be created, queried, and removed. An absent subject or role is rejected. |
| TASK-V1.0.0-015 | Associate a role with a policy and remove that association. | Valid associations can be created, queried, and removed. An absent role or policy is rejected. |
| TASK-V1.0.0-016 | List associations from either side of each relationship. | Queries can list roles for a subject, subjects for a role, policies for a role, and roles for a policy. |
| TASK-V1.0.0-017 | Make repeated association operations predictable. | Repeating an association does not create duplicates. Repeating removal leaves unrelated data unchanged and returns a documented result. |
| TASK-V1.0.0-018 | Prevent association loss during definition deletion. | Deletion does not silently cascade. Errors identify the relationship that prevents deletion. |

### EPIC-V1.0.0-06: Validation And Operation Results

**Goal:** Make management outcomes explicit and prevent invalid or partial changes.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-019 | Define consistent success, validation, not-found, conflict, and persistence-failure results. | Consumers can distinguish each documented result without parsing error text. |
| TASK-V1.0.0-020 | Validate required fields, accepted values, duplicate records, and internal references. | Each invalid case is rejected before a change becomes committed. Errors identify the affected field or relationship. |
| TASK-V1.0.0-021 | Keep rejected operations from changing committed data. | Tests confirm that validation and persistence failures do not leave partial changes. |

### EPIC-V1.0.0-07: Persistence And Concurrency

**Goal:** Preserve RBAC management data across restarts and concurrent changes.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-022 | Persist subjects, roles, policies, and associations. | Committed data is available after application restart. |
| TASK-V1.0.0-023 | Make each management operation atomic. | An operation either commits all of its changes or leaves affected committed state unchanged. |
| TASK-V1.0.0-024 | Detect concurrent updates based on stale data. | A stale update cannot silently replace a newer record; the conflict has a distinguishable result. |
| TASK-V1.0.0-025 | Prevent duplicate associations under concurrent requests. | Concurrent repeated grants result in one association. |
| TASK-V1.0.0-026 | Document commit confirmation and retry behavior. | Consumers can identify confirmed success, confirmed failure, and an uncertain commit outcome. |

### EPIC-V1.0.0-08: Audit And Security

**Goal:** Trace management changes and avoid exposing sensitive operational data.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-027 | Accept actor and correlation identifiers for management operations. | Each operation can be correlated with its caller-provided actor and request identifier. |
| TASK-V1.0.0-028 | Record management operation outcomes. | Audit records include time, actor, operation, target, correlation identifier, and confirmed or uncertain outcome. |
| TASK-V1.0.0-029 | Document audit retention, access, and delivery guarantees. | Audit failure behavior is documented and does not misreport a committed data change. |
| TASK-V1.0.0-030 | Protect diagnostic output. | Errors do not expose credentials, connection secrets, or unnecessary subject data. |
| TASK-V1.0.0-031 | Document security boundaries. | Documentation states that the consuming application controls authentication, management authorization, and request enforcement. |

### EPIC-V1.0.0-09: Verification And Release Readiness

**Goal:** Verify the V1 management contract and prepare a usable library release.

| Task ID | Task | Acceptance checks |
| --- | --- | --- |
| TASK-V1.0.0-032 | Test all management operations and documented failure cases. | Each task above has automated test evidence; a clean Maven verification passes. |
| TASK-V1.0.0-033 | Verify Java compatibility, thread-safety documentation, dependency licenses, and known limitations. | Supported Java baseline, concurrency limits, dependencies, licenses, and limitations are published. |
| TASK-V1.0.0-034 | Provide an example consuming application. | The example creates subjects, roles, policies, and associations without invoking authentication or authorization decisions. |
| TASK-V1.0.0-035 | Verify persistence recovery and benchmark management operations. | Results include dataset, workload, runtime, storage, and latency conditions. Any missed target is reported. |
| TASK-V1.0.0-036 | Prepare the V1.0.0 release record. | Release notes, compatibility notes, known limitations, and a version tag identify V1.0.0. Publishing to Maven repositories is not required for this project stage. |

## 5. V1.0.0 Quality Targets

These are provisional project targets, not a contractual SLA. They apply to the documented test environment and workload.

| Indicator | Target | Conditions |
| --- | --- | --- |
| Subject, role, or policy lookup latency | p95 <= 50 ms; p99 <= 100 ms | Includes persistent storage access |
| One management write latency | p95 <= 100 ms; p99 <= 250 ms | Includes commit confirmation |
| Bounded list latency | p95 <= 150 ms; p99 <= 300 ms | Maximum 100 results per request |
| Normal-operation failure rate | < 0.1% | Excludes invalid input and expected conflicts |
| Change visibility | Next successful read | Same data scope after commit confirmation |
| Loss of confirmed changes | Zero in release fault tests | Subject to documented storage durability |

The benchmark dataset and workload must be documented. At minimum, test 10,000 subjects, 1,000 roles, 10,000 policies, 100,000 associations, and 20 concurrent callers. Use an 80% read and 20% write mix, a warm-up period, and at least 10 minutes of measured operation.

The library has no independent uptime SLA. Availability depends on the consuming application and persistence system.

## 6. V1.0.0 Schedule

Estimate: 10 implementation weeks plus 2 contingency weeks for one developer working 30 to 35 productive hours per week. No release date is committed.

| Period | Epics | Exit condition |
| --- | --- | --- |
| Week 1 | EPIC-V1.0.0-01 | Java baseline, policy format, storage scope, audit rules, and benchmark conditions are approved. |
| Week 2 | EPIC-V1.0.0-02 | Subject lifecycle and validation tests pass. |
| Week 3 | EPIC-V1.0.0-03 | Role lifecycle and validation tests pass. |
| Week 4 | EPIC-V1.0.0-04 | Policy lifecycle and structural validation tests pass. |
| Weeks 5-6 | EPIC-V1.0.0-05 and EPIC-V1.0.0-07 | Associations persist across restart; atomicity and recovery tests pass. |
| Week 7 | EPIC-V1.0.0-06 and EPIC-V1.0.0-08 | Validation, concurrency, error, and audit tests pass. |
| Week 8 | EPIC-V1.0.0-09 | Compatibility, dependency, security, and performance evidence is recorded. |
| Weeks 9-10 | EPIC-V1.0.0-01 and EPIC-V1.0.0-09 | Consumer documentation, example, and release checks pass. |
| Weeks 11-12 | Contingency | Release-blocking defects are resolved. |

Tests and documentation are part of each epic. Scope changes require an estimate review.

## 7. V1.0.0 Release Conditions

1. All V1.0.0 tasks pass their acceptance checks.
2. The documented Java build and test commands pass from a clean checkout.
3. No known defect causes data corruption or silent loss of associations.
4. Documentation clearly excludes authentication, authorization decisions, and enforcement from V1.0.0.
5. Persistence, concurrency, audit, compatibility, security, and performance limits are documented.
6. Release notes identify the delivered version and known limitations.

## 8. Future Epics

Future epics are listed for roadmap visibility. They are not V1.0.0 requirements.

### EPIC-V2.0.0-01: RBAC Authorization Interaction

Candidate scope: define an authorization request using a subject, operation, and resource; evaluate it using V1 RBAC data; return an explicit decision and, where supported, a reason. This epic does not include identity verification or authentication. Its detailed tasks and acceptance checks require a separate approved specification.

### EPIC-V3.0.0-01: ABAC Enhancements

Candidate scope: add subject, resource, operation, and environment attributes to authorization requests and policy rules. Define attribute validation, policy combination, missing-attribute behavior, and decision explanations. This epic depends on an approved V2.0.0 authorization contract. Its detailed tasks and acceptance checks require a separate approved specification.