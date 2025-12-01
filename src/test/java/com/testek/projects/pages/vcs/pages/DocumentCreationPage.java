package com.testek.projects.pages.vcs.pages;

import com.testek.consts.FrameConst;
import com.testek.driver.DriverManager;
import com.testek.projects.common.BasePage;
import com.testek.projects.dataprovider.model.CXDocumentCreationModel;
import com.testek.projects.pages.vcs.objects.DocumentCreationObjects;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

@Getter
public class DocumentCreationPage extends BasePage {
    private final DocumentCreationObjects creationObjects;

    public DocumentCreationPage() {
        webDriver = DriverManager.getDriver();
        PageFactory.initElements(webDriver, this);

        creationObjects = DocumentCreationObjects.getInstance();
    }

    /**
     * Create new menu document
     *
     * @param model : Test data model for new menu
     */
    public DashboardPage addNewMenu(CXDocumentCreationModel model) {
        String title = String.format("%s_%s",model.getTitle().getValue(), System.nanoTime());
        model.getTitle().setValue(title);

        return addNewMenu(model.getTitle().getValue());
    }

    /**
     * Create new menu document
     *
     * @param title : Title of new menu
     */
    public DashboardPage addNewMenu(String title) {
        return creationObjects.inputTitle(title)
                .clickCreateMenu()
                .publishDocument();
    }

    /**
     * Create new text document
     *
     * @param model : Test data model for new menu
     */
    public DashboardPage addNewTextDocument(CXDocumentCreationModel model) {
        String title = String.format("%s_%s",model.getTitle().getValue(), System.nanoTime());
        model.getTitle().setValue(title);

        return addNewTextDocument(model.getTitle().getValue(),model.getTemplate().getValue());
    }


    /**
     * Create new text document
     *
     * @param title : Title of new text document
     */
    public DashboardPage addNewTextDocument(String title, String template) {
        return creationObjects.inputTitle(title)
                .clickCreateText()
                .chooseDocumentTemplate(template)
                .publishDocument(true);
    }

    /**
     * Create new text document
     */
    public DashboardPage addNewDatabaseDocument(String title, String template) {
        return creationObjects.inputTitle(title)
                .clickCreateText()
                .chooseDocumentTemplate(template)
                .publishDocument();
    }

    public DocumentCreationPage verifyDocumentCreationPage() {
        WebElement lblMenuDescEle = creationObjects.findMenuDescDetail();
        assertTrueCondition(lblMenuDescEle, verifyElementDisplayed(lblMenuDescEle),
                FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Create Menu description displayed on Document Creation Page");
        assertEqualCondition(lblMenuDescEle, getLanguageValue("CX.Document.CreateMenu.Content"),
                getTextElement(lblMenuDescEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE,
                "Verify Create Menu description");

        WebElement lblTextDescEle = creationObjects.findTextDescDetail();
        assertTrueCondition(lblTextDescEle, verifyElementDisplayed(lblTextDescEle),
                FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Create Text description displayed on Document Creation Page");
        assertEqualCondition(lblTextDescEle, getLanguageValue("CX.Document.CreateText.Content"),
                getTextElement(lblTextDescEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE,
                "Verify Create Text description");

        WebElement lblDatabaseDescEle = creationObjects.findDatabaseDetail();
        assertTrueCondition(lblDatabaseDescEle, verifyElementDisplayed(lblDatabaseDescEle),
                FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Create Database description displayed on Document Creation Page");
        assertEqualCondition(lblDatabaseDescEle, getLanguageValue("CX.Document.CreateDatabase.Content"),
                getTextElement(lblDatabaseDescEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE,
                "Verify Create Database description");
        return this;
    }

}
