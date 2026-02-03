package com.testek.study.lesson06.exercise;

import com.testek.study.common.Menu;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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
public class YourSolutionTest {
    // The driver for interacting with the webpage
    private WebDriver webDriver;

    /**
     * Method will be executed before each class, configure Chrome Driver and initialize
     */
    @BeforeClass
    public void beforeClass() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--max-window-size");
        chromeOptions.addArguments("--remote-allow-origins=*");
        webDriver = new ChromeDriver(chromeOptions);
    }

    /**
     * Method will be executed after each class, will close all running chrome sessions - Debug Mode
     **/
    @AfterClass
    public void afterClass() {
        if (Objects.nonNull(webDriver)) webDriver.quit();
    }

    /**
     * URL: <a href="https://testek.vn/lab/auto/web-elements">...</a>
     * Access to Elements navigation
     */
    @Test(description = "Student Form Interaction")
    public void testStudentFormInteraction() {
        gotoTestWebsite();

        // Define the locator format
        String XPATH_H3_TITLE_FORM = "//h3[@id = '%s']";


        // Find elements & interact
        // Browser Windows lbl
        String lblBrowserWindowsTitleXPath = String.format(XPATH_H3_TITLE_FORM, "browser-windows-title");
        webDriver.findElement(By.xpath(lblBrowserWindowsTitleXPath));

        // Form đăng ký sinh viên lbl

        //First Name lbl

        //First Name txt

        //Last Name lbl

        //Last Name txt

        //Email lbl

        //Email txt

        //Gender lbl

        //Male RDO

        //Female RDO

        //select Male RRO

        //Mobile lbl

        //Mobile txt

        //Date of Birth lbl

        //Date of Birth input

        //Subjects lbl

        //Subjects txt

        //Hobbies lbl

        //Reading CHK

        //Sports CHK

        //Music CHK

        //Address lbl

        //Address txt

        //submit btn

        // Create a wait driver
        WebDriverWait webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        // Wait for your element to ready click
        // webDriverWait.until(ExpectedConditions.elementToBeClickable(btnSubmitEle));
        // btnSubmitEle.click();
        waitForDebug(2000);

        //clear btn

        // Wait for your element to ready click
        // webDriverWait.until(ExpectedConditions.elementToBeClickable(btnClearFormEle));
        // btnClearFormEle.click();

        waitForDebug(5000);
    }

    @Test(description = "Buttons Interaction")
    public void testButtonsInteraction() {
        gotoTestWebsite(Menu.ELEMENTS, Menu.BUTTONS);

        String XPATH_BUTTON_FORM = "//button[@test-id = '%s']";

        //Buttons Block
        //button-click-me
        String btnClickMeXPath = String.format(XPATH_BUTTON_FORM, "button-click-me");
        WebElement btnClickMeEle = webDriver.findElement(By.xpath(btnClickMeXPath));
        btnClickMeEle.click();

        //Alert popup handle

        //Button-confirm-me

        //Alert popup handle

        //Button-prompt-me

        //Alert popup handle

        //Buttons with Different Actions(Click, Right - Click, Double - Click):
        //Hãy nhấn vào một nút để kiểm tra sự kiện.

        //button1

        //button2

        //button3

        waitForDebug(5000);
    }

    @Test(description = "Radio Button Interaction")
    public void testRadioButtonInteraction() {
        gotoTestWebsite(Menu.ELEMENTS, Menu.RADIO_BUTTON);

        String XPATH_RDO_LBL_FORM = "//label[@test-id = '%s']";

        //radio result
        WebElement lblRadioResultEle = webDriver.findElement(By.cssSelector("div[test-id='radio-result']"));

        //RDO Do you like the site?
        //select Yes
        String lblRDOYesXPath = String.format(XPATH_RDO_LBL_FORM, "radio-label-yes");
        WebElement lblRDOYesEle = webDriver.findElement(By.xpath(lblRDOYesXPath));
        lblRDOYesEle.click();
        System.out.println(lblRadioResultEle.getText());
        waitForDebug(2000);

        //select Impressive

        //select No

    }

    /**
     * Go to Test Website
     */
    private void gotoTestWebsite() {
        String url = "https://testek.vn/lab/auto/web-elements/";
        webDriver.get(url);

        String XPATH_MENU_FORMAT = "//div[@test-id='%s']";

        // Access: Form > [Student Form]
        WebElement mnuElementEle = webDriver.findElement(By.xpath(String.format(XPATH_MENU_FORMAT, Menu.FORM.getName())));
        mnuElementEle.click();

        WebElement mnuEle = webDriver.findElement(By.xpath(String.format(XPATH_MENU_FORMAT, Menu.STUDENT_FORM.getName())));
        mnuEle.click();

        waitForDebug(5000);
    }

    /**
     * Go to Test Website by menu -> subMenu
     */
    private void gotoTestWebsite(Menu parent, Menu subMenu) {
        String url = "https://testek.vn/lab/auto/web-elements/";
        webDriver.get(url);

        String XPATH_MENU_FORMAT = "//div[@test-id='%s']";

        // Access: Form > [Student Form]
        WebElement mnuElementEle = webDriver.findElement(By.xpath(String.format(XPATH_MENU_FORMAT, parent.getName())));
        mnuElementEle.click();

        WebElement mnuEle = webDriver.findElement(By.xpath(String.format(XPATH_MENU_FORMAT, subMenu.getName())));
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