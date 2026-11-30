package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.*;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static testdata.TestData.*;

public class LoginTest {  // тестовый класс
    private final LoginPage loginPage = new LoginPage();  // page object'ы теста
    private final HomePage homePage = new HomePage();  // page object'ы теста

    @BeforeEach
    void setUp() {
        closeWebDriver();
    }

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

    // Неверный пароль
    @Test
    void wrongPasswordLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(USERNAME);
        loginPage.setPassword(WRONG_PASSWORD);
        loginPage.submit();
        loginPage.errorMessage().shouldHave(text(WRONG_CREDENTIALS_MESSAGE));
    }

    // Пароль не заполнен
    @Test
    void emptyPasswordLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(USERNAME);
        loginPage.setPassword("");
        loginPage.submit();
        loginPage.errorMessage().shouldHave(text(NO_PASSWORD_MESSAGE));
    }

    // Логин не существует
    @Test
    void wrongUsernameLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(NO_SUCH_USERNAME);
        loginPage.setPassword(PASSWORD);
        loginPage.submit();
        loginPage.errorMessage().shouldHave(text(WRONG_CREDENTIALS_MESSAGE));
    }

    // Логин не заполнен
    @Test
    void emptyUsernameLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName("");
        loginPage.setPassword(PASSWORD);
        loginPage.submit();
        loginPage.errorMessage().shouldHave(text(NO_USERNAME_MESSAGE));
    }

    // Логин и пароль не заполнены
    @Test
    void emptyCredentialsLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName("");
        loginPage.setPassword("");
        loginPage.submit();
        loginPage.errorMessage().shouldHave(text(NO_CREDENTIALS_MESSAGE));
    }

    // Логин короче минимума
    @Test
    void shortUsernameLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(SHORT_USERNAME);
        loginPage.setPassword(PASSWORD);
        loginPage.submit();
        loginPage.errorMessage().shouldHave(text(SHORT_USERNAME_MESSAGE));
    }

    // Пароль короче минимума
    @Test
    void shortPasswordLoginTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        loginPage.openPage();
        loginPage.setUserName(USERNAME);
        loginPage.setPassword(SHORT_PASSWORD);
        loginPage.submit();
        loginPage.errorMessage().shouldHave(text(SHORT_PASSWORD_MESSAGE));
    }
}
