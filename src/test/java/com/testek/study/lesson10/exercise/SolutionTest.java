package com.testek.study.lesson10.exercise;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

import static java.lang.Thread.sleep;

@Slf4j
@Getter
@Setter
public class SolutionTest {
    // The driver for interacting with the webpage
    private WebDriver mWebDriver;
    private static final String TESTEK_URL = "https://testek.vn/lab/auto/login";
    private static final String USERNAME = "admin_com_role";
    private static final String PASSWORD = "aA12345678@";
    private static final String MY_NAME = "TESTEK";
    private WebDriverWait mWebDriverWait;
    private Actions mActions;

    /**
     * Method will be executed before each class, configure Chrome Driver and initialize
     */
    @BeforeClass
    public void beforeClass() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--max-window-size");
        chromeOptions.addArguments("--remote-allow-origins=*");
        mWebDriver = new ChromeDriver(chromeOptions);
        mWebDriverWait = new WebDriverWait(mWebDriver, Duration.ofSeconds(20));
        mActions = new Actions(mWebDriver);
    }

    /**
     * Method will be executed after each class, will close all running chrome sessions - Debug Mode
     **/
    @AfterClass
    public void afterClass() {
        if (Objects.nonNull(mWebDriver)) mWebDriver.quit();
    }

    /**
     * URL: <a href="https://testek.vn/lab/auto/web-elements">...</a>
     * Access to @link{Menu#FORM} navigation
     */
    @Test(description = "AddNewProduct")
    public void testAddNewProduct() {
        // Set time
        String timestamp = LocalDateTime.now().toString();

        // Handle your code here
        //Login into the system
        gotoTestWebsite(USERNAME, PASSWORD);

        // Click Sản phẩm in Menu
        String subMenuProductXpath = "//div[@class='flex items-center']/descendant::div[normalize-space()='Sản phẩm']";
        clickOnElement(findWebElementByXpath(subMenuProductXpath), "Sản phẩm");

        // Click button Thêm sản phẩm
        String btnAddProductXpath = "//span[normalize-space()='Thêm sản phẩm']";
        clickOnElement(findWebElementByXpath(btnAddProductXpath), "Thêm sản phẩm");

        // Select Danh mục > Máy giặt
        WebElement formItemCategoryEle = findFormItemElement("category");
        clickOnElement(formItemCategoryEle, "Danh mục sub menu");
        clickOnElementInDropDownWithName("Tủ lạnh", "Tủ lạnh in Danh mục sub menu");

        // Select Nhà cung cấp > LG VietNam
        WebElement formItemSupplierEle = findFormItemElement("supplier");
        clickOnElement(formItemSupplierEle, "Nhà cung cấp");
        clickOnElementInDropDownWithName("LG VietNam", "LG VietNam in Nhà cung cấp sub menu");

        // Input Mã
        WebElement formItemCodeEle = findFormItemElement("code");
        sendKeysToElement(formItemCodeEle, "AUTO202505_LG_" + MY_NAME + "_" + timestamp, "Mã");

        // Input Tên
        WebElement formItemNameEle = findFormItemElement("name");
        sendKeysToElement(formItemNameEle, "Máy giặt AUTO202505_LG_" + MY_NAME + "_" + timestamp, "Tên");

        // Input Đơn vị tính
        WebElement formItemUnitEle = findFormItemElement("unit");
        sendKeysToElement(formItemUnitEle, "Chiếc", "Đơn vị tính");

        // Input Tên
        WebElement formItemDescriptionEle = findFormItemElement("description");
        sendKeysToElement(formItemDescriptionEle, "Máy giặt LG - Được xây dựng bởi AUTO202505_LG_" + MY_NAME + "_" + timestamp, "Mô tả");

        // Input Giá
        WebElement formItemPriceEle = findFormItemElement("price");
        sendKeysToElement(formItemPriceEle, "10000000", "Giá");

        // Input Số lượng
        WebElement formItemQuantityEle = findFormItemElement("quantity");
        sendKeysToElement(formItemQuantityEle, "10", "Số lượng");


        // Click on btn Thêm
        WebElement btnAddEle = findWebElementByXpath("//span[text()='Thêm']//parent::button");
        clickOnElement(btnAddEle, "Thêm");

        // Output Mã sản phẩm
        WebElement productCodeEle = findWebElementByXpath("//input[@placeholder='Mã sản phẩm']");
        waitForEleDisplayed(productCodeEle);
        printInfo(productCodeEle, "Mã sản phẩm");

        // Output Error message
        WebElement errorMessageEle = findWebElementByXpath("//textarea[@class='input']");
        printInfo(errorMessageEle, "Error message");
    }

    /**
     * Click on element in dropdown with name
     *
     * @param name  : name of the element in dropdown
     * @param title : title of the element for logging
     */
    public void clickOnElementInDropDownWithName(String name, String title) {
        final String DROPDOWN_ITEM_XPATH = "//td[normalize-space()='%s']";
        WebElement dropdownItemEle = findWebElementByXpath(String.format(DROPDOWN_ITEM_XPATH, name));
        clickOnElement(dropdownItemEle, title);
        pressTABByAction();
    }

    /**
     * Find form item element by form item name
     *
     * @param formItem : name of the form item
     * @return WebElement of the form item
     */
    public WebElement findFormItemElement(String formItem) {
        final String FORM_ITEM_ID = "form_item_%s";
        return findWebElementById(String.format(FORM_ITEM_ID, formItem));
    }

    /**
     * Wait for error message not to be visible
     */
    public void waitForErrorMessageNotToBeVisible() {
        log.info("Waiting for error message not to be visible");
        WebElement errorMessageXpath = findWebElementByXpath("//div[@role='alert']");
        mWebDriverWait.until(ExpectedConditions.invisibilityOf(errorMessageXpath));
    }

    /**
     * Wait for element displayed
     */
    public void waitForEleDisplayed(WebElement element) {
        log.info("Waiting for element displayed: {}", element);
        waitForDebug(1000); // Wait for 1 second to ensure the element is ready
    }

    /**
     * Wait for element clickable
     */
    private WebElement waitForElementClickable(WebElement element) {
        log.info("Waiting for element clickable: {}", element);
        return mWebDriverWait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait for element to be visible
     */
    public WebElement findWebElementByXpath(String xpath) {
        return mWebDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }

    public WebElement findWebElementById(String id) {
        return mWebDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
    }

    /**
     * Send keys to element
     */
    private void sendKeysToElement(WebElement element, String text, boolean isClear, String title) {
        log.info("Send keys to element {}: {}", title, element);
        if (element == null) {
            log.error("Element not found: {}", element);
            return;
        }
        waitForElementClickable(element);
        // Clear the text if isClear = true
        if (isClear) {
            element.clear();
        }
        element.sendKeys(text);
        log.info("Send keys to element: {}", text);
    }

    private void sendKeysToElement(WebElement element, String text, String title) {
        sendKeysToElement(element, text, true, title);
    }

    /**
     * Click on element
     */
    private void clickOnElement(WebElement element, String title) {
        log.info("Click on element {}: {}", title, element);
        waitForElementClickable(element);
        if (element == null) {
            log.error("Element not found: {}", element);
            return;
        }
        element.click();
        // Can add JS click if needed
        log.info("Clicked on element: {}", element);
    }


    private void printInfo(WebElement element, String title) {
        String output = element.getAttribute("_value");
        if (output.isBlank()) {
            log.info("{} is blank", title);
            return;
        }
        log.info("{} is {}", title, output);
    }

    private void pressTABByAction() {
        log.info("Press TAB by Action");
        mActions.sendKeys(Keys.TAB).perform();
        log.info("Pressed TAB");
    }


    /**
     * Go to Test Website
     */
    private void gotoTestWebsite(String username, String password) {
        mWebDriver.get(TESTEK_URL);
        log.info("Navigated to URL: {}", TESTEK_URL);

        //Input username
        WebElement usernameEle = mWebDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("normal_login_username")));
        sendKeysToElement(usernameEle, username, "Username");
        //Input password
        WebElement passwordEle = mWebDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("normal_login_password")));
        sendKeysToElement(passwordEle, password, "Password");

        // Click btn Login
        WebElement btnLoginEle = mWebDriverWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Đăng nhập']")));
        clickOnElement(btnLoginEle, "Login");
    }

    /**
     * Sleep for debugging
     *
     * @param milliseconds : number of milliseconds
     */
    private void waitForDebug(long milliseconds) {
        try {
            sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}