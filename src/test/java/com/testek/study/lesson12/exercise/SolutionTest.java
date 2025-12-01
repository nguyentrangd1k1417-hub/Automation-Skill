package com.testek.study.lesson12.exercise;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static java.lang.Thread.sleep;

@Getter
@Setter
@Slf4j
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
        String categoryName = "Tủ lạnh";
        clickOnElementInDropDownWithName(categoryName, "Tủ lạnh in Danh mục sub menu");

        // Select Nhà cung cấp > LG VietNam
        WebElement formItemSupplierEle = findFormItemElement("supplier");
        clickOnElement(formItemSupplierEle, "Nhà cung cấp");
        String supplierName = "LG VietNam";
        clickOnElementInDropDownWithName(supplierName, "LG VietNam in Nhà cung cấp sub menu");

        // Input Mã
        WebElement formItemCodeEle = findFormItemElement("code");
        String prdCode = "AUTO202505_LG_" + MY_NAME + "_" + timestamp;
        sendKeysToElement(formItemCodeEle, prdCode, "Mã");

        // Input Tên
        WebElement formItemNameEle = findFormItemElement("name");
        String prdName = "Máy giặt AUTO202505_LG_" + MY_NAME + "_" + timestamp;
        sendKeysToElement(formItemNameEle, prdName, "Tên");

        // Input Đơn vị tính
        WebElement formItemUnitEle = findFormItemElement("unit");
        String prdUnit = "Chiếc";
        sendKeysToElement(formItemUnitEle, prdUnit, "Đơn vị tính");

        // Input Description:
        WebElement formItemDescriptionEle = findFormItemElement("description");
        String prdDescription = "Máy giặt LG - Được xây dựng bởi AUTO202505_LG_" + MY_NAME + "_" + timestamp;
        sendKeysToElement(formItemDescriptionEle, prdDescription, "Mô tả");

        // Input Giá
        WebElement formItemPriceEle = findFormItemElement("price");
        String prdPrice = "10000000";
        sendKeysToElement(formItemPriceEle, prdPrice, "Giá");

        // Input Số lượng
        WebElement formItemQuantityEle = findFormItemElement("quantity");
        String prdQuantity = "10";
        sendKeysToElement(formItemQuantityEle, prdQuantity, "Số lượng");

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

        //Verify error message:
        String productId = getTxtByAttribute(productCodeEle, "_value");
        String errorMessageJson = getTxtByAttribute(errorMessageEle, "_value");
        JSONObject root = new JSONObject(errorMessageJson);

        //Verify message success:
        String popUpAddProductResult = "//div[contains(@class,'ant-message-success')]";
        WebElement lblMessage = findWebElementByXpath(popUpAddProductResult);
        Assert.assertEquals(lblMessage.getText(), "Thêm sản phẩm thành công", "Verify message addd product success");

        //Veriy detail info product
        // Get object data
        JSONObject data = root.getJSONObject("data");

        // Get detail value in object data
        String prdIdActual = data.getString("id");
        String prdCodeActual = data.getString("productCode");
        int prdQuantityActual = data.getInt("quantity");
        String prdUnitActual = data.getString("unit");
        String prdNameActual = data.getString("productName");
        String prdDesActual = data.getString("productDesc");
        String prdStatusActual = data.getString("status");

        // Get category name
        JSONObject category = data.getJSONObject("category");
        String categoryNameActual = category.getString("categoryName");

        // Get supplier name
        JSONObject supplier = data.getJSONObject("supplier");
        String supplierNameActual = supplier.getString("supName");

        //Compare value:
        Assert.assertEquals(prdIdActual, productId, "Verify id product");
        Assert.assertEquals(prdCodeActual, prdCode, "Verify code product");
        Assert.assertEquals(prdQuantityActual, Integer.parseInt(prdQuantity), "Verify quantity produc");
        Assert.assertEquals(prdUnitActual, prdUnit, "Verify unit product");
        Assert.assertEquals(prdNameActual, prdName, "Verify name product");
        Assert.assertEquals(prdDesActual, prdDescription, "Verify description product");
        Assert.assertEquals(prdStatusActual, "ACTIVE", "Verify status product");
        Assert.assertEquals(categoryNameActual, categoryName, "Verify name category");
        Assert.assertEquals(supplierNameActual, supplierName, "Verify name supplier");

        //Search product after create:

        //Click on button product
        String mnuProductXpath = "//div[@class='flex items-center']//div[normalize-space()='Sản phẩm']";
        WebElement mnuProductEle = findWebElementByXpath(mnuProductXpath);
        clickOnElement(mnuProductEle, "Button San pham");

        //Search for products
        String txtSearch = "//input[@class='ant-input css-16pw25h h-8']";
        WebElement searchInputEle = findWebElementByXpath(txtSearch);
        sendKeysToElement(searchInputEle, prdCode, true, "Search product");

        //Click on button Search
        String btnSearchXpath = "//button[@testek='btn-search']";
        WebElement btnSearchEle = findWebElementByXpath(btnSearchXpath);
        clickOnElement(btnSearchEle, "Button Search");

        // Wait for loading icon to disappear
        String iconLoadingXpath = "//div[@class='model-loading']";
        waitForDebug(1000);
        mWebDriverWait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(iconLoadingXpath)));

        // Verify search results
        String searchResultXPath = "//tr[starts-with(@class, 'ant-table-row')]";
        List<WebElement> searchResultEles = findElementsByXpath(searchResultXPath);

        // Assert that search results are not empty
        Assert.assertEquals(searchResultEles.size(), 1);

        // Get the Name and Description columns
        WebElement searchResultEle = searchResultEles.get(0);
        WebElement txtCodeTdEle = searchResultEle.findElement(By.xpath(".//td[1]"));
        String txtCodeTd = txtCodeTdEle.getText();

        WebElement txtNameTdEle = searchResultEle.findElement(By.xpath(".//td[2]"));
        String txtNameTd = txtNameTdEle.getText();

        WebElement txtDescTdEle = searchResultEle.findElement(By.xpath(".//td[3]"));
        String txtDescTd = txtDescTdEle.getText();

        WebElement txtQuantityTdEle = searchResultEle.findElement(By.xpath(".//td[4]"));
        String txtQuantityTd = txtQuantityTdEle.getText();

        WebElement txtPriceTdEle = searchResultEle.findElement(By.xpath(".//td[5]"));
        String txtPriceTd = txtPriceTdEle.getText();

        WebElement txtUnitTdEle = searchResultEle.findElement(By.xpath(".//td[6]"));
        String txtUnitTd = txtUnitTdEle.getText();

        WebElement txtSupplierNameTdEle = searchResultEle.findElement(By.xpath(".//td[7]"));
        String txtSupplierNameTd = txtSupplierNameTdEle.getText();

        WebElement txtCategoryNameTdEle = searchResultEle.findElement(By.xpath(".//td[8]"));
        String txtCategoryNameTd = txtCategoryNameTdEle.getText();

        WebElement txtStatusTdEle = searchResultEle.findElement(By.xpath(".//td[9]"));
        String txtStatusTd = txtStatusTdEle.getText();

        //Compare info product:
        Assert.assertEquals(txtCodeTd, prdCode, "Verify code product in search result");
        Assert.assertEquals(txtNameTd, prdName, "Verify name product in search result");
        Assert.assertEquals(txtDescTd, prdDescription, "Verify description product in search result");
        Assert.assertEquals(txtQuantityTd, prdQuantity, "Verify quantity product in search result");
        Assert.assertEquals(txtPriceTd, prdPrice, "Verify price product in search result");
        Assert.assertEquals(txtUnitTd, prdUnit, "Verify unit product in search result");
        Assert.assertEquals(txtSupplierNameTd, supplierName, "Verify supplier name in search result");
        Assert.assertEquals(txtCategoryNameTd, categoryName, "Verify category name in search result");
        Assert.assertEquals(txtStatusTd, "ACTIVE", "Verify statú product in search resultis ACTIVE");

    }


    // find list element by XPATH
    public List<WebElement> findElementsByXpath(String xpath) {
        log.info("Finding elements by XPATH: {}", xpath);
        return mWebDriver.findElements(By.xpath(xpath));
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

    private String getTxtByAttribute(WebElement webElement, String attribute) {
        return webElement.getAttribute(attribute);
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