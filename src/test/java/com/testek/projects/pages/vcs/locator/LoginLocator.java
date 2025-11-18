package com.testek.projects.pages.vcs.locator;

import lombok.Getter;

@Getter
public class LoginLocator {
    @Getter
    public static LoginLocator instance = new LoginLocator();

    private LoginLocator() {}

    String txtUserName = "ID|username";
    String txtPassword = "ID|password";
    String drpLanguage = "ID|selectHeader";
    String lblLanguage = "//div[@data-value='%s']";
    String btnLogin = "//button[@type='submit']";

    String errInvalidUserName="ID|username-error";
    String errInvalidPassword="ID|password-error";

    String lblHotline="//span[@class='hotline-number' and contains(normalize-space(),'18009397')]";
}
