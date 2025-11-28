package com.testek.study.lesson16.homework.page.locator;


import lombok.Getter;

public class OrderLocator extends BaseLocator {
    /* Create Order */
    public static final String NAVBAR_ORDER_LABEL_XPATH = "//div[@testek='the-navbar']//div[text()='Đơn hàng']";
    public static final String CUSTOMER_ID_INPUT_ID = "ID|form_item_customerId";
    public static final String PHONE_NUMBER_INPUT_ID = "ID|form_item_phoneNum";
    public static final String SHIPPER_PHONE_INPUT_ID = "ID|form_item_shippingPhoneNum";
    public static final String EMAIL_INPUT_ID = "ID|form_item_email";
    public static final String SHIPPING_ADDRESS_INPUT_ID = "ID|form_item_shipAddress";
    public static final String INVOICE_ADDRESS_CHECKBOX_XPATH = "//input[@type = 'checkbox']/ancestor::label";
    public static final String EMPLOYEE_ID_INPUT_ID = "ID|form_item_employeeId";
    public static final String ICON_LOADING_XPATH = "//div[@class='model-loading']";
    public static final String ORDER_CODE_INPUT_XPATH = "//input[@placeholder = 'Mã đơn hàng']";
    public static final String ERROR_MESSAGE_TEXTAREA_XPATH = "//div[normalize-space() = 'Error message' and contains(@class, 'w-full')]//textarea";
    public static final String SUCCESS_MESSAGE_LABEL_XPATH = "//span[normalize-space() = 'Thêm đơn hàng thành công']";
    public static final String DROPDOWN_OPTION_XPATH = "//td[text()='%s']";
    public static final String INVOICE_ADDRESS_CHECKBOX_CHECKED_XPATH = "//input[@type = 'checkbox']/ancestor::label[contains(@class, 'checked')]";
    @Getter
    public static OrderLocator instance = new OrderLocator();

    private OrderLocator() {
    }
}
