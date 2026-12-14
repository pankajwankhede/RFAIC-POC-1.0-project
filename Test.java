Act as a Senior Java Technical Architect, Spring AI Engineer, Agentic AI Engineer and Enterprise Banking Security Architect.

Analyze my existing RFAIC Business MCP POC 1.0 project available in the current IntelliJ workspace and upgrade it to:

RFAIC Business MCP POC 1.1 — Dynamic Business Query Framework & PII Protection.

## 1. Current project baseline

The existing application is working successfully with GitHub Copilot Agent Mode.

Current technology stack:

- Java 25
- Spring Boot 4.x
- Spring AI 2.x
- Gradle 9.x
- Model Context Protocol (MCP)
- STDIO transport
- GitHub Copilot Agent Mode
- Enterprise Nexus
- Java-based Business Orchestrator
- Configuration-driven Business Workflow
- Business API Catalog
- Dynamic Request Mapper
- Dummy/Real API Data Source Router
- Static User Context
- Deterministic Business Rules

First inspect the complete existing codebase, configurations, dummy responses, tests and documentation.

Do not recreate the project from scratch. Reuse the existing architecture, dependency versions, packages and working functionality.

Do not introduce AWS GenAI, Apigee, a database, Python, Node.js, LangChain, LangGraph or additional infrastructure.

## 2. Business objective

Currently, most MCP tools support specific individual business requests.

For example:

"What is the status of APP100001?" works.

However:

"Give me all applications for merchant M1001" is not supported.

Enhance the complete Business MCP Server so users can ask different natural-language business questions involving individual records, multiple records, searching, filtering, sorting, pagination, comparisons, aggregations and multi-tool chaining.

Do not create a separate MCP tool for every variation of a user question.

Build reusable business capabilities that support different question patterns while enforcing approved query policies, backend capabilities and data access restrictions.

## 3. Preserve and enhance existing MCP tools

Retain the following nine MCP tools and maintain backward compatibility:

1. get_application_summary
2. get_application_status
3. get_application_status_history
4. explain_application_status
5. get_next_permitted_action
6. get_merchant_configuration
7. get_prequalification_status
8. get_available_financing_programs
9. get_application_report

Introduce three additional MCP tools:

10. search_applications
11. search_merchants
12. search_prequalifications

Maintain separate Java classes under their respective business domain packages.

Update MCP tool names, descriptions and input schemas where necessary to improve automatic tool selection by GitHub Copilot, without breaking existing callers.

Clearly describe supported inputs, output fields, limitations, read-only behavior and relationships with other MCP tools.

## 4. Common Query Framework

Implement a reusable Common Query Framework instead of duplicating search and filtering logic across MCP tools.

Create appropriate packages and components for:

- SearchRequest
- SearchFilter
- SortRequest
- PaginationRequest
- PaginatedResponse
- DateRange
- QueryValidator
- FilterValidator
- FilterService
- SortingService
- PaginationService
- AggregationService
- QueryService
- QueryPolicy
- QueryPolicyRegistry

Use strongly typed Java models, enums and reusable components wherever appropriate.

Support approved capabilities such as:

- Single record lookup
- Multiple record lookup
- Search by merchant
- Search by application ID
- Search by store
- Multiple status filters
- Date-range filtering
- Sorting
- Pagination
- Total record count
- Grouping
- Aggregation
- Comparison
- Latest N records
- Empty result handling

Do not expose arbitrary SQL, SpEL, executable expressions, dynamic API URLs or unrestricted query execution to Copilot.

## 5. Configuration-driven Business Query Policy

Introduce a new configuration directory:

src/main/resources/query-policies/

Create the following files:

- application-query.yml
- merchant-query.yml
- prequalification-query.yml
- financing-query.yml
- reporting-query.yml

Each query policy should define applicable capabilities such as:

- Supported filter fields
- Supported filter operators
- Allowed status values
- Required parameters
- Optional parameters
- Default values
- Allowed sorting fields
- Default sorting direction
- Pagination limits
- Maximum bulk request size
- Maximum reporting date range
- Allowed grouping fields
- Allowed aggregation operations
- Approved response fields
- Merchant-level access restrictions

Support only explicitly approved filters and operators.

Use EQ, IN and BETWEEN where applicable. Introduce other operators only when there is a demonstrated business requirement.

Use configurable default pagination of 20 records and a maximum page size of 100 records.

Validate query policies during application startup.

Fail safely for invalid configurations.

## 6. Application Management enhancements

Support business inquiries such as:

- Give me all applications for merchant M1001.
- Give me all approved applications for M1001.
- Give me all declined applications.
- Show applications awaiting prequalification acceptance.
- Show all in-progress applications.
- Give me the latest five applications.
- Give me applications created between two dates.
- Give me applications associated with a particular store.
- Compare APP100001 and APP100002.
- Show application history for multiple applications.
- Explain why these applications are pending.
- Tell me the next permitted action for each pending application.
- Show me applications requiring customer follow-up.
- Show the next page of application results.

Implement ApplicationSearchTool.java and the corresponding APPLICATION_SEARCH API operation.

Return paginated approved business records.

Application status filtering must use the authoritative resolved business status, not an unrelated raw backend status.

For real API mode, use existing approved search or bulk APIs. If the backend does not support a requested filter or final business status, return a controlled unsupported-capability response rather than fabricated results.

Do not retrieve unlimited records or execute unbounded per-application API calls.

## 7. Merchant Management enhancements

Implement MerchantSearchTool.java and MERCHANT_SEARCH API operation.

Support questions such as:

- Give me all authorized merchants.
- Show all active merchants.
- Show all inactive merchants.
- Give me merchants enabled for EOP.
- Show merchants supporting prequalification.
- Show merchant configuration for M1001.
- Compare merchant configurations.
- Show stores associated with a merchant.
- Find merchants supporting particular business features.
- Show merchants with pending applications.

Enforce the configured merchant access scope before querying backend systems and before returning results.

Do not interpret "all merchants" as unrestricted enterprise-wide access.

## 8. Prequalification enhancements

Implement PrequalificationSearchTool.java and PREQUALIFICATION_SEARCH API operation.

Support questions such as:

- Give me all prequalified applications for M1001.
- Show offers awaiting acceptance.
- Show expired prequalification offers.
- Show accepted offers.
- Show offers accepted during a particular date range.
- Show offers expiring during a particular date range.
- How many prequalification offers are pending?
- Explain the next permitted action for pending offers.

Apply existing approved EOP and prequalification business rules.

Do not invent offer generation dates, acceptance dates, expiry dates or business decisions.

## 9. Financing Program enhancements

Enhance the existing FinancingProgramsTool to support applicable business inquiries such as:

- Show all available financing programs for M1001.
- Show financing programs for a $2,000 purchase.
- Show promotional financing programs.
- Compare financing programs for $2,000 and $5,000.
- Filter financing programs by supported program attributes.
- Compare available programs across authorized merchants.

Preserve existing MCP input compatibility.

If purchase amount is required by the backend, do not assume an arbitrary amount.

Clearly distinguish merchant financing program availability from individual customer credit eligibility.

## 10. Reporting enhancements

Enhance ApplicationReportTool to support applicable business inquiries such as:

- Give me today's application report.
- Give me this month's application report.
- Compare two reporting periods.
- How many applications are approved?
- Calculate the approved application percentage.
- Group applications by status.
- Group applications by merchant.
- Group applications by store.
- Show prequalification acceptance statistics.
- Give me a management-level business summary.

Use deterministic Java calculations or authoritative backend reporting values.

Do not calculate enterprise-wide totals using only a single page of search results.

Clearly distinguish total matching records, returned records, aggregate results and incomplete results.

If a requested reporting dimension is not supported by the backend, return a controlled unsupported-capability response.

## 11. Preserve and extend the existing four-configuration architecture

Maintain the following configuration responsibilities:

A. Business Query Policy

Defines what business information can be searched, filtered, sorted, aggregated and returned.

B. Business Workflow

Defines which APIs must execute, their dependency order, sequential execution, parallel execution and previous-response input mappings.

C. Business API Catalog

Defines API identifiers, target systems, HTTP methods, endpoint paths, dummy response locations and real API approval settings.

D. Dynamic Request Mapper

Defines how MCP inputs, query filters, static user context and previous API responses are transformed into enterprise API request bodies.

Add new workflow definitions:

- application-search.yml
- merchant-search.yml
- prequalification-search.yml

Update:

- business-api-catalog.json
- request-mappings.json
- ApiOperation.java
- BusinessOrchestrator.java
- WorkflowRegistry
- WorkflowValidator
- WorkflowInputResolver
- RequestMapper
- DummyProvider
- RealApiProvider

Reuse the current implementation wherever possible.

Do not hardcode new API execution dependencies inside BusinessOrchestrator when they belong in workflow configuration.

Support optional request parameters, default values and typed request mappings without breaking existing workflows.

Do not silently send unsupported filters or ignore them.

## 12. Dummy and Real API execution

Preserve the existing Y/N configuration.

Y = Dummy JSON responses.

N = Approved real enterprise APIs.

For dummy mode:

- Create realistic synthetic application search, merchant search and prequalification search fixtures.
- Include multiple synthetic records and merchants.
- Include different statuses, stores and dates.
- Ensure search results are consistent with existing individual application fixtures.
- Implement actual filtering, sorting and pagination.
- Do not return the same records for every search request.
- Ensure report totals are either derived from the same dataset or explicitly documented as separate synthetic report scenarios.

For real mode:

- Prefer backend-side filtering, sorting and pagination.
- Use verified API contracts.
- Preserve existing approval controls.
- Keep new API operations disabled for real execution until their actual enterprise contracts are configured and approved.
- Never silently fall back from real data to dummy data.
- Do not invent enterprise API endpoints or credentials and present them as verified.

## 13. Centralized PII and sensitive data protection

Implement a centralized PII protection layer if it does not already exist.

Create:

- PiiProtectionProperties.java
- PiiProtectionService.java
- PiiProtectionException.java

Reuse or improve existing PII protection components if already implemented.

Integrate protection with ToolExecutionSupport so every MCP tool response passes through the protection boundary.

Implement:

- Explicit per-tool response field allowlisting
- Nested JSON object validation
- List and collection protection
- Restricted field removal
- Case-insensitive field-name normalization
- Basic sensitive text detection
- Safe error responses
- Security audit logging
- Fail-closed response validation

Protect restricted customer information and credentials, including:

- Customer name
- Social Security Number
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
- Authorization headers
- Access tokens
- Passwords
- Client secrets

Treat explicit response allowlisting as the primary security control.

Do not rely solely on regular expressions or Copilot instructions for PII protection.

Do not expose raw backend responses.

Do not log sensitive values, credentials or complete backend request and response bodies.

Keep all test data synthetic.

## 14. Authorization and security

Preserve the existing static test persona approach for this POC.

Do not represent the static persona as verified employee authentication.

Enforce:

- Merchant-level access restrictions
- Application-level scope validation where supported
- Read-only operations
- Approved query fields
- Approved response fields
- Maximum page size
- Maximum bulk execution size
- Maximum API calls per request
- Controlled execution timeouts
- Safe exception handling
- No arbitrary API execution
- No business data modification

A user claiming to be an administrator in a natural-language prompt must not receive additional permissions.

Copilot must not be able to change data source flags, security policies or API approval settings through MCP tool arguments.

Preserve STDIO protocol integrity by keeping application logs on STDERR.

## 15. Standard business response structure

Maintain a consistent response envelope containing applicable fields such as:

- success
- toolName
- correlationId
- timestamp
- environment
- dataSource
- resultCompleteness
- data
- errorCode

For paginated results, additionally include:

- page
- pageSize
- totalRecords
- returnedRecords
- totalPages, when known
- hasNext
- hasPrevious, when applicable
- appliedFilters
- sorting

Do not invent totalRecords if the actual backend does not provide an authoritative count.

For mandatory system failures, return an incomplete or failed response without fabricating a final business status.

## 16. Automatic MCP tool chaining

Enhance MCP descriptions and schemas so GitHub Copilot can identify relevant business tools and use previous tool responses as subsequent tool inputs.

Example:

User asks:

"Give me all pending applications for merchant M1001, explain why they are pending and tell me the next permitted action."

Expected possible flow:

search_applications
→ Retrieve matching application IDs
→ explain_application_status
→ get_prequalification_status, if required
→ get_next_permitted_action
→ Consolidated business response.

Another example:

"Find the merchant associated with APP100001 and show available financing programs."

Expected possible flow:

get_application_summary
→ Extract merchantId
→ get_merchant_configuration
→ get_available_financing_programs.

Use bounded repeated lookups or approved bulk operations where applicable.

Do not implement unnecessary MCP protocol communication between tools inside the same Java process.

Keep deterministic internal business workflows in Java and YAML.

Do not assume Copilot will always select a fixed sequence of MCP tools.

## 17. Testing requirements

Create or enhance automated tests covering:

- Existing nine MCP tools regression testing
- Three new search MCP tools
- Query policy validation
- Unsupported filters
- Multiple status filtering
- Merchant filtering
- Store filtering
- Date-range filtering
- Sorting
- Pagination
- Empty result handling
- Invalid inputs
- Excessive page size
- Maximum bulk request size
- Unauthorized merchant access
- Workflow dependencies
- Circular dependency rejection
- Dynamic request mapping
- Dummy/Real routing
- Real API approval restrictions
- PII field filtering
- Nested PII protection
- Sensitive information inside text
- Safe serialized MCP responses
- Controlled backend failures
- Reporting calculation accuracy
- STDIO protocol integrity

Use synthetic fixtures only.

Run the complete Gradle build and test suite after each major implementation phase.

Fix compilation errors, regression failures and configuration errors before marking a phase complete.

Do not claim tests have passed unless they were actually executed successfully.

## 18. Documentation

Update the existing documentation and create new documents where appropriate:

- README.md
- docs/ARCHITECTURE.md
- docs/WORKFLOW_GUIDE.md
- docs/QUERY_FRAMEWORK_GUIDE.md
- docs/QUERY_POLICY_GUIDE.md
- docs/PII_SECURITY_GUIDE.md
- docs/REAL_API_SETUP.md
- docs/MCP_TOOL_CATALOG.md
- docs/SAMPLE_PROMPTS.md
- docs/TESTING_GUIDE.md
- docs/DEMO.md
- docs/VERIFICATION.md
- CHANGELOG.md

Documentation must include:

- Complete updated architecture
- Updated package structure
- Responsibilities of every new Java component
- Which files were added, modified or removed
- How each architecture layer communicates
- Query policy examples
- Business workflow examples
- API Catalog examples
- Dynamic Request Mapper examples
- Sample MCP input and output
- Dummy and real API execution examples
- PII protection flow
- Local setup instructions
- GitHub Copilot configuration
- Sample business questions for all 12 MCP tools
- Known limitations
- Actual test execution results
- Pending real enterprise API integrations

Use Mermaid diagrams where appropriate.

## 19. Implementation phases

Implement the enhancement in the following order:

Phase 00 — Existing codebase analysis and baseline regression tests.

Phase 01 — Common Query Framework foundation.

Phase 02 — Configuration-driven Query Policy.

Phase 03 — Application Search MCP Tool.

Phase 04 — Existing Application Management tool enhancements.

Phase 05 — Merchant Search and Configuration enhancements.

Phase 06 — Prequalification Search enhancements.

Phase 07 — Financing Program enhancements.

Phase 08 — Dynamic Business Reporting enhancements.

Phase 09 — Centralized PII protection and query security.

Phase 10 — End-to-end integration and regression testing.

Phase 11 — Architecture documentation and management demonstration.

Design security boundaries and approved response schemas from the beginning of implementation; do not defer all security considerations until Phase 09.

## 20. Development instructions

Before modifying code:

1. Inspect the existing project.
2. Identify reusable components.
3. Identify missing capabilities.
4. Produce an implementation plan.
5. List impacted Java classes and configuration files.
6. Identify backward compatibility risks.
7. Identify security and API contract gaps.

Then implement the changes directly in the existing workspace, phase by phase.

Do not stop after providing architecture recommendations or sample code.

Create the actual Java classes, configuration files, tests and documentation.

Preserve my existing local MCP configuration, enterprise Nexus configuration, working technology versions and project-specific settings.

Do not overwrite unrelated local changes.

Do not introduce unnecessary dependencies.

Do not hardcode credentials.

Do not automatically commit or push changes to the remote repository.

Keep all existing business capabilities operational.

After implementation, provide:

- Implementation summary
- Added files
- Modified files
- Removed files
- Updated architecture
- Total MCP tool count
- Actual build and test results
- Supported business question examples
- Known limitations
- Pending enterprise API configuration
- Steps to rebuild and reconnect the MCP server

Start with Phase 00 and continue with the implementation phases. If an enterprise API contract is unavailable, implement and validate the synthetic dummy-mode capability, leave the real operation disabled and document the missing contract.

The final objective is a working, reusable, secure and configuration-driven RFAIC Business MCP POC 1.1 that supports flexible business inquiries across all 12 MCP tools without breaking our existing POC.
