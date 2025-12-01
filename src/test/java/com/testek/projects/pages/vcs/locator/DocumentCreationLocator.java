package com.testek.projects.pages.vcs.locator;

import com.testek.projects.pages.locator.BaseLocator;
import lombok.Getter;

@Getter
public class DocumentCreationLocator extends BaseLocator {
    @Getter
    public static DocumentCreationLocator instance = new DocumentCreationLocator();

    private DocumentCreationLocator() {}
    String edtTitle = "//textarea[@formcontrolname='title']";
    String imgCreateMenu ="//img[@src='assets/icon/icon-document-menu.svg']";
    String imgCreateText="//img[@src='assets/icon/icon-document-text.svg']";
    String imgCreateDatabase="//img[@src='assets/icon/icon-document-database.svg']";

    String confirmPublish="//mat-dialog-container[@role='dialog']//span[normalize-space()='%s']";


    String edtSearchTemplate="//input[@placeholder='%s']";
}
