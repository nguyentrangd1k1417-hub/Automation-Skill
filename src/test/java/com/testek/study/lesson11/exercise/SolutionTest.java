package com.testek.study.lesson11.exercise;

import com.testek.study.common.Menu;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
    private WebDriverWait mWebDriverWait;
    private Actions mActions;
    private JavascriptExecutor mJavascriptExecutor;
    private SoftAssert mSoftAssert;

    /**
     * Method will be executed before each class, configure Chrome Driver and initialize
     */
    @BeforeClass
    public void beforeClass() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--max-window-size");
        chromeOptions.addArguments("--remote-allow-origins=*");
        mWebDriver = new ChromeDriver(chromeOptions);
        mWebDriverWait = new WebDriverWait(mWebDriver, Duration.ofSeconds(10));
        mActions = new Actions(mWebDriver);
        mJavascriptExecutor = (JavascriptExecutor) mWebDriver;
        mSoftAssert = new SoftAssert();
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
     * Access to Elements navigation
     */
    @Test(description = "Element Interaction: Student Form")
    public void testStudentForm() {
        //Set variable
        String firstName = "Pho";
        String lastName = "Mai";
        String email = "phomai@gmail.com";
        String sex = "female";
        String phoneNumber = "0901231239";
        String dob = "01-01-2025";
        String subjects = "Math";
        String hobbies = "Music";
        String address = "Hanoi";

        //go to test website
        gotoTestWebsite(Menu.FORM, Menu.STUDENT_FORM);

        // Handle your code here
        final String FORM_RADIO_TEST_ID_XPATH = "//input[@test-id = 'input-%s']/ancestor::label";
        final String FORM_CHECKBOX_VALUE_XPATH = "//input[@value = '%s']/ancestor::label";
        final String XPATH_TXT_AREA_FORM = "//textarea[@id = '%s']";
        final String XPATH_BUTTON_FORM = "//button[@test-id = '%s']";

        // Input First Name
        String txtFirstNameId = "firstName";
        WebElement txtFirstNameEle = findWebElementById(txtFirstNameId);
        sendKeysToElement(txtFirstNameEle, firstName, "first name", true);

        // Input Last Name
        String txtLastNameId = "lastName";
        WebElement txtLastNameEle = findWebElementById(txtLastNameId);
        sendKeysToElement(txtLastNameEle, lastName, "last name", true);

        // Input email
        String txtEmailXPath = "//input[@test-id = 'input-email']";
        WebElement txtEmailEle = findWebElementByXpath(txtEmailXPath);
        sendKeysToElement(txtEmailEle, email, "email", true);

        // Select Female radio button
        String rdoFemaleXPath = String.format(FORM_RADIO_TEST_ID_XPATH, sex);
        WebElement rdoFemaleEle = findWebElementByXpath(rdoFemaleXPath);
        mActions.click(rdoFemaleEle).perform();

        // Input mobile
        String txtMobileId = "mobile";
        WebElement txtMobileEle = findWebElementById(txtMobileId);
        sendKeysToElement(txtMobileEle, phoneNumber, "mobile", true);

        // Input Dob
        String txtDobId = "dob";
        WebElement txtDobEle = findWebElementById(txtDobId);
        sendKeysToElement(txtDobEle, dob, "date of birth", true);

        // Input Subject
        String txtSubjectId = "subjects";
        WebElement txtSubjectEle = findWebElementById(txtSubjectId);
        sendKeysToElement(txtSubjectEle, subjects, "subjects", true);

        // Check Music hobbies
        String chkMusicXPath = String.format(FORM_CHECKBOX_VALUE_XPATH, hobbies);
        WebElement chkMusicEle = findWebElementByXpath(chkMusicXPath);
        if (!chkMusicEle.isSelected()) {
            mActions.click(chkMusicEle).perform();
        }

        // Input Address
        String txtAddressXPath = "//textarea[@test-id ='textarea-address']";
        WebElement txtAddressEle = findWebElementByXpath(txtAddressXPath);
        sendKeysToElement(txtAddressEle, address, "address", true);

        // Click Submit button
        String btnSubmitId = "submit-button";
        WebElement btnSubmitEle = findWebElementById(btnSubmitId);
        mActions.click(btnSubmitEle).perform();

        // Verify the result
        WebElement txtResultEle = waitForEleVisible(By.id("outputTextStudent"), "Thong tin ban da nhap");
        assertNotNullObj(txtResultEle, "Thong tin ban da nhap");
        String resultText = txtResultEle.getAttribute("value");

        String[] resultLines = resultText.split("\n");
        assertEqualsObj(resultLines[1].trim(), "First Name: " + firstName, "First name not matched");
        assertEqualsObj(resultLines[2].trim(), "Last Name: " + lastName, "Last name not matched");
        assertEqualsObj(resultLines[3].trim(), "Email: " + email, "Email not matched");
        assertEqualsObj(resultLines[4].trim(), "Gender: Female", "Gender not matched");
        assertEqualsObj(resultLines[5].trim(), "Mobile: " + phoneNumber, "Phone number not matched");
        assertEqualsObj(resultLines[6].trim(), "Date of Birth: " + convertDateToString(dob), "Dob not matched");
        assertEqualsObj(resultLines[7].trim(), "Subjects: " + subjects, "Subjects not matched");
        assertEqualsObj(resultLines[8].trim(), "Hobbies: " + hobbies, "Subjects not matched");
        assertEqualsObj(resultLines[9].trim(), "Address: " + address, "Address not match");
    }

    @Test(description = "Login > Dashboard > Sản phẩm")
    public void testSearchProducts() {
        mWebDriver.get(TESTEK_URL);

        // login to the website
        String txtAccountId = "normal_login_username";
        WebElement txtAccountEle = findWebElementById(txtAccountId);
        sendKeysToElement(txtAccountEle, USERNAME, "Text box username", true);

        String txtPassId = "normal_login_password";
        WebElement txtPassEle = findWebElementById(txtPassId);
        sendKeysToElement(txtPassEle, PASSWORD, "Text box Password", true);

        //click on button Login
        String btnSubmitXpath = "//button[@type='submit']";
        WebElement btnSubmitEle = findWebElementByXpath(btnSubmitXpath);
        clickOnElement(btnSubmitEle, "Button Submit");

        //click on button Dashboard
        String mnuProductXpath = "//div[@class='flex items-center']//div[normalize-space()='Sản phẩm']";
        WebElement mnuProductEle = findWebElementByXpath(mnuProductXpath);
        clickOnElement(mnuProductEle, "Button San pham");

        //search for products Tivi
        String keyword = "Tivi";
        String txtSearch = "//input[@class='ant-input css-16pw25h h-8']";
        WebElement searchInputEle = waitForEleVisible(By.xpath(txtSearch), "Text box Search");
        sendKeysToElement(searchInputEle, keyword, "Search product", true);

        //click on button Search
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
        Assert.assertFalse(searchResultEles.isEmpty(), "No search results found");

        // Check each row contains the keyword "Tivi" in Name or Description
        String[] keywords = {"Tivi", "TV"};
        for (int i = 0; i < searchResultEles.size(); i++) {
            // Get the Name and Description columns
            WebElement searchResultEle = searchResultEles.get(i);
            WebElement tdNameColEle = searchResultEle.findElement(By.xpath(".//td[2]"));
            String tdNameColText = tdNameColEle.getText();
            WebElement tdDescColEle = searchResultEle.findElement(By.xpath(".//td[3]"));
            String tdDescColText = tdDescColEle.getText();

            boolean isMatch = false;
            for (String key : keywords) {
                // Check if either Name or Description contains the keyword
                if (tdNameColText.toLowerCase().contains(key.toLowerCase()) || tdDescColText.toLowerCase().contains(key.toLowerCase())) {
                    isMatch = true;
                    break;
                }
            }
            log.info("Row " + (i + 1) + ": Name: " + tdNameColText + ", Description: " + tdDescColText + " => Match: " + isMatch);
            // Assert that the row contains the keyword "Tivi" in Name or Description
            mSoftAssert.assertTrue(isMatch, "Result return in row " + (i + 1) + "does not contain 'Tivi' in Name or Description");
        }
    }

    /**
     * Wait for element visible
     */
    private WebElement waitForEleVisible(By by, String title) {
        log.info("Wait for element [{}] visible: [{}]", title, by);
        try {
            return mWebDriverWait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Exception e) {
            log.error("Element [{}] not found or timeout: [{}]", title, by, e);
            throw new RuntimeException("Failed to find element " + title + ": " + by, e);
        }
    }

    /**
     * Send keys to element
     */
    private WebElement sendKeysToElement(WebElement element, String text, String title, boolean isClear) {
        if (element == null) {
            log.error("Element [{}] not found [{}]", title, element);
            throw new RuntimeException("Cannot send keys to null element " + title + ": " + element);
        }
        waitForEleClickable(element, title);
        // Clear the text if isClear = true
        if (isClear) {
            element.clear();
        }
        element.sendKeys(text);
        log.info("Send keys to element [{}]: [{}] with text: [{}]", title, element, text);
        return element;
    }

    /**
     * Wait for element clickable
     */
    private WebElement waitForEleClickable(WebElement webElement, String title) {
        log.info("Waiting for element [{}] clickable: [{}]", title, webElement);
        return mWebDriverWait.until(ExpectedConditions.elementToBeClickable(webElement));
    }

    /**
     * Click on element
     */
    private WebElement clickOnElement(WebElement element, String title) {
        if (element == null) {
            log.error("Element [{}} not found: [{}]", title, element);
            throw new RuntimeException("Cannot click on element " + title + ": " + element);
        }
        waitForEleClickable(element, title);
        element.click();
        log.info("Click on element [{}] successful: [{}]", title, element);
        return element;
    }

    /**
     * Assert Not Null
     */
    private WebElement assertNotNullObj(WebElement element, String title) {
        log.info("Assert element [{}] not null: [{}]", title, element);
        mSoftAssert.assertNotNull(element, "Result element not found");
        return element;
    }

    /**
     * Assert Equals
     */
    private void assertEqualsObj(Object actObject, Object expObject, String message) {
        log.info("Verify object: actual {} - expected {} => Result {} ", actObject, expObject, Objects.equals(actObject, expObject));
        mSoftAssert.assertEquals(actObject, expObject, message);
    }

    /**
     * Assert Not Equals
     */
    private void assertNotEqualsObj(Object actObject, Object expObject, String message) {
        log.info("Verify object: actual {} - expected {} => Result {} ", actObject, expObject, Objects.equals(actObject, expObject));
        mSoftAssert.assertNotEquals(actObject, expObject, message);
    }

    /**
     * Assert True
     */
    private void assertTrueObj(boolean isBoolean, Object actObject, Object expObject, String message) {
        log.info("Verify object: actual {} - expected {} => Result {} ", actObject, expObject, Objects.equals(actObject, expObject));
        mSoftAssert.assertTrue(isBoolean, message);
    }

    /**
     * Assert False
     */
    private void assertFalseObj(boolean isFalse, Object actObject, Object expObject, String message) {
        log.info("Verify object: actual {} - expected {} => Result {} ", actObject, expObject, Objects.equals(actObject, expObject));
        mSoftAssert.assertFalse(isFalse, message);
    }

    public String convertDateToString(String inputDate) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Định dạng đầu ra
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Parse và format lại
        LocalDate date = LocalDate.parse(inputDate, inputFormatter);
        return date.format(outputFormatter);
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

    // find list element by XPATH
    public List<WebElement> findElementsByXpath(String xpath) {
        log.info("Finding elements by XPATH: {}", xpath);
        return mWebDriver.findElements(By.xpath(xpath));
    }

    /**
     * Go to Test Website
     */
    private void gotoTestWebsite(Menu parent, Menu subMenu) {
        String url = "https://testek.vn/lab/auto/web-elements/";
        mWebDriver.get(url);

        String XPATH_MENU_FORMAT = "//div[@test-id='%s']";

        // Access: Form > [Student Form]
        WebElement mnuElementEle = mWebDriver.findElement(By.xpath(String.format(XPATH_MENU_FORMAT, parent.getName())));
        mnuElementEle.click();

        WebElement mnuEle = mWebDriver.findElement(By.xpath(String.format(XPATH_MENU_FORMAT, subMenu.getName())));
        mnuEle.click();

        waitForDebug(5000);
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