# Assertions

Canonical: checks stay inline in test bodies against the elements/state the code exposes.

```java
    @Test
    void successfulLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(USERNAME);
        loginPage.setPassword(PASSWORD);
        loginPage.submit();
        homePage.welcomeMessage().shouldHave(text("Welcome, " + USERNAME + "!"));
    }
```

## Do
- Assert in the test; reach page state through the exposed elements/methods, not new locators.
- Reuse the framework's retrying conditions; the expected texts come from the test data source.
- Mirror the canonical test verbatim: same chain form and check count — one scenario asserts only its expected outcome.
- Assert state on the dedicated element that owns it: `welcomeMessage().shouldHave(text(...))`, not `text(...)` scanned inside a parent container like `layout()`.
- Split distinct outcomes into separate assertions, one per element — no combined `and(...)` conditions merging visibility and text into a single check.
- Assert absence of element content as element invisibility: `element.shouldNotBe(visible)`, not `not(text(...))` on a container.

Multi-outcome shape — verbatim from HomeTest, when the scenario's expected outcome names several distinct elements (here: welcome and layout):

```java
        homePage.welcomeMessage().shouldHave(text("Welcome, " + USERNAME + "!"));
        homePage.layout().shouldBe(visible);
```

Negative shape — the container stays visible, the content element is not:

```java
        homePage.layout().shouldBe(visible);
        homePage.welcomeMessage().shouldNotBe(visible);
```

## Don't
- No weakened assertions, arbitrary sleeps or expected-text edits to obtain a green run.
- No redundant checks: a retrying assertion already waits for the element state; never prepend visibility checks to a text/state assertion.
- No assertion padding: assert exactly the scenario's expected outcome — no extra visibility checks, no re-verifying page or form state after the terminal assertion. Each additional assertion must correspond to a distinct element named in the scenario's expected outcome, never re-check the same state.
