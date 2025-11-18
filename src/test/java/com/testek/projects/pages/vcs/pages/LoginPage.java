package com.testek.projects.pages.vcs.pages;


import com.testek.consts.FrameConst;
import com.testek.driver.DriverManager;
import com.testek.projects.common.BasePage;
import com.testek.projects.dataprovider.model.LoginModel;
import com.testek.projects.pages.vcs.objects.LoginObjects;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

/**
 * Implement the functions of the login page
 */
public class LoginPage extends BasePage {
    private final LoginObjects loginObjects;

    public LoginPage() {
        webDriver = DriverManager.getDriver();
        PageFactory.initElements(webDriver, this);

        loginObjects = LoginObjects.getInstance();
    }

    /* Go to the login page */
    public LoginPage goToLoginPage() {
        String url = "https://know-app.digitranz.io/admin/knowledge/document/view?id=2253&type=TEXT";
        goToURL(url);
        return this;
    }

    /**
     * Login with provided user info
     */
    public void login(LoginModel model) {
        String expRes = model.getExpectedRes().getValue();
        login(model.getUserName().getValue(), model.getPassword().getValue());

        switch (expRes) {
            case "SUCCESS":
                new DashboardPage().verifyAccessDashboardPage();
                break;
            case "ERROR-USERNAME-WITHOUT":
                verifyErrUserName();
                break;
            case "ERROR-PASSWORD-WITHOUT":
                verifyErrPassword();
                break;
        }
    }

    /**
     * Login with default user
     */
    public DashboardPage login() {
        return login(
                FrameConst.AppConfig.USER_NAME,
                FrameConst.AppConfig.PASSWORD
        );
    }

    public DashboardPage login(String username, String password) {
        loginObjects.selectLanguage(FrameConst.AppConfig.APP_LANGUAGE.toLowerCase());
        return loginObjects.inputUserName(username)
                .inputPassword(password)
                .clickLoginButton();
    }

    // *************** VERIFY *****************/

    /* Verify Hotline Label */
    public void verifyHotlineLabel() {
        WebElement hotlineEle = loginObjects.findHotlineLabelEle();
        assertEqualCondition(hotlineEle, getLanguageValue("CX.Hotline.Phone"), getTextElement(hotlineEle),
                FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Hotline Label");
    }

    /* Verify Hotline Label */
    public void verifyErrUserName() {
        WebElement errUserName = loginObjects.findErrUserEle();
        assertEqualCondition(errUserName, "Chưa nhập số điện thoại/email.", getTextElement(errUserName),
                FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify error username");
    }

    public void verifyErrPassword() {
        WebElement errPassword = loginObjects.findErrPasswordEle();
        assertEqualCondition(errPassword, "Chưa nhập mật khẩu.", getTextElement(errPassword),
                FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify error password");
    }

}