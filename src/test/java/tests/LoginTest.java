package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;
import pages.*;

import static com.codeborne.selenide.Condition.text;
import static testdata.TestData.*;

public class LoginTest {  // тестовый класс
    private final LoginPage loginPage = new LoginPage();  // page object'ы теста
    private final HomePage homePage = new HomePage();  // page object'ы теста

    // Логин валидной парой
    @Test
    void successfulLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(USERNAME);
        loginPage.setPassword(PASSWORD);
        loginPage.submit();
        homePage.welcomeMessage().shouldHave(text("Welcome, " + USERNAME + "!"));
    }
}
