package com.testek.study.lesson16.homework.page.pages;

import com.testek.consts.FrameConst;
import com.testek.projects.common.BasePage;
import com.testek.projects.dataprovider.model.CreateOrderModel;
import com.testek.study.lesson16.homework.page.objects.OrderObject;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
public class OrderPage extends BasePage {
    private static final String YOUR_NAME = "Testekvn";
    public static List<String> shipperPhoneNumbers;
    private final OrderObject orderObjects;

    public OrderPage() {
        super();
        PageFactory.initElements(webDriver, this);
        orderObjects = OrderObject.getInstance();
        shipperPhoneNumbers = new ArrayList<>();
    }

    public OrderPage fillOrderInformation() {
        String phone = "01" + System.currentTimeMillis();
        shipperPhoneNumbers.add(phone);
        String shipperPhone = "02" + System.currentTimeMillis();
        String email = YOUR_NAME + System.currentTimeMillis() + "@gmail.com";
        String address = "Auto_" + YOUR_NAME + "_" + System.currentTimeMillis();
        return fillOrderInformation(phone, shipperPhone, email, address);
    }

    public OrderPage fillOrderInformation(CreateOrderModel model) {
        String phone = model.getPhone().getValue() + String.valueOf(System.currentTimeMillis()).substring(6, 13);
        shipperPhoneNumbers.add(phone);
        String shipperPhone = model.getShipperPhone().getValue() + String.valueOf(System.currentTimeMillis()).substring(6, 13);
        String email = model.getEmail().getValue() + System.currentTimeMillis() + "@gmail.com";
        String address = model.getAddress().getValue() + "_" + System.currentTimeMillis();
        return fillOrderInformation(phone, shipperPhone, email, address);
    }


    public OrderPage fillOrderInformation(String phone, String shipperPhone, String email, String address) {
        orderObjects.selectFirstCustomer("LINH CHI");
        orderObjects.inputPhone(phone);
        orderObjects.inputShipperPhone(shipperPhone);
        orderObjects.inputEmail(email);
        orderObjects.inputAddress(address);
        orderObjects.selectCheckboxAddress();
        orderObjects.selectFirstEmployee("Mai Quỳnh Chi");
        return this;
    }

    /* Verify the order page display */
    public OrderPage verifyOrderPageDisplay() {
        assertTrueCondition(orderObjects.findBtnAddEle(), Objects.nonNull(orderObjects.findBtnAddEle()), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify the Order page is displayed");
        return this;
    }

    public OrderPage clickToCreateNewOrder() {
        orderObjects.clickAddButton();
        return this;
    }

    public OrderPage clickToAddMoreOrder() {
        orderObjects.clickAddMoreButton();
        return this;
    }

    /**
     * Verify the order creation
     */
    public OrderPage verifyOrderCreation() {
        // Verify success message
        assertTrueCondition(orderObjects.findPopUpAddProductResultEle(), orderObjects.findPopUpAddProductResultEle().isDisplayed(), FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Verify the success message is displayed after adding a Order");
        waitForElementInvisible(orderObjects.findPopUpAddProductResultEle());
        return this;
    }

    public OrderPage goToSearchOrder() {
        orderObjects.clickSearchOrderButton();
        return this;
    }

    public void verifySearchOrderInformation() {
        for (String shipperPhoneNumber : shipperPhoneNumbers) {
            // Verify the Order is added to the list
            orderObjects.inputSearchText(shipperPhoneNumber);

            //click on button Search
            orderObjects.clickSearchButton();

            // Verify search results
            List<WebElement> searchResultList = orderObjects.findListSearchResultEle();
            log.info("Number of search results: {}", searchResultList.size());

            // Check each row contains the shipper phone number
            for (int i = 0; i < searchResultList.size(); i++) {
                // Get the shipper phone number columns
                log.info("[ROUND]= {}", i);
                WebElement searchResultEle = searchResultList.get(i);
                WebElement tdMobileColEle = searchResultEle.findElement(By.xpath(".//td[2]"));
                String tdMobileColEleText = tdMobileColEle.getText();

                boolean isMatch = tdMobileColEleText.equals(shipperPhoneNumber);

                log.info("Row {} SDT shipper: {} => Match: with{} is {}", i + 1, tdMobileColEleText, shipperPhoneNumber, isMatch);
                assertTrueCondition(null, isMatch, FrameConst.FailureHandling.CONTINUE_ON_FAILURE, "Result return in row " + (i + 1) + "does not equal " + shipperPhoneNumber + " in SDT");
            }
        }
    }
}
