package com.testek.projects.pages.vcs.objects;

import com.testek.projects.pages.objects.BaseObjects;
import com.testek.projects.pages.vcs.locator.LoginLocator;
import com.testek.projects.pages.vcs.pages.DashboardPage;
import lombok.Getter;
import org.openqa.selenium.WebElement;

@Getter
public class LoginObjects extends BaseObjects {

    @Getter
    public static LoginObjects instance = new LoginObjects();

    private final LoginLocator loginLocator;

    private LoginObjects() {
        loginLocator = LoginLocator.getInstance();
    }

    WebElement findUserNameEle() {
        return findWebElement(loginLocator.getTxtUserName());
    }

    WebElement findPasswordEle() {
        return findWebElement(loginLocator.getTxtPassword());
    }

    WebElement findLanguageDropEle() {
        return findWebElement(loginLocator.getDrpLanguage());
    }

    WebElement findLanguageLabelEle(String language) {
        return findWebElement(getXPathDynamicStr(loginLocator.getLblLanguage(), language));
    }

    public WebElement findHotlineLabelEle() {
        return findWebElement(loginLocator.getLblHotline());
    }

    WebElement findLoginButtonEle() {
        return findWebElement(loginLocator.getBtnLogin());
    }

    public WebElement findErrUserEle() {
        return findWebElement(loginLocator.getErrInvalidUserName());
    }

    public WebElement findErrPasswordEle() {
        return findWebElement(loginLocator.getErrInvalidPassword());
    }

    /**
     * Input the username to the login page
     */
    public LoginObjects inputUserName(String userName) {
        this.inputText(findUserNameEle(), getLanguageValue("CX.UserName"), userName);
        return this;
    }

    /**
     * Input the password to the login page
     */
    public LoginObjects inputPassword(String password) {
        this.inputText(findPasswordEle(), getLanguageValue("CX.Password"), password);
        return this;
    }

    /**
     * Click the login button on the login page
     */
    public DashboardPage clickLoginButton() {
        clickTo(findLoginButtonEle(), getLanguageValue("CX.LoginButton"));
        return new DashboardPage();
    }

    /**
     * Select Language
     */
    public LoginObjects selectLanguage(String language) {
        clickTo(findLanguageDropEle(), getLanguageValue("CX.LanguageSelect"));
        String languageKey = language.equalsIgnoreCase("vi") ? "CX.Vietnamese" : "CX.English";
        clickTo(findLanguageLabelEle(language), getLanguageValue(languageKey));
        return this;
    }


}
