package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.open;

public class RegisterPage extends BasePage {  // Page Object — элементы и действия страницы
    private final SelenideElement registerForm = el("register-form");  // элемент по data-testid
    private final SelenideElement loginInput = el("register-login-input");  // элемент по data-testid
    private final SelenideElement passwordInput = el("register-password-input");  // элемент по data-testid
    private final SelenideElement confirmPasswordInput = el("confirm-password-input");  // элемент по data-testid
    private final SelenideElement submitButton = el("register-submit-button");  // элемент по data-testid
    private final SelenideElement errorMessage = el("register-error-message");  // элемент по data-testid

    @Step("Открыть страницу /register")
    public void openPage() {
        open("/register");
    }

    @Step("Ввести логин: {userName}")
    public void setUserName(String userName) {
        loginInput.setValue(userName);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        passwordInput.setValue(password);
    }

    @Step("Подтвердить пароль")
    public void setConfirmPassword(String password) {
        confirmPasswordInput.setValue(password);
    }

    @Step("Отправить форму регистрации")
    public void submit() {
        submitButton.click();
    }

    public SelenideElement errorMessage() {
        return errorMessage;
    }
}
