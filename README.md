# Playwright Java Beginner Framework

A deliberately small UI automation project using **Java, Playwright, TestNG and Maven**. It is designed to be easy to explain in a beginner-level interview demo.

## Features
- Browser setup and teardown in `BaseTest`
- Chromium by default; Firefox and WebKit selectable
- Page Object Model with `LoginPage` and `InventoryPage`
- Positive and negative login tests
- Product listing and add-to-cart tests
- TestNG assertions
- Screenshot capture when a test fails

## Application under test
https://www.saucedemo.com/

Demo credentials:
- Standard user: `standard_user`
- Locked-out user: `locked_out_user`
- Password: `secret_sauce`

Use only these public demo credentials, never real account details.

## Prerequisites
- JDK 17+
- Maven 3.8+
- Internet access for first-time dependency/browser downloads

## Install browser binaries
From the project root:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

If Maven cannot resolve the `exec` goal, run the Playwright CLI from your IDE after Maven has downloaded the dependencies, or add the Maven Exec Plugin to your local setup.

## Run
Visible Chromium:

```bash
mvn test
```

Headless Chromium:

```bash
mvn test -Dheadless=true
```

Firefox or WebKit (install those browser binaries first):

```bash
mvn test -Dbrowser=firefox
mvn test -Dbrowser=webkit
```

## Folder structure

```text
src/test/java/
├── base/
│   └── BaseTest.java
├── pages/
│   ├── LoginPage.java
│   └── InventoryPage.java
└── tests/
    ├── LoginTest.java
    └── InventoryTest.java
```

## Explain it in an interview

**BaseTest:** creates Playwright, launches the selected browser, creates a fresh browser context and page for each test, then closes resources. If a test fails, it saves a screenshot under `test-output/screenshots`.

**Page Object Model:** page classes contain locators and page actions. Test classes focus on test scenarios and assertions.

**LoginTest:** checks a successful login and the error shown to a locked-out user.

**InventoryTest:** checks that products are listed and that adding one product updates the cart badge.

**Why Playwright:** it has auto-waiting for many locator actions, isolated browser contexts, and support for Chromium, Firefox and WebKit. Assertions still verify that the application reached the expected state.

## Five-minute demonstration
1. Open `BaseTest.java` and explain setup/teardown.
2. Open `LoginPage.java` and explain locator encapsulation.
3. Open `LoginTest.java` and explain positive and negative tests.
4. Run `mvn test` and show the browser execution.
5. Open `InventoryTest.java` and explain the cart badge assertion.
6. Temporarily change an expected value to force a failure, rerun the test and show the screenshot. Restore the assertion afterward.

This is a starter learning framework, not a production framework. Add externalized test data, environment configuration, reporting and CI integration when you are comfortable with the basics.
