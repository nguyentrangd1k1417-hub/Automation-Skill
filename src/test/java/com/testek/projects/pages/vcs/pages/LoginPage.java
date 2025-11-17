package com.testek.projects.pages.vcs.pages;


import com.testek.consts.FrameConst;
import com.testek.driver.DriverManager;
import com.testek.projects.common.BasePage;
import com.testek.projects.pages.vcs.objects.LoginObjects;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static com.testek.consts.FrameConst.AppConfig.PASSWORD;
import static com.testek.consts.FrameConst.AppConfig.USER_NAME;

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
     * Login with default user
     */
    public DashboardPage login() {
        loginObjects.selectLanguage(FrameConst.AppConfig.APP_LANGUAGE.toLowerCase());
        return loginObjects.inputUserName(USER_NAME)
                .inputPassword(PASSWORD)
                .clickLoginButton();
    }


    // *************** VERIFY *****************/

    /* Verify Hotline Label */
    public void verifyHotlineLabel() {
        WebElement hotlineEle = loginObjects.findHotlineLabelEle();
        assertEqualCondition(hotlineEle, getLanguageValue("CX.Hotline.Phone"), getTextElement(hotlineEle),
                FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Hotline Label");
    }

}