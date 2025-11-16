package com.testek.study.lesson09.exercise;

import com.testek.study.common.Menu;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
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
import java.util.Objects;

import static java.lang.Thread.sleep;

@Getter
@Setter
@Slf4j
public class SolutionTest {
    // The driver for interacting with the webpage
    private WebDriver mWebDriver;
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
        sendKeysToElement(txtFirstNameEle, firstName, true);

        // Input Last Name
        String txtLastNameId = "lastName";
        WebElement txtLastNameEle = findWebElementById(txtLastNameId);
        sendKeysToElement(txtLastNameEle, lastName, true);

        // Input email
        String txtEmailXPath = "//input[@test-id = 'input-email']";
        WebElement txtEmailEle = findWebElementByXpath(txtEmailXPath);
        sendKeysToElement(txtEmailEle, email, true);

        // Select Female radio button
        String rdoFemaleXPath = String.format(FORM_RADIO_TEST_ID_XPATH, sex);
        WebElement rdoFemaleEle = findWebElementByXpath(rdoFemaleXPath);
        mActions.click(rdoFemaleEle).perform();

        // Input mobile
        String txtMobileId = "mobile";
        WebElement txtMobileEle = findWebElementById(txtMobileId);
        sendKeysToElement(txtMobileEle, phoneNumber, true);

        // Input Dob
        String txtDobId = "dob";
        WebElement txtDobEle = findWebElementById(txtDobId);
        sendKeysToElement(txtDobEle, dob, true);

        // Input Subject
        String txtSubjectId = "subjects";
        WebElement txtSubjectEle = findWebElementById(txtSubjectId);
        sendKeysToElement(txtSubjectEle, subjects, true);

        // Check Music hobbies
        String chkMusicXPath = String.format(FORM_CHECKBOX_VALUE_XPATH, hobbies);
        WebElement chkMusicEle = findWebElementByXpath(chkMusicXPath);
        if (!chkMusicEle.isSelected()) {
            mActions.click(chkMusicEle).perform();
        }

        // Input Address
        String txtAddressXPath = "//textarea[@test-id ='textarea-address']";
        WebElement txtAddressEle = findWebElementByXpath(txtAddressXPath);
        sendKeysToElement(txtAddressEle, address, true);

        // Click Submit button
        String btnSubmitId = "submit-button";
        WebElement btnSubmitEle = findWebElementById(btnSubmitId);
        mActions.click(btnSubmitEle).perform();

        // Get the value of outputTextStudent
        String txtAreaOutputTextXPath = String.format(XPATH_TXT_AREA_FORM, "outputTextStudent");
        WebElement txtAreaOutputTextEle = findWebElementByXpath(txtAreaOutputTextXPath);
        System.out.println(txtAreaOutputTextEle.getAttribute("value"));

        //clear btn
        String btnClearFormXPath = String.format(XPATH_BUTTON_FORM, "reset-button");
        WebElement btnClearFormEle = findWebElementByXpath(btnClearFormXPath);
        clickOnElement(btnClearFormEle);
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

    /**
     * Wait for element clickable
     */
    private WebElement waitForElementClickable(WebElement element) {
        log.info("Waiting for element clickable: {}", element);
        return mWebDriverWait.until(ExpectedConditions.elementToBeClickable(element));
    }


    /**
     * Send keys to element
     */
    private void sendKeysToElement(WebElement element, String text, boolean isClear) {
        log.info("Send keys to element: {}", element);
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


    /**
     * Click on element
     */
    private void clickOnElement(WebElement element) {
        log.info("Click on element: {}", element);
        if (element == null) {
            log.error("Element not found: {}", element);
            return;
        }
        waitForElementClickable(element);
        element.click();
        // Can add JS click if needed
        log.info("Clicked on element: {}", element);
    }

    public WebElement findWebElementById(String id) {
        return mWebDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
    }

    public WebElement findWebElementByXpath(String xpath) {
        return mWebDriverWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }
}