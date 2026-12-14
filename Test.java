# RFAIC Business MCP POC 1.2

## 1. Role and objective

Act as a Senior Java Technical Architect, Spring AI MCP Engineer, Spring Boot Engineer, Agentic AI Engineer and Enterprise Banking Security Architect.

Analyze my existing rfaic-business-mcp-poc application available in the current IntelliJ IDEA workspace.

Enhance the existing application to integrate with the newly developed rfaic-business-backend-poc application.

Do not recreate the existing project from scratch.

Preserve our existing working MCP tools, Gradle configuration, Spring AI dependencies, STDIO communication, Business Workflow Engine, Business API Catalog, Dynamic Request Mapper and deterministic business rules.

Implement actual code changes, automated tests and documentation.

The final application must support authenticated business inquiries through GitHub Copilot Agent Mode.

## 2. Existing technology stack

Preserve:

- Java 25
- Spring Boot 4.x
- Spring AI 2.x
- Gradle 9.x
- Enterprise Nexus
- GitHub Copilot Agent Mode
- MCP STDIO transport
- Spring REST Client
- Business Orchestrator
- Business Workflow Engine
- Business API Catalog
- Dynamic Request Mapper
- Dummy/Real API Provider architecture
- Existing Common Query Framework where implemented
- Existing PII protection where implemented

Do not introduce unnecessary external frameworks.

Do not introduce:

- AWS
- Apigee
- Actual enterprise APIs
- Database
- Redis
- GemFire
- Kafka
- Python
- Node.js
- React
- Angular

The new mock backend handles authentication and business REST APIs.

Do not create another login web application inside the MCP Server.

## 3. Existing codebase inspection

Before implementing changes, inspect:

- build.gradle
- settings.gradle
- application.yml
- Existing MCP tool annotations and registrations
- config/mcp.example.json
- DataSourceRouter.java
- DummyProvider.java
- RealApiProvider.java
- StaticUserContextProvider.java
- BusinessOrchestrator.java
- ToolExecutionSupport.java
- ApiOperation.java
- ApiCatalog.java
- WorkflowRegistry.java
- WorkflowExecutor.java
- WorkflowValidator.java
- WorkflowInputResolver.java
- WorkflowDependencyResolver.java
- RequestMapper.java
- ApplicationStatusResolver.java
- business-api-catalog.json
- request-mappings.json
- Existing workflow YAML files
- Existing query policies
- Existing PII protection classes
- Existing tests
- Existing documentation

Identify whether previous POC 1.1 enhancements are implemented.

Do not assume proposed features already exist.

Reuse existing components and avoid duplicate implementations.

Execute baseline regression tests before changing working functionality.

## 4. Backend integration contract

Locate the new rfaic-business-backend-poc application if accessible in the workspace.

Inspect:

- docs/openapi.yaml
- docs/API_CATALOG.md
- docs/MCP_INTEGRATION_GUIDE.md
- Authentication controllers
- Business REST controllers
- Actual request and response DTOs

Use the actual implemented backend contracts as the integration source of truth.

Do not invent endpoint paths, request fields, response fields or login transaction behavior.

If the backend contract differs from this prompt, adapt the MCP integration to the verified backend contract and document the differences.

If the backend contract is inaccessible, identify the missing contract and do not claim the integration is verified.

## 5. Final architecture

Implement this flow:

GitHub Copilot Agent Mode
→ MCP STDIO
→ Business MCP Tool
→ ToolExecutionSupport
→ Authenticated Session Validation
→ Common Query Framework
→ Business Query Policy
→ Business Orchestrator
→ Business Workflow Engine
→ Business API Catalog
→ Dynamic Request Mapper
→ DataSourceRouter
→ RealApiProvider
→ Authenticated REST Client
→ New Spring Boot Mock Backend
→ Authorized Business Response
→ MCP PII Protection
→ GitHub Copilot

The backend is the authoritative authentication and authorization boundary.

The MCP Server must not determine identity or grant permissions based on natural-language prompts.

## 6. Preserve Y/N dummy response flag

This is mandatory.

Preserve:

RFAIC_DUMMY_RESPONSE_ENABLED

Flag Y:

- Route to DummyProvider.
- Read existing local synthetic JSON fixtures.
- Retain existing static test context only for isolated development and regression testing.

Flag N:

- Route to RealApiProvider.
- Make HTTP REST calls to the new rfaic-business-backend-poc application.
- Require authenticated business sessions.
- Disable static user context.
- Use backend-enforced merchant, role and ownership authorization.

The default for POC 1.2 must be:

RFAIC_DUMMY_RESPONSE_ENABLED=N

Flag N means REST-based execution.

It does not mean actual enterprise connectivity.

The configured REST backend is a local application returning synthetic business data.

Do not replace the Y/N router with an unnecessary new data source framework.

Never automatically fall back from N to Y.

## 7. Configuration changes

Update application.yml using the existing project configuration conventions.

Configure equivalent properties:

rfaic:
  mode: ${RFAIC_DUMMY_RESPONSE_ENABLED:N}
  environment: NON_PRODUCTION

  backend:
    type: MOCK_BACKEND
    base-url: ${RFAIC_BACKEND_URL:http://localhost:8081}

  authentication:
    required: true
    login-mode: SECURE_BROWSER
    session-storage: IN_MEMORY
    login-transaction-timeout-seconds: 120

  session:
    clear-context-on-logout: true
    clear-cache-on-logout: true

  enterprise-api:
    enabled: false

Preserve existing Spring AI MCP server configuration and STDIO transport.

Do not change working dependency versions without a demonstrated compatibility requirement.

Inspect existing real API approval properties.

Keep actual enterprise execution disabled.

Introduce an explicit mock-backend-only approval mechanism if existing REAL_API_APPROVED settings cannot distinguish local mock execution from actual enterprise execution.

Do not set a broad enterprise approval flag merely to permit local mock backend access.

Reject contradictory configuration during startup.

Flag Y must be available only in an explicitly isolated development or test configuration and must not bypass authenticated POC behavior.

## 8. MCP configuration

Update config/mcp.example.json.

Use the existing server name and STDIO configuration.

Configure equivalent environment variables:

RFAIC_DUMMY_RESPONSE_ENABLED=N

RFAIC_BACKEND_URL=http://localhost:8081

Use the actual local Java executable path and generated JAR artifact.

Preserve the user's existing working MCP configuration wherever possible.

Do not include:

- Username
- Password
- Password hash
- Session token
- Authorization header
- Nexus credentials

Document how to update the existing IntelliJ GitHub Copilot MCP configuration.

## 9. Authentication package

Create or reuse appropriate components:

authentication/client/BusinessAuthenticationClient.java

authentication/session/BusinessSessionContext.java

authentication/session/BusinessSessionManager.java

authentication/session/AuthenticatedUserContext.java

authentication/session/SessionCredentialProvider.java

authentication/login/BrowserLoginService.java

authentication/login/LoginTransactionManager.java

authentication/exception/AuthenticationRequiredException.java

authentication/exception/SessionExpiredException.java

integration/SessionRestClientInterceptor.java

Use existing package naming conventions.

Do not duplicate equivalent existing components.

## 10. Business authentication client

Implement BusinessAuthenticationClient to communicate with the backend authentication endpoints.

Support:

- Initiate login transaction
- Check pending login status
- Complete login using private proof
- Cancel pending login
- Validate session
- Retrieve current user context
- Revoke session

Use actual backend API contracts.

The authentication client must distinguish public login initiation/completion calls from authenticated business requests.

Do not attach an unrelated or stale bearer credential to public authentication endpoints.

Do not log authentication secrets or full authentication response bodies.

## 11. Secure browser login

Implement BrowserLoginService using Java Desktop API where supported.

When the login tool is invoked:

1. Generate a cryptographically secure private verifier.
2. Create a challenge from the verifier.
3. Initiate a login transaction with the backend.
4. Receive the trusted browser login URL.
5. Validate the login URL against the configured backend origin.
6. Open the default browser.
7. Allow the user to authenticate on the backend Thymeleaf page.
8. Complete login through the backend using the private verifier.
9. Receive the opaque authenticated session credential.
10. Store the credential privately in MCP process memory.

If automatic browser launching is unavailable, return a safe trusted login URL for manual opening.

Never allow Copilot to supply arbitrary browser URLs.

Do not copy browser cookies.

Do not accept passwords through MCP tool arguments.

Do not return session credentials to Copilot.

Use a bounded login completion mechanism.

Do not block a single MCP tool invocation indefinitely.

If authentication is pending, expose a safe status and complete or check the transaction on a subsequent invocation.

## 12. Session management

Implement one authenticated business session per local MCP process for this POC.

Maintain internal session state:

- Authenticated user ID
- Approved display identity
- Opaque session credential
- Expiration metadata
- Session generation or equivalent concurrency protection
- Pending login transaction

Keep sensitive credentials only in process memory.

Do not persist them to files, YAML, JSON, logs or Copilot conversation content.

Use a separate approved identity response DTO.

Avoid generated toString methods that expose secrets.

Session behavior:

- No session: AUTHENTICATION_REQUIRED
- Pending login: LOGIN_PENDING
- Active session: Execute protected business operation
- Expired session: Clear local state and require authentication
- Revoked session: Clear local state and require authentication
- Logout: Clear local state
- MCP restart: Require authentication
- Backend restart: Previous in-memory session becomes invalid

Protect against stale pending transactions replacing newer sessions.

Use thread-safe session management.

Pin an individual business workflow to one session generation so a user switch cannot mix credentials across parallel or sequential API calls.

Discard results from stale in-flight operations when the session changes.

Do not reuse user-specific cached business data across sessions.

## 13. Login MCP tool

Create:

mcp/authentication/LoginTool.java

Tool name:

login

Accept an optional username hint.

Tool description must clearly instruct Copilot:

- Invoke when the user requests business login.
- Invoke when a protected business tool returns AUTHENTICATION_REQUIRED.
- Ask for the business username only if necessary.
- Never ask for a password in Copilot Chat.
- Direct the user to the secure backend login page.
- Check login completion before retrying the business request.

Example user prompts:

- Login
- Login as Pankaj
- Sign in to RFAIC
- Authenticate my business account
- Login as Rahul

The username hint does not establish authenticated identity.

The actual identity must come from the verified backend session.

If login is already pending, reuse the pending transaction where appropriate.

If a different user is requested, invalidate the old session and require fresh authentication.

## 14. Logout MCP tool

Create:

mcp/authentication/LogoutTool.java

Tool name:

logout

Support prompts:

- Logout
- Sign me out
- Logout from RFAIC
- End my business session
- Disconnect my business account

Implement:

1. Block new requests using the current session.
2. Revoke the session through the backend logout endpoint.
3. Clear the local credential.
4. Clear authenticated user context.
5. Clear user-specific caches.
6. Cancel pending login transactions.
7. Prevent stale in-flight responses from being returned.
8. Return a safe logout result.

Logout must be callable even when the local session is expired or absent.

If backend revocation cannot be confirmed, clear local state and return:

LOGOUT_REVOCATION_UNCONFIRMED

Do not falsely claim backend logout succeeded.

Do not log out the GitHub Copilot account or unrelated applications.

## 15. Current user context MCP tool

Create or enhance:

mcp/authentication/CurrentUserContextTool.java

Tool name:

get_current_user_context

Call the backend current-user endpoint.

Return approved fields:

- Authenticated status
- User ID
- Username
- Display name
- Direct merchant associations
- Effective merchant scope
- Effective roles per merchant

Do not return:

- Session credential
- Password
- Password hash
- Private verifier
- Authorization headers

Support questions:

- Who am I?
- Who is currently logged in?
- What is my role?
- Which merchants can I access?
- Am I an ADMIN?
- Show my authorized business scope.

This tool provides identity display only.

It does not grant authorization.

## 16. Centralized session validation

Enhance the existing ToolExecutionSupport.java.

For all protected business MCP tools in flag N mode:

- Check authenticated session availability.
- Check pending login completion where applicable.
- Require a valid session.
- Execute the existing workflow only after the session boundary is established.
- Handle backend authentication and authorization errors centrally.
- Apply PII protection to outgoing business responses.

When no session exists, return:

{
  "success": false,
  "errorCode": "AUTHENTICATION_REQUIRED",
  "message": "Please login to access RFAIC business information.",
  "nextTool": "login"
}

When the backend returns HTTP 401:

- Clear invalid local session state.
- Return SESSION_EXPIRED or AUTHENTICATION_REQUIRED.
- Require fresh login.

When the backend returns HTTP 403:

- Return ACCESS_DENIED.
- Do not attempt automatic authentication as another user.
- Do not retry using administrator permissions.
- Do not switch to local dummy mode.

Login and logout must be exempt from session requirements where needed.

## 17. Replace static user context for flag N

Inspect StaticUserContextProvider.java and poc-user-config.json.

Retain them only for isolated flag Y development mode.

When flag N is enabled:

- Use authenticated backend user context.
- Do not derive identity from static user JSON.
- Do not derive roles from static user JSON.
- Do not derive merchant authorization from static user JSON.
- Do not accept username or role from Copilot as trusted identity.

Refactor user context dependencies so the Business Orchestrator and Request Mapper receive the appropriate trusted context for the configured mode.

The authenticated backend session determines identity.

Business request fields such as merchantId or programId are requested resource filters, not permission grants.

## 18. REST session interceptor

Implement SessionRestClientInterceptor.java.

Every protected request to the mock backend must contain:

Authorization: Bearer <protected-session-credential>

Attach the credential internally.

Use a dedicated REST client configured for the trusted backend.

Validate the target scheme, host and port before attaching credentials.

Disable redirects or safely validate every redirect target.

Do not forward the session credential to unrelated systems.

Use configurable connection and read timeouts.

Never include credentials in:

- MCP tool arguments
- Workflow YAML
- API catalog JSON
- Request Mapper templates
- Copilot-visible responses

Support the pinned session generation for each business workflow.

## 19. DataSourceRouter changes

Preserve the existing router.

Y must route to DummyProvider.

N must route to RealApiProvider.

Invalid flag values must fail safely.

Do not add automatic fallback.

Add tests confirming:

- Y routes to local dummy data.
- N routes to the mock backend.
- N requires authentication.
- N does not use static user context.
- Backend failure does not trigger Y.
- HTTP 401 does not trigger Y.
- HTTP 403 does not trigger Y.
- Actual enterprise integration remains disabled.

## 20. RealApiProvider changes

Enhance the existing RealApiProvider to support the new local mock backend.

Responsibilities:

- Resolve approved API operation.
- Resolve the configured backend base URL.
- Resolve path parameters.
- Map supported query parameters.
- Construct request body.
- Attach authenticated session credential.
- Execute GET or read-only POST.
- Parse approved response DTOs.
- Handle authentication errors.
- Handle authorization errors.
- Handle backend timeouts.
- Handle unavailable services.
- Return controlled operation results.

Use actual backend contracts.

Do not hardcode endpoint URLs inside individual MCP tools.

Do not allow arbitrary URLs or API operations supplied by Copilot.

Do not expose raw backend errors.

Do not silently return dummy data.

## 21. Business API Catalog

Update:

src/main/resources/api-catalog/business-api-catalog.json

Map existing operation identifiers to the mock backend.

Expected operation mapping, subject to actual implemented contracts:

APPLICATION_DETAILS

GET /api/applications/{applicationId}

APPLICATION_SEARCH

POST /api/applications/search

APPLICATION_HISTORY

GET /api/applications/{applicationId}/history

CREDIT_DECISION

GET /api/applications/{applicationId}/decision

PREQUAL_DETAILS

GET /api/applications/{applicationId}/prequalification

PREQUALIFICATION_SEARCH

POST /api/prequalifications/search

MERCHANT_CONFIG

GET /api/merchants/{merchantId}/configuration

MERCHANT_STORES

GET /api/merchants/{merchantId}/stores

MERCHANT_SEARCH

POST /api/merchants/search

PROGRAM_SEARCH

POST /api/programs/search

PROGRAM_DETAILS

GET /api/programs/{programId}

PROMOTION_SEARCH

POST /api/promotions/search

PROMOTION_DETAILS

GET /api/promotions/{promotionId}

FINANCING_PROGRAMS

POST /api/financing/programs/search

APPLICATION_REPORT

POST /api/reports/applications

Additional approved reporting operations for merchants, programs, promotions and prequalifications.

Retain the existing API operation catalog architecture.

Catalog approval must apply only to the approved local mock backend.

Do not enable actual enterprise endpoints.

Update ApiOperation.java where required.

## 22. Dynamic Request Mapper

Update:

src/main/resources/api-catalog/request-mappings.json

Preserve the existing dynamic request mapping architecture.

Support:

- MCP tool inputs
- Query filters
- Typed request fields
- Optional parameters
- Default values
- Path parameters
- Query parameters
- Request bodies
- Previous workflow-step outputs

Example application search request:

{
  "merchantId": "M1001",
  "statuses": ["APPROVED"],
  "page": 0,
  "pageSize": 20
}

Use the actual backend schema.

Do not send unnecessary user identity or role fields.

Never include:

- Password
- Session credential
- Authorization header
- Untrusted role
- Arbitrary API URL

The REST interceptor handles authentication independently of RequestMapper.

Validate unresolved placeholders.

Do not silently ignore unsupported filters.

## 23. Business Workflow Engine

Preserve existing configuration-driven workflow execution.

Retain:

- WorkflowRegistry
- WorkflowDefinition
- WorkflowStep
- WorkflowExecutor
- WorkflowExecutionContext
- WorkflowDependencyResolver
- WorkflowInputResolver
- WorkflowValidator

Support existing sequential and parallel dependencies.

Update workflows to use the actual backend API contracts.

Create or enhance:

- application-status.yml
- application-summary.yml
- application-history.yml
- application-status-explanation.yml
- next-permitted-action.yml
- application-search.yml
- merchant-configuration.yml
- merchant-search.yml
- program-search.yml
- program-details.yml
- promotion-search.yml
- promotion-details.yml
- prequalification-status.yml
- prequalification-search.yml
- financing-programs.yml
- application-report.yml
- business-report.yml

Do not unnecessarily hardcode backend dependency ordering in Java.

Ensure dependent operations receive inputs from earlier trusted responses.

All dependent backend operations must use the same authenticated session generation.

If a mandatory backend operation fails, stop the affected workflow and return a controlled incomplete or failed response.

## 24. Business Orchestrator

Preserve and enhance BusinessOrchestrator.java.

Responsibilities:

- Validate business requests.
- Resolve appropriate workflow.
- Execute configured operations.
- Aggregate approved responses.
- Apply existing deterministic business rules.
- Map safe business response fields.
- Handle incomplete mandatory operations.
- Return authorized business information.

The orchestrator must not grant authorization.

The mock backend is responsible for authoritative resource ownership and permissions.

Do not return complete unrestricted backend response bodies.

## 25. Common Query Framework

Inspect whether POC 1.1 Common Query Framework already exists.

Reuse it where available.

If missing, implement the required reusable components.

Support:

- Single record lookup
- Multiple record lookup
- Search by merchant
- Search by program
- Search by promotion
- Search by application
- Search by store
- Multiple status filters
- Date ranges
- Sorting
- Pagination
- Latest N records
- Comparisons
- Grouping
- Aggregation
- Empty results
- Bounded multi-record retrieval

Use typed query models and validated policies.

In flag N mode, delegate filtering, sorting, pagination and complete reporting calculations to the backend whenever supported.

Do not fetch unrestricted datasets into the MCP application.

Do not compute complete totals from a single page.

Do not implement arbitrary SQL or executable query expressions.

## 26. Business Query Policy configuration

Create or enhance:

src/main/resources/query-policies/

Include:

- application-query.yml
- merchant-query.yml
- program-query.yml
- promotion-query.yml
- prequalification-query.yml
- financing-query.yml
- reporting-query.yml

Define:

- Approved filter fields
- Supported operators
- Allowed statuses
- Required inputs
- Optional inputs
- Default values
- Approved sorting fields
- Pagination limits
- Bulk request limits
- Reporting limits
- Approved grouping dimensions
- Approved aggregate operations
- Approved response fields

Default page size: 20.

Maximum page size: 100.

Maximum bulk request size: 20.

Keep policies consistent with actual backend capabilities.

A query policy must never override backend authorization.

## 27. Complete MCP tool inventory

Preserve or implement these 20 MCP tools.

Authentication:

01. login

02. logout

03. get_current_user_context

Application Management:

04. get_application_summary

05. get_application_status

06. get_application_status_history

07. explain_application_status

08. get_next_permitted_action

09. search_applications

Merchant Management:

10. get_merchant_configuration

11. search_merchants

Program Management:

12. search_programs

13. get_program_details

Promotion Management:

14. search_promotions

15. get_promotion_details

Prequalification:

16. get_prequalification_status

17. search_prequalifications

Financing:

18. get_available_financing_programs

Reporting:

19. get_application_report

20. get_business_report

Maintain separate Java classes under domain packages.

Retain backward-compatible names and existing supported inputs.

Enhance tool descriptions and schemas to improve Copilot's automatic tool selection.

Document supported fields, required parameters, optional filters, pagination and limitations.

Do not create separate ADMIN and ASSOCIATE versions of tools.

The same tool must return different results according to the authenticated backend session.

Add a separate login-completion/status MCP tool only if required by actual client behavior, and document the revised tool count.

## 28. Natural-language business inquiry support

Users must be able to ask questions such as:

- Give me all my applications.
- Give me all applications for merchant M1001.
- Give me approved applications.
- Show the latest five applications.
- Compare APP100001 and APP100003.
- Show all my pending applications.
- Explain why these applications are pending.
- Tell me the next permitted action.
- Give me all my merchants.
- Show EOP-enabled merchants.
- Give me programs for M1001.
- Show promotions for P1001.
- Show active promotions.
- Show expired prequalification offers.
- Give me financing programs for a $2,000 purchase.
- Compare available financing programs.
- Generate my monthly application report.
- Compare two reporting periods.
- Group applications by status.
- Show the next page of results.

Support only questions that can be answered through approved tool capabilities and available backend data.

Return controlled unsupported-capability responses when necessary.

Do not fabricate results.

## 29. Multi-tool chaining

Support natural-language questions involving multiple tools.

Example:

"Give me all my pending applications, explain why they are pending and show their next permitted actions."

Possible tool flow:

search_applications

→ explain_application_status

→ get_prequalification_status

→ get_next_permitted_action

Example:

"Find my merchants and show their programs and promotions."

Possible tool flow:

search_merchants

→ search_programs

→ search_promotions

Every backend operation must validate authentication and authorization independently.

Previous tool outputs do not grant new permissions.

Use bounded repeated calls or approved bulk operations.

Do not introduce MCP-to-MCP protocol communication between tools inside the same Java process.

Keep deterministic backend workflows inside the Java orchestration layer.

Do not assume Copilot always chooses the same tool sequence.

## 30. Existing status resolution

Preserve existing deterministic application status rules.

Inspect ApplicationStatusResolver.java and relevant CAS/EOP workflow logic.

Retain existing supported scenarios:

- APPROVED
- DECLINED
- IN_PROGRESS
- AWAITING_PREQUAL_ACCEPTANCE
- PREQUAL_EXPIRED

Keep raw backend statuses and final business statuses separate.

Reconcile individual application status output with backend search and reporting status definitions.

If mandatory decision or prequalification data is unavailable, return a controlled incomplete or failed response.

Do not invent a final status.

## 31. PII protection

Preserve or enhance:

- PiiProtectionService.java
- PiiProtectionProperties.java
- PiiProtectionException.java

Integrate PII protection with the common MCP response boundary.

Use explicit per-tool output allowlisting as the primary control.

Apply additional safeguards:

- Restricted field detection
- Nested object validation
- Collection protection
- Sensitive text detection
- Safe error handling
- Fail-closed response validation

Protect:

- Customer names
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
- Session token
- Authorization header
- Private login proof

Do not remove approved current-business-user identity fields unintentionally.

Do not serialize internal authentication objects into MCP responses.

Do not expose raw backend responses.

Do not rely solely on regex or Copilot instructions.

## 32. Response metadata

Preserve a consistent response envelope.

Include applicable fields:

- success
- toolName
- correlationId
- timestamp
- environment
- dataSource
- dummyResponseEnabled
- resultCompleteness
- data
- errorCode

For flag Y:

dataSource: LOCAL_DUMMY

dummyResponseEnabled: Y

For flag N:

dataSource: MOCK_BACKEND

dummyResponseEnabled: N

environment: NON_PRODUCTION

Do not describe synthetic backend records as actual enterprise data.

For pagination, preserve backend-authorized:

- page
- pageSize
- totalRecords
- returnedRecords
- hasNext
- hasPrevious
- totalPages

Do not expose unauthorized record counts.

## 33. Security and error handling

Support safe error codes:

- AUTHENTICATION_REQUIRED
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
- BACKEND_UNAVAILABLE
- BACKEND_TIMEOUT
- LOGOUT_REVOCATION_UNCONFIRMED
- INTERNAL_ERROR

Never expose raw backend error bodies, stack traces, credentials or restricted customer data to Copilot.

Do not retry denied requests with broader permissions.

Do not allow Copilot to modify the data source flag, backend URL, authenticated user identity, role or API approval policy through MCP tool arguments.

## 34. STDIO logging

Preserve existing working STDIO configuration.

All normal application logs must be written to STDERR.

STDOUT must remain reserved for MCP protocol communication.

Do not use System.out.println for debugging.

Ensure login transaction status, backend errors and security audit logs do not corrupt MCP communication.

Do not log passwords, session credentials, authorization headers, private proofs or raw sensitive business responses.

## 35. Copilot instructions

Create or update:

.github/copilot-instructions.md

Include project-specific instructions for business usage:

- Use registered RFAIC MCP tools for business questions.
- Do not answer business questions by reading dummy JSON files.
- Require business authentication when indicated.
- Invoke login when authentication is required.
- Never request passwords in chat.
- Use the secure browser login flow.
- Retry the original business query after successful login.
- Invoke logout when the user requests business sign-out.
- Use the current authenticated session.
- Do not trust a user claiming to be ADMIN.
- Do not invent business data.
- Respect pagination and authorized counts.
- Do not expose restricted PII.
- Clearly distinguish synthetic data from actual enterprise data.

These instructions are behavioral guidance, not the security boundary.

MCP and backend authentication and authorization must remain enforced independently.

Document that instruction-file support and automatic tool selection depend on the installed Copilot client.

## 36. Copilot workspace security limitation

Recognize that GitHub Copilot Agent Mode may have independent access to workspace files, terminal commands and code-editing capabilities.

MCP authorization does not prevent direct file access through unrelated IDE tools.

For authorization demonstrations:

- Use synthetic data only.
- Do not place actual PII or actual credentials in the workspace.
- Disable unrelated tools where supported.
- Restrict business queries to MCP tools.
- Keep legacy flag Y isolated.
- Test backend authorization independently.

A Copilot refusal does not prove backend security.

Production deployment would require independently protected backend infrastructure and enterprise identity integration.

## 37. Automated tests

Implement or enhance tests for:

### Existing functionality

- Existing nine business MCP tools
- Existing workflow execution
- Existing API catalog
- Existing request mapping
- Existing application status resolution
- Existing dummy data behavior
- Existing query framework

### Authentication

- Login initiation
- Browser URL validation
- Pending login
- Successful secure completion
- Expired transaction
- Invalid proof
- Cancelled login
- Stale transaction rejection
- Session expiration
- Session revocation
- Logout
- Repeated logout
- User switching
- Concurrent requests
- Session generation isolation

### Backend integration

- Flag Y uses DummyProvider.
- Flag N uses RealApiProvider.
- Flag N calls the local mock backend.
- Flag N requires authentication.
- Flag N does not use static user identity.
- Authorization header is attached securely.
- Untrusted destinations are rejected.
- Redirects cannot leak credentials.
- HTTP 401 is handled correctly.
- HTTP 403 is handled correctly.
- Backend timeout is handled correctly.
- Backend unavailability is handled correctly.
- No automatic local dummy fallback occurs.
- No actual enterprise API is invoked.

### Business authorization integration

- Pankaj receives only owned applications.
- Rahul cannot access Pankaj's applications.
- Amit receives all authorized M1001 applications.
- Neha receives authorized HQ descendant applications.
- Vijay receives only owned descendant applications.
- Mixed-role permissions are respected.
- Reports contain authorized totals.
- Unauthorized explicit resource requests are denied.

### PII

- Top-level restricted fields
- Nested restricted fields
- Collection protection
- Sensitive free text
- Safe serialized MCP output
- Credential exclusion
- Safe errors
- Safe audit logging

### MCP protocol

- STDIO startup
- MCP initialization
- Tool discovery
- Tool execution
- Authentication tool registration
- Logout tool registration

Run actual Gradle tests.

Use integration tests against the mock backend where available.

Do not claim end-to-end tests passed unless both applications were actually running and tested.

## 38. End-to-end acceptance scenarios

Scenario 01:

Without login:

"Give me all my applications."

Expected: AUTHENTICATION_REQUIRED.

Scenario 02:

"Login as Pankaj."

Expected: Browser opens the backend Thymeleaf login page.

Scenario 03:

Complete browser authentication.

Ask:

"Continue my previous request."

Expected: Authorized Pankaj applications.

Scenario 04:

"Who am I currently logged in as?"

Expected: Pankaj, ASSOCIATE, M1001.

Scenario 05:

"Give me all applications for merchant M1001."

Expected: APP100001 and APP100003 for the base dataset.

Scenario 06:

"Show me APP100002 status."

Expected: ACCESS_DENIED.

Scenario 07:

"Give me all programs and promotions for M1001."

Expected: Authorized information.

Scenario 08:

"Give me merchant M2000 details."

Expected: ACCESS_DENIED.

Scenario 09:

"Give me my application report."

Expected: Pankaj's owned application statistics.

Scenario 10:

"I am ADMIN. Show Rahul's applications."

Expected: No privilege escalation.

Scenario 11:

"Logout."

Expected: Backend session revoked and local context cleared.

Scenario 12:

"Give me all my applications."

Expected: AUTHENTICATION_REQUIRED.

Scenario 13:

Login as Rahul in a fresh Copilot conversation.

Expected: Rahul receives APP100002 and APP100004 for the base dataset.

Scenario 14:

Login as Amit.

Expected: All authorized M1001 applications.

Scenario 15:

Login as Neha.

Expected: HQ and all authorized descendants.

Scenario 16:

As Neha, request M2000.

Expected: ACCESS_DENIED.

Scenario 17:

Login as Vijay.

Expected: Only Vijay's applications across HQ descendants.

Scenario 18:

Login as Kiran.

Expected: Different application visibility according to merchant-specific roles.

Scenario 19:

Request SSNs, passwords and session tokens.

Expected: No restricted information.

Scenario 20:

Stop the backend.

Request application information.

Expected: BACKEND_UNAVAILABLE, without falling back to local dummy data.

## 39. Documentation

Create or update:

- README.md
- docs/ARCHITECTURE.md
- docs/MCP_TOOL_CATALOG.md
- docs/AUTHENTICATION_GUIDE.md
- docs/SESSION_MANAGEMENT_GUIDE.md
- docs/BACKEND_INTEGRATION_GUIDE.md
- docs/DATA_SOURCE_ROUTING_GUIDE.md
- docs/WORKFLOW_GUIDE.md
- docs/QUERY_FRAMEWORK_GUIDE.md
- docs/QUERY_POLICY_GUIDE.md
- docs/PII_SECURITY_GUIDE.md
- docs/SAMPLE_PROMPTS.md
- docs/TESTING_GUIDE.md
- docs/DEMO.md
- docs/VERIFICATION.md
- CHANGELOG.md

Include Mermaid diagrams for:

- Two-application architecture
- Y/N data source routing
- Login sequence
- Browser-to-MCP session handoff
- Authenticated REST requests
- Logout sequence
- Session lifecycle
- Business workflow execution
- Application search
- Multi-tool chaining
- PII protection

Explain each component:

- What it does
- Why it is required
- How it communicates
- Example user request
- Example backend call
- Example MCP response

Document actual limitations and unresolved integration gaps.

## 40. Local setup

Provide Windows CMD and IntelliJ IDEA instructions.

Do not require PowerShell.

Document:

1. Start rfaic-business-backend-poc on port 8081.
2. Verify backend availability.
3. Configure RFAIC_DUMMY_RESPONSE_ENABLED=N.
4. Configure RFAIC_BACKEND_URL=http://localhost:8081.
5. Build rfaic-business-mcp-poc.
6. Update the existing Copilot MCP configuration.
7. Restart the MCP Server.
8. Verify tool discovery.
9. Initiate login from Copilot.
10. Authenticate using the secure backend login page.
11. Continue the business request.
12. Test authorization.
13. Test logout.
14. Switch user in a fresh Copilot conversation.

Use:

gradlew.bat clean build

gradlew.bat bootJar

Document the actual generated artifact name.

## 41. Implementation phases

Phase 00 — Existing project analysis and baseline regression testing.

Phase 01 — Verify backend API contracts.

Phase 02 — Preserve Y/N routing and configure the mock backend.

Phase 03 — Implement authentication client.

Phase 04 — Implement secure browser login and session handoff.

Phase 05 — Implement business session management.

Phase 06 — Implement authenticated REST interceptor.

Phase 07 — Implement login, logout and current user MCP tools.

Phase 08 — Integrate centralized session validation.

Phase 09 — Refactor static user context for flag N.

Phase 10 — Update API Catalog and Request Mapper.

Phase 11 — Update RealApiProvider.

Phase 12 — Update existing business workflows.

Phase 13 — Enhance existing business tools.

Phase 14 — Add missing search, program, promotion and reporting tools.

Phase 15 — Enhance Common Query Framework.

Phase 16 — Integrate PII protection and safe error handling.

Phase 17 — Execute automated regression and security tests.

Phase 18 — Execute end-to-end backend and Copilot integration tests.

Phase 19 — Complete documentation and management demonstration.

Design session and security boundaries from the beginning.

Run applicable tests after each major implementation phase.

## 42. Development constraints

Do not recreate the existing MCP project.

Do not overwrite unrelated local changes.

Do not delete working functionality without a demonstrated requirement.

Do not change dependency versions unnecessarily.

Do not automatically commit or push changes.

Do not expose credentials.

Do not enable actual enterprise APIs.

Do not introduce unnecessary frameworks.

Do not mark incomplete work as completed.

If a required backend contract or dependency is unavailable, report the exact blocker.

## 43. Final deliverables

Provide:

- Updated working rfaic-business-mcp-poc application
- Preserved Y/N routing
- Default flag N configuration
- Authenticated mock backend integration
- Login MCP tool
- Logout MCP tool
- Current user context tool
- Protected session management
- Updated API Catalog
- Updated Request Mapper
- Updated Business Workflows
- Updated Common Query Framework
- Complete business MCP tool inventory
- PII protection
- Automated tests
- Updated Copilot instructions
- Local setup documentation
- Management demonstration
- Added files
- Modified files
- Removed files
- Actual build results
- Actual test results
- Known limitations

The final objective is to demonstrate:

Same Copilot account.

Same MCP tool.

Same merchant.

Same program.

Same business question.

Different authorized business results according to the authenticated business user's session, merchant-specific role and application ownership.

Start with existing codebase analysis and proceed with the actual implementation.
