package com.testek.study.lesson16.homework.page.objects;

import com.testek.study.lesson16.homework.page.locator.OrderLocator;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class OrderObject  extends BaseObjects {
    @Getter
    public static OrderObject instance = new OrderObject();

    private OrderObject() {
    }

    public WebElement findTxtCustomerEle() {
        return findWebElement(OrderLocator.CUSTOMER_ID_INPUT_ID);
    }

    public WebElement findTxtPhoneEle() {
        return findWebElement(OrderLocator.PHONE_NUMBER_INPUT_ID);
    }

    public WebElement findTxtShipperPhoneEle() {
        return findWebElement(OrderLocator.SHIPPER_PHONE_INPUT_ID);
    }

    public WebElement findTxtEmailEle() {
        return findWebElement(OrderLocator.EMAIL_INPUT_ID);
    }

    public WebElement findTxtAddressEle() {
        return findWebElement(OrderLocator.SHIPPING_ADDRESS_INPUT_ID);
    }

    public WebElement findChkInvoiceAddressEle() {
        return findWebElement(OrderLocator.INVOICE_ADDRESS_CHECKBOX_XPATH);
    }

    public List<WebElement> findChkInvoiceAddressCheckedEle() {
        return getListWebElement(By.xpath(OrderLocator.INVOICE_ADDRESS_CHECKBOX_CHECKED_XPATH));
    }

    public WebElement findTxtEmployeeEle() {
        return findWebElement(OrderLocator.EMPLOYEE_ID_INPUT_ID);
    }

    public WebElement findTxtOrderCodeEle() {
        return findWebElement(OrderLocator.ORDER_CODE_INPUT_XPATH);
    }

    public WebElement findTxtErrorMessageEle() {
        return findWebElement(OrderLocator.ERROR_MESSAGE_TEXTAREA_XPATH);
    }

    public WebElement findTxtSuccessMessage() {
        return findWebElement(OrderLocator.SUCCESS_MESSAGE_LABEL_XPATH);
    }

    public WebElement findDropdownOptionEle(String text) {
        return findWebElement(String.format(OrderLocator.DROPDOWN_OPTION_XPATH, text));
    }

    public WebElement findLblNavOrderEle() {
        return findWebElement(OrderLocator.NAVBAR_ORDER_LABEL_XPATH);
    }

    public List<WebElement> findIconLoadingEle() {
        return getListWebElement(By.xpath(OrderLocator.ICON_LOADING_XPATH));
    }

    // Choose customer in dropdown
    public void selectFirstCustomer(String customerName) {
        clickElementViaJs(findTxtCustomerEle(), "Customer");
        inputText(findTxtCustomerEle(), "Customer", customerName);
        clickTo(findDropdownOptionEle(customerName), "the first Customer");
    }

    // Choose employee in dropdown
    public void selectFirstEmployee(String employeeName) {
        clickElementViaJs(findTxtEmployeeEle(), "Employee");
        inputText(findTxtEmployeeEle(), "Employee", employeeName);
        clickTo(findDropdownOptionEle(employeeName), "the first employee");
    }

    // Input phone number
    public void inputPhone(String phone) {
        this.inputText(findTxtPhoneEle(), "Phone", phone);
    }

    // Input phone number of Shipper
    public void inputShipperPhone(String phone) {
        this.inputText(findTxtShipperPhoneEle(), "Phone", phone);
    }

    // Input email
    public void inputEmail(String email) {
        this.inputText(findTxtEmailEle(), "Email", email);
    }

    // Input address
    public void inputAddress(String address) {
        this.inputText(findTxtAddressEle(), "Address", address);
    }

    // Select checkbox
    public void selectCheckboxAddress() {
        if (findChkInvoiceAddressCheckedEle().isEmpty()) {
            clickTo(findChkInvoiceAddressEle(), "Checkbox Giống địa chỉ giao hàng");
        }
    }

    // Click Add more button
    public void clickAddButton() {
        clickTo(findBtnAddEle(), "Add Order Button");
    }

    public void clickAddMoreButton() {
        clickTo(findBtnAddMoreEle(), "Add More Order Button");
    }

    public String getTextPopUpAddProductResult() {
        return getTextElement(findPopUpAddProductResultEle());
    }

    public void clickNavOrder() {
        clickTo(findLblNavOrderEle(), "Order Navigation");
    }

    public void isIconLoadingNotDisplayed() {
        waitFor(1);
        getWaitDriver().until(ExpectedConditions.invisibilityOfAllElements(findIconLoadingEle()));
    }

    public void clickSearchOrderButton() {
        clickTo(findLblNavOrderEle(), "Create Order Button");
    }

    public void clickSearchButton() {
        clickTo(findBtnSearchEle(), "Search Button");
        isIconLoadingNotDisplayed();
    }

    public void inputSearchText(String text) {
        inputText(findChbSearchEle(), "Search Input", text);
    }
}

