package com.testek.study.lesson16.homework.testscript;

import com.testek.annotations.FrameAnnotation;
import com.testek.consts.AuthorType;
import com.testek.consts.FrameConst;
import com.testek.projects.common.TestBase;
import com.testek.projects.dataprovider.CreateOrderProvider;
import com.testek.projects.dataprovider.model.CreateOrderModel;
import com.testek.projects.dataprovider.providers.CreateProductProvider;
import com.testek.study.lesson16.homework.page.pages.HomePage;
import com.testek.study.lesson16.homework.page.pages.OrderPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CreateOrderTest extends TestBase {
    OrderPage orderPage;
    HomePage homePage;

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        super.beforeClass();
        homePage = new HomePage();
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        orderPage = homePage.gotoOrderPage();
    }

    @FrameAnnotation(category = {FrameConst.CategoryType.REGRESSION}, author = {
            AuthorType.Vincent}, reviewer = {AuthorType.Vincent})
    @Test(description = "Verify creating a new order", dataProvider = "TK_CreateOrder_001_Valid", dataProviderClass = CreateOrderProvider.class)
    public void TK_CreateOrder_001_Valid(CreateOrderModel model) {
        orderPage.verifyOrderPageDisplay() // Verify order page hien thi
                .clickToCreateNewOrder()     // Click button Create Order
                .fillOrderInformation(model)
                .clickToAddMoreOrder()
                .verifyOrderCreation()
                .fillOrderInformation(model)
                .clickToAddMoreOrder()
                .verifyOrderCreation()
                .goToSearchOrder()
                .verifySearchOrderInformation();
    }
}
