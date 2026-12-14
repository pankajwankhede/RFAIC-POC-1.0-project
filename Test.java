# RFAIC Business Backend POC 1.2

## 1. Role and objective

Act as a Senior Java Technical Architect, Spring Boot Architect, Spring Security Engineer and Enterprise Banking Security Architect.

Create a new independently runnable Spring Boot application named:

rfaic-business-backend-poc

This application will act as a simulated retail financing business backend for an existing Spring AI MCP Server named rfaic-business-mcp-poc.

Implement actual working Java code, configuration files, HTML templates, synthetic JSON repositories, REST endpoints, security components, automated tests and documentation.

Do not provide only sample code or architecture recommendations.

The application must support:

- Dummy user authentication
- Thymeleaf login page
- Secure browser-to-MCP session handoff
- Session management
- Logout
- ADMIN and ASSOCIATE roles
- Multiple users per merchant
- Multiple merchants per user
- HQ and child merchant hierarchy
- Program and promotion associations
- Application ownership
- User-level data isolation
- Dynamic business search
- Dynamic reporting
- PII protection
- Security auditing

All identities and business data must be synthetic.

No actual enterprise API integration is required.

## 2. Technology stack

Use:

- Java 25
- Spring Boot 4.x
- Gradle 9.x
- Spring Security
- Spring MVC
- Thymeleaf
- Jakarta Validation
- Jackson
- BCrypt
- HTML and CSS
- SLF4J and Logback
- JUnit
- Spring Security Test
- In-memory repositories
- In-memory session management
- Enterprise Nexus configuration where required

Use compatible versions available through the configured enterprise Nexus repository.

Do not expose or hardcode Nexus credentials.

Do not introduce:

- Spring AI
- GitHub Copilot integration inside the backend
- Actual enterprise authentication APIs
- Actual enterprise business APIs
- AWS
- Apigee
- Database
- Redis
- GemFire
- Kafka
- Python
- Node.js
- React
- Angular
- Docker
- External identity provider

The backend should be independently runnable from IntelliJ IDEA or Windows CMD.

Default port: 8081.

Bind to loopback by default.

## 3. Application architecture

Implement the following architecture:

Browser or MCP REST Client
→ Spring Security
→ Session Authentication
→ Authenticated User Context
→ Business Authorization
→ Merchant Hierarchy Resolution
→ Role Permission Validation
→ Resource Ownership Validation
→ Business Service
→ Synthetic JSON Repository
→ Authorized Data Filtering
→ Business Rules
→ Response Allowlisting
→ PII Protection
→ Safe JSON Response

The backend is the authoritative authentication and authorization boundary.

Never rely on GitHub Copilot or the MCP client to enforce business permissions.

## 4. Project structure

Create an appropriate package structure based on the following:

com.rfaic.backend

- authentication
  - controller
  - service
  - model
  - session
  - transaction
- security
  - configuration
  - context
  - authorization
  - hierarchy
  - policy
  - audit
- user
  - controller
  - service
  - repository
  - model
- merchant
  - controller
  - service
  - repository
  - model
- program
- promotion
- application
- prequalification
- financing
- reporting
- query
- protection
- repository
- common
- exception

Use domain-based organization and reusable security components.

Avoid unnecessary duplication and excessive abstraction.

## 5. Synthetic data repository

Create:

src/main/resources/dummy-data/

Add:

- users.json
- user-merchant-associations.json
- merchants.json
- merchant-stores.json
- merchant-configurations.json
- programs.json
- promotions.json
- applications.json
- application-history.json
- credit-decisions.json
- prequalifications.json
- financing-programs.json

Create a centralized DummyDataLoader.

Load synthetic records during application startup.

Use strongly typed Java models.

Validate:

- Unique identifiers
- Valid user references
- Valid merchant references
- Valid program references
- Valid promotion references
- Valid application references
- Valid application owners
- Valid parent merchant references
- No circular merchant relationships
- No orphan records
- No inconsistent application and program ownership

Fail startup safely for invalid mandatory data relationships.

All reports should be calculated from the synthetic data rather than returning unrelated fixed report responses.

## 6. Business entity relationships

Implement these relationships:

- One user can have one or more merchants.
- One merchant can have one or more users.
- Each user-merchant association has a role.
- One HQ merchant can have multiple child merchants.
- Child merchants can have additional descendants.
- One merchant can have one or more programs.
- One program can have one or more promotions.
- One program can have one or more applications.
- Every application has a creator and an owner.
- Application history belongs to an application.
- Credit decisions belong to an application.
- Prequalification details belong to an application.

Maintain the role on the user-merchant association, not exclusively on the user.

For example, the same user can be an ADMIN for one merchant and an ASSOCIATE for another merchant.

## 7. Merchant hierarchy

Create the following merchant structure:

M1000 — HQ Merchant

- M1001 — Child Merchant
- M1002 — Child Merchant
- M1003 — Child Merchant
- M1101 — Nested descendant under M1001

M2000 — Independent Merchant

M2000 must not belong to the M1000 hierarchy.

Implement recursive HQ descendant resolution.

A user assigned to an HQ merchant receives access to the HQ and all descendants, according to the effective inherited role.

A user assigned only to a child merchant must not automatically receive access to its parent, siblings or unrelated merchants.

For this POC, only explicit HQ assignments grant recursive inherited scope.

Reject circular merchant hierarchies.

## 8. Synthetic users

Create these synthetic users.

Pankaj:

- User ID: USR001
- Username: pankaj
- Merchant: M1001
- Role: ASSOCIATE

Rahul:

- User ID: USR002
- Username: rahul
- Merchant: M1001
- Role: ASSOCIATE

Amit:

- User ID: USR003
- Username: amit
- Merchant: M1001
- Role: ADMIN

Priya:

- User ID: USR004
- Username: priya
- Merchant: M1002
- Role: ASSOCIATE

Neha:

- User ID: USR005
- Username: neha
- Merchant: M1000
- Role: ADMIN

Sagar:

- User ID: USR006
- Username: sagar
- Merchant: M2000
- Role: ADMIN

Vijay:

- User ID: USR007
- Username: vijay
- Merchant: M1000
- Role: ASSOCIATE

Rohit:

- User ID: USR008
- Username: rohit
- M1001: ASSOCIATE
- M1002: ASSOCIATE

Kiran:

- User ID: USR009
- Username: kiran
- M1001: ASSOCIATE
- M2000: ADMIN

Additionally, create an inactive user and an active user without any merchant assignments.

Store user-merchant roles separately in user-merchant-associations.json.

Store synthetic password hashes using BCrypt.

Provide a safe local test-password initialization mechanism.

Never use actual employee passwords.

Do not return password hashes in any business API.

## 9. Programs and promotions

Create these programs:

- P1001 belongs to M1001
- P1002 belongs to M1001
- P1003 belongs to M1002
- P1004 belongs to M1003
- P1101 belongs to M1101
- P2001 belongs to M2000

Create multiple promotions associated with these programs.

Support synthetic business fields:

- Program ID
- Program name
- Merchant ID
- Program status
- Promotion ID
- Promotion name
- Promotion status
- Promotion start date
- Promotion end date
- Minimum purchase amount
- Maximum purchase amount
- Promotional financing duration

Validate merchant and program associations before returning records.

Program and promotion availability must not be presented as individual customer credit eligibility.

## 10. Application ownership

Create these base synthetic application records.

APP100001:

- Merchant: M1001
- Program: P1001
- Owner: USR001 — Pankaj
- Final status: AWAITING_PREQUAL_ACCEPTANCE

APP100002:

- Merchant: M1001
- Program: P1001
- Owner: USR002 — Rahul
- Final status: APPROVED

APP100003:

- Merchant: M1001
- Program: P1001
- Owner: USR001 — Pankaj
- Final status: DECLINED

APP100004:

- Merchant: M1001
- Program: P1002
- Owner: USR002 — Rahul
- Final status: IN_PROGRESS

APP100005:

- Merchant: M1002
- Program: P1003
- Owner: USR004 — Priya
- Final status: PREQUAL_EXPIRED

APP100006:

- Merchant: M1003
- Program: P1004
- Owner: USR007 — Vijay
- Final status: APPROVED

APP100007:

- Merchant: M1101
- Program: P1101
- Owner: USR007 — Vijay
- Final status: IN_PROGRESS

APP200001:

- Merchant: M2000
- Program: P2001
- Owner: USR006 — Sagar
- Final status: APPROVED

Maintain these application attributes where applicable:

- applicationId
- programId
- merchantId
- storeId
- ownerUserId
- createdByUserId
- createdDate
- updatedDate
- rawStatus
- finalApplicationStatus
- decisionReference
- prequalReference

The creator and owner can be the same for this read-only POC.

Derive merchant ownership through the trusted program relationship.

If merchantId is also stored on the application, validate that it matches the program's merchant.

Create consistent credit decision, application history and prequalification fixtures.

Additional synthetic datasets may be created to test filtering, sorting and pagination.

Keep the base demonstration dataset consistent and document any additional records.

## 11. Authentication

Implement Spring Security authentication directly against users.json.

Do not call actual authentication REST APIs or enterprise SSO.

Create components equivalent to:

- SecurityConfiguration
- DummyUserDetailsService
- AuthenticationService
- LoginPageController
- AuthenticationController
- LoginTransactionService
- SessionManagementService

Validate:

- Username
- BCrypt password
- Active user status
- Login transaction validity
- Login transaction expiration

Return generic authentication failure messages.

Add reasonable login attempt limits and login transaction rate limits.

An authenticated user without merchant associations must not receive business data.

Do not use any request-supplied role or merchant permission as authoritative.

## 12. Thymeleaf login page

Create:

- templates/login.html
- templates/login-success.html
- templates/login-error.html
- templates/logout-success.html
- static/css/login.css

Design a professional RFAIC Business Copilot login page containing:

- RFAIC branding
- Non-production environment label
- Username
- Password
- Sign In button
- Cancel option
- Invalid credentials message
- Expired transaction message
- Successful authentication page
- Instructions to return to GitHub Copilot

Support secure username prepopulation from a login transaction.

The prepopulated username is only a hint.

The actual authenticated identity must come from successful password verification.

Keep browser form CSRF protection enabled.

Protect against session fixation.

Escape user-controlled HTML.

Prevent sensitive authentication pages from being cached.

Do not expose passwords, private login proofs or bearer credentials in URLs or browser HTML.

## 13. Secure MCP login handoff

The MCP Server runs as a separate local process launched by GitHub Copilot.

The browser login session must be securely connected to that MCP process.

Implement a secure authorization-code-style handoff using:

- Cryptographically random transaction identifiers
- Private proof or PKCE-style challenge binding
- Short-lived transactions
- Single-use completion
- Atomic transaction consumption
- Replay prevention
- Cancellation
- Expiration
- Login transaction ownership validation

Proposed sequence:

1. MCP creates a private verifier.
2. MCP initiates login using a challenge derived from the verifier.
3. Backend creates a short-lived login transaction.
4. Backend returns a trusted browser login URL.
5. User opens the Thymeleaf login page.
6. User enters username and password.
7. Spring Security authenticates the user.
8. Backend binds authenticated user identity to the transaction.
9. MCP completes the transaction using the private verifier.
10. Backend validates the verifier and atomically consumes the transaction.
11. Backend issues an opaque authenticated business session credential.

The transaction identifier alone must not be sufficient to retrieve a session credential.

Do not return bearer credentials to the browser or Copilot.

Do not implement an endpoint that accepts only a username and returns an authenticated session.

Document the exact login initiation, pending status, completion, cancellation and expiration contract.

This is a local POC mechanism, not a replacement for production enterprise OAuth or OIDC.

## 14. Authentication REST endpoint contracts

Implement endpoints equivalent to:

POST /api/auth/login/initiate

Purpose: Create a secure login transaction.

Input:

- Optional username hint
- Private-proof challenge

Output:

- Transaction identifier
- Trusted login URL
- Expiration
- Login status

GET /login

Purpose: Render the Thymeleaf login page for a valid login transaction.

POST /login

Purpose: Authenticate synthetic username and password through Spring Security.

POST /api/auth/login/complete

Purpose: Validate the private proof and complete an authenticated transaction.

Input:

- Transaction identifier
- Private verifier

Output to the trusted MCP client only:

- Opaque session credential
- Expiration
- Approved authenticated user context

Return a controlled LOGIN_PENDING response if browser authentication is not complete.

POST /api/auth/login/cancel

Purpose: Cancel a pending login transaction securely.

GET /api/auth/session

Purpose: Validate the current bearer-authenticated session.

POST /api/auth/logout

Purpose: Revoke the current authenticated business session.

GET /api/users/me

Purpose: Retrieve approved current user context.

GET /api/users/me/merchants

Purpose: Retrieve the authenticated user's effective authorized merchant scope and roles.

Use typed request and response DTOs.

Document exact HTTP methods, fields, response schemas and error codes.

Do not disable CSRF globally.

Separate browser form authentication security from bearer-authenticated business API security.

## 15. Session management

Implement an authoritative in-memory session repository.

Use cryptographically strong opaque bearer credentials.

Prefer storing token digests rather than raw tokens in the backend repository.

Maintain:

- Internal session identifier
- User ID
- Creation timestamp
- Last activity timestamp
- Absolute expiration
- Revocation status

Default configuration:

- Login transaction lifetime: 120 seconds
- Session inactivity timeout: 30 minutes
- Absolute session lifetime: 8 hours

Use configurable timeouts.

Enforce session expiration on every protected request.

Use a Clock abstraction where helpful for automated testing.

Session behavior:

- Invalid credential: HTTP 401
- Expired session: HTTP 401
- Revoked session: HTTP 401
- Authorized session: Continue to business authorization
- Unauthorized business resource: HTTP 403

Recalculate current permissions from trusted user and merchant associations.

Do not trust stale permission values supplied by the client.

## 16. Logout

Implement backend session revocation.

When MCP calls POST /api/auth/logout:

- Validate the session credential where available.
- Revoke the business session.
- Invalidate the associated browser session where applicable.
- Prevent stale browser authentication from silently authenticating another MCP login.
- Cancel related pending login transactions where appropriate.
- Generate a safe audit event.
- Return a safe logout result.

Repeated logout requests should be handled safely.

After logout, subsequent requests using the previous session credential must be rejected.

## 17. RBAC authorization

Implement ADMIN and ASSOCIATE business roles.

ADMIN permissions within the authorized merchant scope:

- View merchants
- View merchant configuration
- View stores
- View programs
- View promotions
- View all applications
- View application history
- View approved credit decision information
- View prequalification information
- View next permitted actions
- Generate merchant-wide application reports

ASSOCIATE permissions within the authorized merchant scope:

- View merchants
- View merchant configuration
- View stores
- View programs
- View promotions
- View owned applications only
- View owned application history
- View owned application prequalification
- View owned application next permitted actions
- Generate reports based on owned applications only

Neither role can access:

- Unrelated merchants
- Restricted customer PII
- Password hashes
- Authentication credentials
- Unapproved backend information
- Business modification operations

Create:

src/main/resources/security/role-permissions.yml

Implement a centralized permission registry.

Use deny-by-default authorization.

## 18. HQ role inheritance

Implement these rules:

Neha is ADMIN for M1000.

Neha can access all applications within M1000 and its descendants:

M1001, M1002, M1003 and M1101.

Neha cannot access M2000.

Vijay is ASSOCIATE for M1000.

Vijay can access merchant and program information across the same hierarchy.

However, Vijay can access only applications owned by Vijay.

HQ inheritance expands merchant scope, not the user's privileges beyond the effective assigned role.

For overlapping roles, use this proposed conservative POC policy:

- Explicit direct merchant role takes precedence over inherited role.
- Conflicting inherited roles use the less privileged role.
- Conflicting duplicate direct assignments are rejected.

Document this policy for business confirmation.

## 19. Application ownership authorization

This is a mandatory security requirement.

Pankaj and Rahul are associated with the same merchant M1001 and the same program P1001.

Pankaj owns APP100001.

Rahul owns APP100002.

Expected behavior:

- Pankaj can access APP100001.
- Pankaj cannot access APP100002.
- Rahul can access APP100002.
- Rahul cannot access APP100001.
- Amit can access both because Amit is ADMIN for M1001.
- ADMIN for M2000 cannot access these applications.

Implement the authorization decision:

Valid session

AND

Authorized merchant

AND

Required business permission

AND

Application ownership for ASSOCIATE

Resolve ownership through:

Application
→ Program
→ Merchant
→ Effective role
→ Owner user ID

Never trust userId, ownerUserId, merchantId or role supplied by a client as proof of authorization.

Apply ownership checks to all application-derived data, including history, credit decision, prequalification and reporting.

## 20. Central authorization components

Create reusable components equivalent to:

- AuthenticatedUserContext
- SecurityContextProvider
- BusinessAuthorizationService
- MerchantHierarchyResolver
- EffectiveMerchantAccessResolver
- RolePermissionResolver
- ResourceOwnershipResolver
- ApplicationOwnershipValidator
- AuthorizationPolicyRegistry
- BusinessPermission
- SecurityAuditService

Domain services must reuse the centralized authorization logic.

Avoid inconsistent authorization implementations across controllers.

## 21. Business REST endpoints

Implement the following local simulated business APIs.

All business APIs require authentication.

### Merchant APIs

POST /api/merchants/search

GET /api/merchants/{merchantId}

GET /api/merchants/{merchantId}/children

GET /api/merchants/{merchantId}/configuration

GET /api/merchants/{merchantId}/stores

### Program APIs

POST /api/programs/search

GET /api/programs/{programId}

GET /api/merchants/{merchantId}/programs

### Promotion APIs

POST /api/promotions/search

GET /api/promotions/{promotionId}

GET /api/programs/{programId}/promotions

### Application APIs

POST /api/applications/search

GET /api/applications/{applicationId}

GET /api/applications/{applicationId}/history

GET /api/applications/{applicationId}/decision

GET /api/applications/{applicationId}/prequalification

### Prequalification APIs

POST /api/prequalifications/search

### Financing APIs

POST /api/financing/programs/search

### Reporting APIs

POST /api/reports/applications

POST /api/reports/merchants

POST /api/reports/programs

POST /api/reports/promotions

POST /api/reports/prequalifications

All search and reporting POST operations must be read-only.

Do not implement business data modification endpoints.

## 22. Dynamic business query framework

Support approved capabilities such as:

- Search by merchant ID
- Search by program ID
- Search by promotion ID
- Search by application ID
- Search by store ID
- Multiple identifier filters
- Status filtering
- Date-range filtering
- Sorting
- Pagination
- Latest N records
- Approved grouping
- Approved aggregation
- Empty result handling

Use typed request DTOs.

Support approved operators such as EQ, IN and BETWEEN.

Reject unsupported fields and operators.

Use:

- Default page size: 20
- Maximum page size: 100
- Maximum bulk request size: 20
- Configurable date-range limits

Do not expose arbitrary SQL, SpEL, executable expressions or unrestricted query execution.

## 23. Search authorization

General searches must automatically restrict records to the current authenticated user's permissions.

Example:

Pankaj requests all applications.

Return only owned applications within the authorized merchant scope.

Pankaj explicitly requests merchant M1002.

Return ACCESS_DENIED.

Pankaj requests APP100002.

Return ACCESS_DENIED.

For a mixed request containing explicitly authorized and unauthorized resource IDs, reject the request.

For every collection operation:

1. Authenticate user.
2. Resolve effective merchant roles.
3. Apply merchant scope.
4. Apply role restrictions.
5. Apply ownership restrictions.
6. Apply business filters.
7. Calculate authorized record counts.
8. Sort authorized records.
9. Apply pagination.
10. Return approved response fields.

Do not expose unauthorized record counts.

## 24. Dynamic reporting

Calculate reports from the authorized application dataset.

Support:

- Total applications
- Approved applications
- Declined applications
- In-progress applications
- Awaiting prequalification acceptance
- Expired prequalification
- Approval percentage
- Date-range reports
- Merchant reports
- Program reports
- Store reports where supported
- Promotion reports where supported
- Prequalification reports
- Grouping by approved dimensions

For the base M1001 dataset:

Pankaj receives two application records.

Rahul receives two application records.

Amit receives all four application records.

Normal application reports for ASSOCIATE users contain only their owned application statistics.

An explicit request for unrestricted merchant-wide reporting requires ADMIN permission.

Calculate totals after authorization filtering.

Do not calculate complete totals from a single paginated response.

## 25. Business status consistency

Maintain consistent status definitions across:

- Individual application details
- Application search
- Credit decision responses
- Prequalification responses
- Application reporting

Support existing POC status scenarios:

- APPROVED
- DECLINED
- IN_PROGRESS
- AWAITING_PREQUAL_ACCEPTANCE
- PREQUAL_EXPIRED

Keep raw and final resolved business statuses separate.

Do not invent CAS or EOP business rules.

Where the existing MCP project contains deterministic status-resolution rules, ensure the backend fixtures and search/report status fields are compatible with those rules.

Document any assumptions.

## 26. PII protection

Use explicit approved response DTOs as the primary protection.

Never return unrestricted repository entities.

Protect:

- Customer full name
- SSN
- Date of birth
- Personal email
- Phone number
- Residential address
- Credit card number
- CVV
- Bank account number
- Routing number
- Annual income
- Credit score
- Password
- Password hash
- Session credentials
- Authorization headers
- Private login proof

Permit approved synthetic business-user identity fields only where needed for authenticated user context.

Use additional nested field validation and sensitive-text detection where appropriate.

Do not rely solely on regex.

Use synthetic PII test markers to validate protection.

The successful login-completion endpoint may return the session credential only to the authenticated, proof-bound MCP client. This credential must never enter business response DTOs or Copilot-visible output.

## 27. Error handling

Implement centralized exception handling.

Support controlled error codes:

- AUTHENTICATION_REQUIRED
- INVALID_CREDENTIALS
- LOGIN_PENDING
- LOGIN_TRANSACTION_EXPIRED
- LOGIN_TRANSACTION_CANCELLED
- INVALID_LOGIN_TRANSACTION
- SESSION_EXPIRED
- ACCESS_DENIED
- INVALID_REQUEST
- UNSUPPORTED_FILTER
- INVALID_DATE_RANGE
- PAGE_SIZE_EXCEEDED
- BULK_LIMIT_EXCEEDED
- RESOURCE_UNAVAILABLE
- PII_PROTECTION_VIOLATION
- INTERNAL_ERROR

Use appropriate HTTP status codes.

For unauthorized resources, return a generic response without exposing owner information or restricted resource details.

Handle unauthorized and nonexistent identifiers consistently to avoid resource existence leakage.

Do not expose stack traces or raw exception messages.

## 28. Response format

Use consistent business response DTOs containing applicable fields:

- success
- correlationId
- timestamp
- dataSource
- environment
- data
- errorCode

Use:

dataSource: MOCK_BACKEND

environment: NON_PRODUCTION

For paginated responses, include:

- page
- pageSize
- totalRecords
- returnedRecords
- hasNext
- hasPrevious
- totalPages

All counts must reflect authorized records only.

Document exact response structures for the MCP integration.

## 29. Security audit logging

Generate safe events such as:

- LOGIN_INITIATED
- LOGIN_SUCCESS
- LOGIN_FAILED
- SESSION_CREATED
- SESSION_EXPIRED
- SESSION_REVOKED
- LOGOUT_SUCCESS
- ACCESS_DENIED
- MERCHANT_SCOPE_DENIED
- APPLICATION_OWNERSHIP_DENIED
- QUERY_POLICY_VIOLATION
- PII_RESPONSE_BLOCKED

Log safe correlation IDs, operation names, non-secret user identifiers, authorization decisions and execution durations.

Never log passwords, password hashes, tokens, authorization headers, private verifiers or raw sensitive payloads.

## 30. Configuration

Create application.yml with appropriate local settings.

Include:

- server.port: 8081
- Loopback binding
- Non-production environment
- Login transaction timeout
- Session inactivity timeout
- Absolute session timeout
- Query limits
- Synthetic data configuration
- Security policy location

Disable actual enterprise integrations.

Keep security enforcement mandatory for business endpoints.

## 31. Automated tests

Implement authentication tests:

- Valid login
- Invalid password
- Unknown user
- Inactive user
- No merchant assignments
- Expired transaction
- Wrong private proof
- Transaction replay
- Cancelled transaction
- Session expiration
- Session revocation
- Repeated logout

Implement authorization tests:

- Same merchant and different application owners
- Same program and different application owners
- ADMIN merchant access
- Unauthorized merchant
- Multiple merchant assignments
- HQ ADMIN inheritance
- HQ ASSOCIATE ownership
- Nested descendants
- Child-to-parent access denied
- Sibling access denied
- Unrelated merchant denied
- Mixed roles per merchant
- Overlapping role precedence
- Request-supplied role cannot elevate permissions
- Request-supplied user ID cannot override identity

Implement query and reporting tests:

- Authorized collection filtering
- Status filtering
- Merchant filtering
- Program filtering
- Date filtering
- Sorting
- Pagination
- Authorized totals
- Reporting calculations
- Empty results
- Invalid parameters
- Unauthorized aggregate access

Implement PII tests:

- Top-level restricted fields
- Nested restricted fields
- Restricted list values
- Sensitive free text
- Password hash exclusion
- Session credential exclusion
- Safe errors
- Safe logging

Test actual REST endpoints using Spring Security integration tests.

Do not mark tests as passed unless executed successfully.

## 32. API contract deliverables

Create a machine-readable API contract:

docs/openapi.yaml

Also create:

docs/API_CATALOG.md

Document every authentication and business API:

- Operation identifier
- HTTP method
- Endpoint path
- Authentication requirement
- Request fields
- Path parameters
- Optional filters
- Response schema
- Status codes
- Error codes
- Authorization behavior
- Example request
- Example response

Create a separate API integration guide for the existing rfaic-business-mcp-poc application.

The MCP application will use this contract to update its Business API Catalog and Dynamic Request Mapper.

Keep API contracts consistent with the actual implementation.

## 33. Documentation

Create:

- README.md
- docs/BACKEND_ARCHITECTURE.md
- docs/API_CATALOG.md
- docs/openapi.yaml
- docs/MCP_INTEGRATION_GUIDE.md
- docs/DUMMY_DATA_GUIDE.md
- docs/USER_CONFIGURATION_GUIDE.md
- docs/AUTHENTICATION_GUIDE.md
- docs/SESSION_SECURITY_GUIDE.md
- docs/MERCHANT_HIERARCHY_GUIDE.md
- docs/RBAC_GUIDE.md
- docs/APPLICATION_OWNERSHIP_GUIDE.md
- docs/REPORTING_GUIDE.md
- docs/PII_SECURITY_GUIDE.md
- docs/TESTING_GUIDE.md
- docs/DEMO.md
- docs/VERIFICATION.md
- CHANGELOG.md

Include Mermaid architecture and sequence diagrams.

Explain each major layer, its purpose and communication flow with business examples.

Document the limitations of local synthetic authentication and in-memory sessions.

Do not claim production-grade security certification.

## 34. Local development instructions

Provide Windows CMD and IntelliJ IDEA instructions.

Do not require PowerShell.

Document:

- Java 25 setup
- Gradle wrapper setup
- Enterprise Nexus configuration
- Synthetic password initialization
- Build commands
- Test commands
- Application startup
- Login page access
- REST API verification
- Session handoff verification
- Authorization verification
- Logout verification
- MCP integration

Expected commands:

gradlew.bat clean build

gradlew.bat bootRun

Use the actual generated application artifact name.

## 35. Implementation phases

Phase 00 — Project foundation.

Phase 01 — Synthetic models and repositories.

Phase 02 — Data relationship validation.

Phase 03 — Spring Security authentication.

Phase 04 — Thymeleaf login pages.

Phase 05 — Secure login transaction and MCP session handoff.

Phase 06 — Session management and logout.

Phase 07 — RBAC policy.

Phase 08 — Merchant hierarchy authorization.

Phase 09 — Application ownership authorization.

Phase 10 — Merchant APIs.

Phase 11 — Program and promotion APIs.

Phase 12 — Application and prequalification APIs.

Phase 13 — Financing and reporting APIs.

Phase 14 — Dynamic query framework.

Phase 15 — PII protection and audit logging.

Phase 16 — Automated security and integration testing.

Phase 17 — API contract publication and documentation.

Design authorization and response security from the beginning.

Compile and run applicable tests after each major phase.

## 36. Final acceptance criteria

The backend must demonstrate:

1. Pankaj can authenticate using synthetic credentials.
2. Pankaj receives only owned applications for M1001.
3. Rahul cannot access Pankaj's applications.
4. Amit can access all applications for M1001.
5. Amit cannot access unrelated merchants.
6. Neha can access HQ and descendant applications.
7. Vijay can access only owned applications across HQ descendants.
8. Kiran receives different permissions according to merchant role.
9. Reports reflect authorized application records only.
10. Logout revokes the session.
11. Expired sessions are rejected.
12. Restricted PII is not returned.
13. No actual enterprise API is called.
14. Backend API contracts are documented and match actual implementation.

Create the actual application.

Run the Gradle build and automated tests.

Provide the actual project location, package structure, API inventory, synthetic user setup, test results, known limitations and MCP integration instructions.

Do not modify the existing rfaic-business-mcp-poc application as part of this task.

Start implementation now.
