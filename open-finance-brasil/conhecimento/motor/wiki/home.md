## Welcome to the Open Finance Brazil Functional Conformance Suite

The **Open Finance Brazil Functional Conformance Suite GitLab Wiki** is the central documentation hub for using and maintaining the Conformance Suite within the OFB ecosystem. It brings both operational guidance (how to run tests, submit requests, and raise issues) and technical reference (how the suite works internally and how to develop or adjust tests and test plans).

Before anything else, an **important Security Advisory**: _because the suite can behave as an open proxy/open relay, anyone running it locally or in the cloud should enforce least privilege and restrict access only to the network segments and resources that need to be tested._

It also contains practical guidance on processes and support, including the [**Service Desk Submission Guide**](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Certification-Guide) (how to submit requests and follow the certification/support flow) and the [**GitLab Issues Guide**](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/GitLab-Issues-Guide) (best practices for reporting problems, attaching evidence, and tracking progress).

The wiki covers two tools. The **Conformance Suite (Motor)** section holds the certification process and the test plans, organized by phase and journey. The **Production Validation Tool (FVP)** section holds the production tests, Automatic and Manual, in English and Portuguese. Use the menu below to jump directly to the page you need:

**Conformance Suite (Motor)**

- Certification process
  * [Service Desk Submission Guide](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Certification-Guide)
  * [Certification automated process](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Certification-Automated-Process)
- Test Plans
  * [Alphanumeric CNPJ](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Alphanumeric-CNPJ)
  * [CIBA](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/CIBA)
  * [Credit Portability](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Credit-Portability)
  * [DCR](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/DCR)
  * [FAPI-BR](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FAPI-BR)
  * [Optimised Journey v1.0](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Optimized-Journey)
  * [Phase 1 and 4A - Open Data](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Phase-1-4A-Open-Data)
  * [Phase 2 and 4B - Customer Data](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Phase-2-and-4B-Customer-Data)
  * [Phase 3 - Services](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Phase-3-Services)
- [Release Notes](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Release-Notes)
- [Breaking Changes](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Breaking-Changes)

**Production Validation Tool (FVP)**

- [FVP (EN)](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/EN)
  * [How the tool works](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/EN/How-it-works)
  * [Automatic](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/EN/Automatic)
  * [Manual](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/EN/Manual)
  * [Test Manager and Service Desk](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/EN/Test-Manager)
  * [FAQ](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/EN/FAQ)
  * [Release Notes](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/EN/Release-Notes)
- [FVP (PT)](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/PT)
  * [Como a ferramenta funciona](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/PT/How-it-works)
  * [Automática](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/PT/Automatica)
  * [Manual](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/PT/Manual)
  * [Test Manager e Service Desk](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/PT/Test-Manager)
  * [FAQ](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/PT/FAQ)
  * [Notas de versão](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/FVP/PT/Release-Notes)

The wiki also includes dedicated pages for **Mock Bank**. Use the menu below to jump directly to the relevant page:

**Mock Bank**

- [Discovery of the Mock Bank](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Discovery-of-the-Mock-Bank) / [(PT version)](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Discovery-of-the-Mock-Bank-%28PT%29)
- [Registering against the Mock Bank (DCR)](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Registering-against-the-Mock-Bank-%28DCR%29) / [(PT version)](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Registering-against-the-Mock-Bank-%28DCR%29-%28PT%29)
- [New Security Profile - FAPI Unique](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Enable-FAPI-Unique)
- [Customer Data](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Customer-Data)
- [Payment Initiation](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Payments-APIs)
- [Credit Portability](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Credit-Portability-MB)
  * [Portability status transitions](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Mockbank-Portability---Status-Transitions)
- [CIBA ](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/CIBA-Flow-with-the-Mock-Bank) / [(PT version)](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/CIBA-Flow-with-the-Mock-Bank-%28PT%29)
- [Special handling test cases](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Special-handling-test-cases)

Finally, for those developing or maintaining the suite, the wiki includes documentation on **execution and engineering**, such as the Test Naming Convention, how to run conformance tests locally and against production, how to write new tests and test plans for protected resources, and an overview of the internal architecture/design and main components.

**Running and updating the CS tests**

- [Test Naming Convention](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Test-naming-convention)
- [Instructions for running Conformance Tests](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Instructions-for-running-Conformance-tests)
- [Writing New Tests](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Writing-New-Tests)
- [Writing Test Plans for Protected Resources](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Writing-Test-Plans-for-Protected-Resources)
- [Running specific tests locally against your own API responses](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Running-specific-tests-locally-against-your-own-API-responses)
- [How to write a test module summary](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/How-to-write-a-test-module-summary)

**Conformance Suite Design**

- [Running the conformance suite locally](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Running-the-conformance-suite-locally)
- [Executing tests against Production AS](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Executing-tests-against-an-AS)
- [UpStream - Design](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design)
  - [BrowserControl](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/BrowserControl)
  - [Condition](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/Condition)
  - [Configuration](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/Configuration)
  - [Environment](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/Environment)
  - [EventLog](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/EventLog)
  - [Structure](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/Structure)
  - [TestDispatcher](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/TestDispatcher)
  - [TestModule](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/TestModule)
  - [TestRunner](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/UpStream-Design/TestRunner)

If you would like to discuss any content or suggest improvements, please feel free to open a [**GitLab Issue**](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues?sort=created_date&state=opened&first_page_size=20) and our team will follow up.

Team Raidiam

<!-- assuretools:published 3e478367e678e -->
