package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.*;

import static com.codeborne.selenide.Condition.and;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static testdata.TestData.*;

public class HomeTest {  // тестовый класс
    private final LoginPage loginPage = new LoginPage();  // page object'ы теста
    private final HomePage homePage = new HomePage();  // page object'ы теста

    @BeforeEach
    void setUp() {
        closeWebDriver();
    }

    // Главная после логина — каркас и приветствие
    @Test
    void homeAfterLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(USERNAME);
        loginPage.setPassword(PASSWORD);
        loginPage.submit();
        homePage.layout().shouldHave(and("layout with welcome", visible, text("Welcome, " + USERNAME + "!")));
    }

    // Главная без сессии — каркас без приветствия
    @Test
    void homeWithoutSessionTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        homePage.openPage();
        homePage.layout().shouldHave(and("layout without welcome", visible, not(text("Welcome"))));
    }
}
