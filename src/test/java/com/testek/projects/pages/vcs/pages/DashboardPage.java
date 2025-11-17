package com.testek.projects.pages.vcs.pages;

import com.testek.consts.FrameConst;
import com.testek.driver.DriverManager;
import com.testek.projects.common.BasePage;
import com.testek.projects.dataprovider.model.CXDocumentCreationModel;
import com.testek.projects.pages.vcs.objects.DashboardObjects;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

@Getter
public class DashboardPage extends BasePage {
    private final DashboardObjects dashboardObjects;

    public DashboardPage() {
        webDriver = DriverManager.getDriver();
        PageFactory.initElements(webDriver, this);

        dashboardObjects = DashboardObjects.getInstance();
    }

    public DocumentCreationPage chooseDocument(CXDocumentCreationModel documentModel) {
        return chooseDocument(documentModel.getParent().getValue());
    }

    public DocumentCreationPage chooseDocument(String parentName) {
        WebElement searchMenuEle = dashboardObjects.findSearchMenuEle();
        inputText(searchMenuEle, getLanguageValue("CX.SearchMenu"), parentName);
        WebElement documentEle = dashboardObjects.findExactlyDocumentEle(parentName);

        clickElementViaJs(documentEle, "Choose document: " + parentName);
        waitFor(2);
        clickElementViaJs(dashboardObjects.findAddButtonEle(), "Click [Add] to add new document");
        return new DocumentCreationPage();
    }

    // *************** VERIFY *****************/
    public void verifyAccessDashboardPage() {
        WebElement logoEle = dashboardObjects.findLogoEle();
        assertTrueCondition(logoEle, verifyElementDisplayed(logoEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify access Dashboard Page");

        WebElement knowledgeEle = dashboardObjects.findKnowledgeEle();
        assertTrueCondition(knowledgeEle, verifyElementDisplayed(knowledgeEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Knowledge shown on Dashboard Page");
        assertEqualCondition(knowledgeEle, getLanguageValue("CX.Knowledge"), getTextElement(knowledgeEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Knowledge text on Dashboard Page");

        WebElement trainingEle = dashboardObjects.findTrainingEle();
        assertTrueCondition(trainingEle, verifyElementDisplayed(trainingEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Training shown on Dashboard Page");
        assertEqualCondition(trainingEle, getLanguageValue("CX.Training"), getTextElement(trainingEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Training text on Dashboard Page");
    }

    public void verifyMenuDocumentDetails(CXDocumentCreationModel documentModel) {
        verifyMenuDocumentDetails(documentModel.getAuthor().getValue(),
                documentModel.getTitle().getValue(),
                getLanguageValue("CX.Document.Creation.Publish.Status"));
    }

    public void verifyMenuDocumentDetails(String author, String title, String status) {
        WebElement authorEle = dashboardObjects.findDocumentAuthorEle();
        assertEqualCondition(authorEle, author, getTextElement(authorEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Document Author");

        WebElement titleEle = dashboardObjects.findDocumentTitleEle();
        assertEqualCondition(titleEle, title, getTextElement(titleEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Document Title");

        WebElement statusEle = dashboardObjects.findDocumentStatusEle();
        assertEqualCondition(statusEle, status, getTextElement(statusEle), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify Document Status");
    }

    public void gotoDashboardPage() {
        String url = "https://know-app.digitranz.io/admin/knowledge/document";
        goToURL(url);
    }
}
