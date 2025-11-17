package com.testek.projects.pages.vcs.locator;

import com.testek.projects.pages.locator.BaseLocator;
import lombok.Getter;

@Getter
public class DashboardLocator extends BaseLocator {
    @Getter
    public static DashboardLocator instance = new DashboardLocator();

    private DashboardLocator() {
    }

    String imgLogo = "//img[@alt='Admin Logo']";


    /* Menu */
    String edtSearchMenu = "//input[@placeholder='%s']";


    /* Detail Document */
    String lblDocumentTitle = "//div[@class='document-title-box']";
    String lblDocumentStatus = "//app-base-badge[@class='ng-star-inserted']";
    String lblDocumentAuthor = "//div[contains(@class,'document-sub-info-author-user')]";



}
