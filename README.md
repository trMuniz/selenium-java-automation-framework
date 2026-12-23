# Selenium Java Automation Framework

A UI + API test automation framework built with **Java 17, Selenium WebDriver 4,
JUnit 5, Maven and REST-assured**, following the Page Object Model pattern and
running in CI on every push via GitHub Actions.

This is a personal portfolio project by **Thiago Muniz**, QA Automation Engineer,
demonstrating how I structure maintainable automated test suites: clean page
objects, explicit waits, headless execution, failure screenshots and a combined
UI/API strategy.

[![CI](https://github.com/trMuniz/selenium-java-automation-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/trMuniz/selenium-java-automation-framework/actions/workflows/ci.yml)

## What is tested

**UI tests** run against [SauceDemo](https://www.saucedemo.com), a public demo
e-commerce site, covering the flows a real regression suite would protect:

- Login: success, locked-out user, wrong password
- Cart: add/remove items, badge count, cart contents, price sorting
- Checkout: full purchase happy path and required-field validation

**API tests** run against [JSONPlaceholder](https://jsonplaceholder.typicode.com),
a free fake REST API, covering:

- `GET /posts` (list), `GET /posts/1` (single resource), query-param filtering
- `POST /posts` (creation, payload echo, 201)
- `GET /posts/9999` (404 handling)

14 tests total, all deterministic and independent (fresh browser per UI test).

## Tech stack

| Layer | Tool |
|---|---|
| Language | Java 17 |
| Build | Maven |
| UI automation | Selenium WebDriver 4 (Selenium Manager resolves ChromeDriver) |
| Test runner | JUnit 5 |
| API testing | REST-assured |
| CI | GitHub Actions (headless Chrome, report/screenshot artifacts) |

## Project structure

```
src/
  main/java/com/thiagomuniz/automation/
    config/    Config.java          # URLs, headless flag, timeouts (system-property driven)
    pages/     BasePage, LoginPage, InventoryPage, CartPage, CheckoutPage
    utils/     DriverFactory, ScreenshotUtil
  test/java/com/thiagomuniz/automation/
    ui/        BaseUiTest, LoginTest, CartTest, CheckoutTest
    api/       PostsApiTest
.github/workflows/ci.yml
```

## Design decisions

- **Page Object Model** — locators and user actions live in page classes;
  tests read like user stories and stay stable when the UI changes.
- **Explicit waits, minimal implicit wait** — `WebDriverWait` with
  `ExpectedConditions` in `BasePage`, avoiding flaky `Thread.sleep` calls.
- **No manual driver management** — Selenium Manager (built into Selenium 4)
  downloads the ChromeDriver matching the installed Chrome.
- **Screenshot on failure** — a JUnit 5 `TestWatcher` extension captures a PNG
  to `target/screenshots/` whenever a UI test fails; CI uploads it as an artifact.
- **Configuration via system properties** — base URLs and headless mode are
  overridable without touching code (`-Dheadless=true`, `-Dbase.url=...`).
- **UI + API in one suite** — fast API checks complement slower browser tests,
  mirroring the test-pyramid balance used in production teams.

## How to run

Prerequisites: JDK 17+, Maven 3.9+, Google Chrome.

```bash
# Run everything (opens a visible Chrome window)
mvn test

# Headless, as in CI
mvn test -Dheadless=true

# Only API tests (no browser needed)
mvn test -Dtest=PostsApiTest

# Only one UI test class
mvn test -Dtest=LoginTest -Dheadless=true
```

Reports land in `target/surefire-reports/`; failure screenshots in
`target/screenshots/`.

## CI

Every push and pull request to `main` runs the full suite headless on
GitHub Actions and uploads the Surefire reports (plus failure screenshots, if
any) as build artifacts.

## About the author

Thiago Muniz — QA Automation Engineer / Java Software Engineer based in
Orlando, FL, with 12 years delivering and testing enterprise systems in
banking, energy, telecom and government across Brazil and Portugal.

LinkedIn: [linkedin.com/in/trmuniz](https://www.linkedin.com/in/trmuniz)
