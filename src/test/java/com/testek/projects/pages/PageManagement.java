package com.testek.projects.pages;

import com.testek.driver.DriverManager;
import com.testek.projects.pages.pages.HomePage;
import com.testek.projects.pages.pages.LoginPage;
import com.testek.projects.pages.vcs.pages.DashboardPage;

import static com.testek.consts.FrameConst.AppConfig.APP_DOMAIN;


/**
 * Page management
 */
public class PageManagement {

    /* Access to the web page */
    public static LoginPage accessWebPage() {
        DriverManager.getDriver().get(APP_DOMAIN);
        return new LoginPage();
    }


    /* Go to the home page */
    public static HomePage gotoHomePage() {
        return new HomePage();
    }


    // region Viettel Customer Service
    public static com.testek.projects.pages.vcs.pages.LoginPage gotoLoginPage() {
        String url = "https://know-app.digitranz.io/admin/knowledge/document/view?id=2253&type=TEXT";
        //DriverManager.getDriver().get(APP_DOMAIN);
        DriverManager.getDriver().get(url);
        return new com.testek.projects.pages.vcs.pages.LoginPage();
    }

    public static com.testek.projects.pages.vcs.pages.DashboardPage gotoDashboardPage() {
        return new DashboardPage();
    }
}
