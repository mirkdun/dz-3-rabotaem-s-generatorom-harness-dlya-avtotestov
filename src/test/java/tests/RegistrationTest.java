package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.*;

import java.util.UUID;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static testdata.TestData.*;

public class RegistrationTest {  // тестовый класс
    private final RegisterPage registerPage = new RegisterPage();  // page object'ы теста
    private final HomePage homePage = new HomePage();  // page object'ы теста

    @BeforeEach
    void setUp() {
        closeWebDriver();
    }

    // Регистрация нового пользователя
    @Test
    void successfulRegistrationTest() {
        String username = "user_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName(username);
        registerPage.setPassword(PASSWORD);
        registerPage.setConfirmPassword(PASSWORD);
        registerPage.submit();
        homePage.welcomeMessage().shouldHave(text("Welcome, " + username + "!"));
    }

    // Регистрация существующего логина
    @Test
    void existingUsernameRegistrationTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName(USERNAME);
        registerPage.setPassword(PASSWORD);
        registerPage.setConfirmPassword(PASSWORD);
        registerPage.submit();
        registerPage.errorMessage().shouldHave(text(USERNAME_TAKEN_MESSAGE));
    }

    // Пароли не совпадают
    @Test
    void passwordsMismatchRegistrationTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName(USERNAME);
        registerPage.setPassword(PASSWORD);
        registerPage.setConfirmPassword(OTHER_PASSWORD);
        registerPage.submit();
        registerPage.errorMessage().shouldHave(text(PASSWORDS_MISMATCH_MESSAGE));
    }

    // Регистрация без пароля
    @Test
    void emptyPasswordRegistrationTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName(USERNAME);
        registerPage.setPassword("");
        registerPage.setConfirmPassword("");
        registerPage.submit();
        registerPage.errorMessage().shouldHave(text(NO_PASSWORD_MESSAGE));
    }

    // Регистрация без логина
    @Test
    void emptyUsernameRegistrationTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName("");
        registerPage.setPassword(PASSWORD);
        registerPage.setConfirmPassword(PASSWORD);
        registerPage.submit();
        registerPage.errorMessage().shouldHave(text(NO_USERNAME_MESSAGE));
    }

    // Логин короче минимума при регистрации
    @Test
    void shortUsernameRegistrationTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName(SHORT_USERNAME);
        registerPage.setPassword(PASSWORD);
        registerPage.setConfirmPassword(PASSWORD);
        registerPage.submit();
        registerPage.errorMessage().shouldHave(text(SHORT_USERNAME_MESSAGE));
    }

    // Пароль короче минимума при регистрации
    @Test
    void shortPasswordRegistrationTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName(USERNAME);
        registerPage.setPassword(SHORT_PASSWORD);
        registerPage.setConfirmPassword(SHORT_PASSWORD);
        registerPage.submit();
        registerPage.errorMessage().shouldHave(text(SHORT_PASSWORD_MESSAGE));
    }

    // Форма регистрации пустая
    @Test
    void emptyFormRegistrationTest() {
        Configuration.baseUrl = "https://autotests.ai/stack/backend-java-spring/frontend-typescript-react";  // адрес тестируемого приложения
        registerPage.openPage();
        registerPage.setUserName("");
        registerPage.setPassword("");
        registerPage.setConfirmPassword("");
        registerPage.submit();
        registerPage.errorMessage().shouldHave(text(NO_CREDENTIALS_MESSAGE));
    }
}
