package com.testek.projects.testscript.vcs;

import com.testek.annotations.FrameAnnotation;
import com.testek.consts.AuthorType;
import com.testek.consts.FrameConst;
import com.testek.driver.BrowserFactory;
import com.testek.driver.DriverManager;
import com.testek.projects.common.TestBase;
import com.testek.projects.dataprovider.model.CXDocumentCreationModel;
import com.testek.projects.dataprovider.providers.CreateDocumentProvider;
import com.testek.projects.pages.PageManagement;
import com.testek.projects.pages.vcs.pages.DashboardPage;
import com.testek.projects.pages.vcs.pages.DocumentCreationPage;
import com.testek.projects.pages.vcs.pages.LoginPage;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Objects;

@Slf4j
public class CXDocumentTest extends TestBase {
    LoginPage loginPage;
    DashboardPage dashboardPage;

    DocumentCreationPage docCreationPage;

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        if (Objects.isNull(DriverManager.getDriver())) {
            BrowserFactory.initWebDriver(FrameConst.ExecuteConfig.EXE_BROWSER);
        }
        loginPage = PageManagement.gotoLoginPage();
        dashboardPage = loginPage.login();
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
       dashboardPage.gotoDashboardPage();
    }

    @FrameAnnotation(category = {FrameConst.CategoryType.REGRESSION}, author = {AuthorType.Vincent}, reviewer = {AuthorType.Vincent})
    @Test(description = "Verify creating a new document with type: Menu", dataProvider = "CX_Document_Create_Menu", dataProviderClass = CreateDocumentProvider.class)
    public void CX_Document_Create_Menu_001_Valid(CXDocumentCreationModel documentModel) {
        dashboardPage.verifyAccessDashboardPage();
        docCreationPage = dashboardPage.chooseDocument(documentModel);

        dashboardPage = docCreationPage.verifyDocumentCreationPage()
                .addNewMenu(documentModel);
        dashboardPage.verifyMenuDocumentDetails(documentModel);
    }


    @FrameAnnotation(category = {FrameConst.CategoryType.REGRESSION}, author = {AuthorType.Vincent}, reviewer = {AuthorType.Vincent})
    @Test(description = "Verify creating a new document with type: Menu", dataProvider = "CX_Document_Create_Menu", dataProviderClass = CreateDocumentProvider.class)
    public void CX_Document_Create_Text_001_Valid(CXDocumentCreationModel documentModel) {
        dashboardPage.verifyAccessDashboardPage();
        docCreationPage = dashboardPage.chooseDocument(documentModel);

        dashboardPage = docCreationPage.verifyDocumentCreationPage()
                .addNewTextDocument(documentModel);
        dashboardPage.verifyMenuDocumentDetails(documentModel);
    }



}
