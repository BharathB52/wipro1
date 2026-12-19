# StayCheck – Hybrid UI + API + Mobile Test Automation Framework

An end-to-end capstone framework (Java 17 + Maven) that tests a **hotel booking platform** the way real QA teams do:
act in the browser, verify in the backend, and re-check on a phone.

**Application under test:** [Restful-Booker Platform](https://automationintesting.online) (Shady Meadows B&B) – public demo with both a web UI and a REST API.

## What makes it "hybrid"
| Layer | Tooling | Example |
|---|---|---|
| Web UI | Selenium WebDriver + **Page Object Model** | Admin login, room listing, booking form |
| API | RestAssured + JSON-schema validation | Auth token, create/list/delete booking, negative tests |
| Hybrid | UI + API in one scenario | Book a room in the browser → confirm it exists via admin API → auto-cleanup |
| Mobile | Appium (UiAutomator2 + Android Chrome) | Same site and same page objects on a phone |
| BDD engine | Cucumber 7 + TestNG | Feature files, tags, scenario outlines |
| Reporting | ExtentReports (Spark) + Cucumber HTML/JSON | Screenshots auto-attached on failure |

## Folder structure
```
staycheck-hybrid-automation
├── pom.xml                         # dependencies & surefire config
├── testng.xml                      # execution engine entry point
├── .github/workflows/ci.yml        # GitHub Actions pipeline
├── src/main/java/.../automation
│   ├── api/        ApiClient, AuthApi, BookingApi        (RestAssured layer)
│   ├── config/     ConfigReader                          (properties + -D overrides)
│   ├── driver/     DriverFactory                         (Chrome/Firefox/Edge + Appium, ThreadLocal)
│   ├── models/     Booking                               (POJO <-> JSON)
│   ├── pages/      BasePage, HomePage, AdminLoginPage    (Page Object Model)
│   └── utils/      TestDataFactory, ScreenshotUtil
└── src/test
    ├── java/.../automation
    │   ├── context/          TestContext (PicoContainer DI, scenario state)
    │   ├── hooks/            Hooks (driver lifecycle, screenshots, data cleanup)
    │   ├── runners/          TestRunner (Cucumber + TestNG)
    │   └── stepdefinitions/  UiSteps, ApiSteps, HybridSteps
    └── resources
        ├── config/config.properties
        ├── extent.properties
        ├── schemas/          JSON schemas
        └── features/         ui | api | hybrid | mobile
```

## Prerequisites
JDK 17+, Maven 3.9+, Chrome (Selenium Manager downloads the driver automatically).
For mobile: Node.js, Appium 2 (`npm i -g appium`, `appium driver install uiautomator2`), an Android emulator, and start Appium with
`appium --allow-insecure chromedriver_autodownload`.

## Running
```bash
mvn clean test                                        # UI + API + Hybrid (mobile excluded by default)
mvn test -Dcucumber.filter.tags="@api"                # API only
mvn test -Dcucumber.filter.tags="@smoke"              # smoke pack
mvn test -Dcucumber.filter.tags="@hybrid" -Dheadless=true
mvn test -Dbrowser=firefox
mvn test -Dcucumber.filter.tags="@mobile"             # Appium (emulator + Appium server running)
```

## Reports & failure handling
* `target/reports/ExtentReport.html` – main dashboard
* `target/reports/cucumber.html` / `cucumber.json`
* `target/screenshots/` – PNG of every failed UI/mobile scenario (also embedded in reports)
* `target/rerun.txt` – failed scenarios list for re-execution
* API failures print the full request/response automatically.

## Design decisions worth explaining in your viva
1. **ThreadLocal driver + per-scenario DI context** → safe for parallel execution.
2. **Lazy page objects in `TestContext`** → driver starts in a hook, pages never hold stale drivers.
3. **Unique generated test data + `@cleanup` hook** → repeatable runs on a shared public environment.
4. **One page-object layer for desktop and mobile** → Appium reuses `HomePage` with an `AndroidDriver`.
5. **Step classes by concern (UI / API / Hybrid)** → hybrid steps compose both layers without duplication.

## Submission checklist
- [ ] Repo is public, contains this structure, `README.md`, and a green CI run
- [ ] Screenshot of `ExtentReport.html` committed under `docs/`
- [ ] Repo link submitted to Wipro
