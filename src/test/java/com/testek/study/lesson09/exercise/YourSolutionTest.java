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
public class YourSolutionTest {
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
        //go to test website
        gotoTestWebsite(Menu.FORM, Menu.STUDENT_FORM);

        // Handle your code here
        final String FORM_RADIO_TEST_ID_XPATH = "//input[@test-id = 'input-%s']/ancestor::label";

        // Input First Name

        // Input Last Name

        // Input email

        // Select Female radio button

        // Input mobile

        // Input Dob

        // Input Subject

        // Check Music hobbies

        // Input Address

        // Click Submit button

        // Get the value of outputTextStudent

        //clear btn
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