package com.testek.projects.pages.vcs.objects;

import com.testek.projects.pages.PageManagement;
import com.testek.projects.pages.locator.BaseLocator;
import com.testek.projects.pages.objects.BaseObjects;
import com.testek.projects.pages.vcs.locator.DocumentCreationLocator;
import com.testek.projects.pages.vcs.pages.DashboardPage;
import lombok.Getter;
import org.openqa.selenium.WebElement;

public class DocumentCreationObjects extends BaseObjects {

    @Getter
    public static DocumentCreationObjects instance = new DocumentCreationObjects();

    private final DocumentCreationLocator docCreationLocator;

    private DocumentCreationObjects() {
        docCreationLocator = DocumentCreationLocator.getInstance();
    }

    public WebElement findTitleEle() {
        return findWebElement(docCreationLocator.getEdtTitle());
    }

    public WebElement findCreateMenuEle() {
        return findWebElement(docCreationLocator.getImgCreateMenu());
    }

    public WebElement findCreateText() {
        return findWebElement(docCreationLocator.getImgCreateText());
    }

    public WebElement findCreateDatabase() {
        return findWebElement(docCreationLocator.getImgCreateDatabase());
    }

    WebElement findDocumentTemplateEle() {
        return findWebElement(getXPathDynamicStr(docCreationLocator.getEdtSearchTemplate(), getLanguageValue("CX.Document.Creation.Template.Placeholder")));
    }

    public WebElement findMenuDescDetail() {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_P_TEXT_FORM, getLanguageValue("CX.Document.CreateMenu.Content")));
    }

    public WebElement findTextDescDetail() {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_P_TEXT_FORM, getLanguageValue("CX.Document.CreateText.Content")));
    }

    public WebElement findDatabaseDetail() {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_P_TEXT_FORM, getLanguageValue("CX.Document.CreateDatabase.Content")));
    }

    public DocumentCreationObjects inputTitle(String title) {
        this.inputText(findTitleEle(), getLanguageValue("CX.DocumentTitle"), title);
        return this;
    }

    public DocumentCreationObjects clickCreateMenu() {
        clickTo(findCreateMenuEle(), getLanguageValue("CX.Document.CreateMenu"));
        return this;
    }

    public DocumentCreationObjects clickCreateText() {
        clickTo(findCreateText(), getLanguageValue("CX.Document.CreateText"));
        return this;
    }

    public DocumentCreationObjects clickCreateDatabase() {
        clickTo(findCreateDatabase(), getLanguageValue("CX.Document.CreateDatabase"));
        return this;
    }

    public DocumentCreationObjects inputDocumentTemplate(String templateName) {
        this.inputText(findDocumentTemplateEle(), "Search Template", templateName);
        return this;
    }

    public DocumentCreationObjects clickExpectedTemplate(String templateName) {
        clickTo(findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_SPAN_TEXT_FORM, templateName)), " Template " + templateName);
        return this;
    }

    public DocumentCreationObjects chooseDocumentTemplate(String templateName) {
        String labelTemplate = getLanguageValue("CX.Document.Creation.Template.Label");
        WebElement templateLabelEle = findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_P_TEXT_FORM, labelTemplate));
        clickTo(templateLabelEle, labelTemplate);

        inputDocumentTemplate(templateName)
                .clickExpectedTemplate(templateName);
        //waitFor(4);
        //lateEle(), getLanguageValue("CX.Document.CreateText.Content"));
        return this;

    }

    public DashboardPage publishDocument(boolean... hasConfirm) {
        String publishTitle = getLanguageValue("CX.Document.Creation.Publish");
        WebElement publishBtn = findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_SPAN_TEXT_FORM, publishTitle));
        clickElementViaJs(publishBtn, publishTitle);

        if (hasConfirm.length> 0 && hasConfirm[0]) {
            WebElement confirmBtn = findWebElement(getXPathDynamicStr(docCreationLocator.getConfirmPublish()
                    , getLanguageValue("CX.Document.Creation.Publish")));
            clickTo(confirmBtn, "Confirm " + publishTitle);
        }
        return PageManagement.gotoDashboardPage();
    }


}
