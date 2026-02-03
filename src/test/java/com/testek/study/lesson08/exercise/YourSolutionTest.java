package com.testek.study.lesson08.exercise;

import com.testek.study.common.Menu;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static java.lang.Thread.sleep;

@Getter
@Setter
public class YourSolutionTest {
    // The driver for interacting with the webpage
    private WebDriver mWebDriver;
    private Actions actions;

    /**
     * Method will be executed before each class, configure Chrome Driver and initialize
     */
    @BeforeClass
    public void beforeClass() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--max-window-size");
        chromeOptions.addArguments("--remote-allow-origins=*");
        mWebDriver = new ChromeDriver(chromeOptions);
        actions = new Actions(mWebDriver);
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
        gotoTestWebsite(Menu.FORM, Menu.STUDENT_FORM);

        // Handle your code here
        String FORM_RADIO_TEST_ID_XPATH = "//input[@test-id = 'input-%s']/ancestor::label";

        // Input First Name

        // Input Last Name

        // Input email

        // Select Male radio button

        // Select Female radio button

        // Input mobile

        // Input Dob

        // Input Subject

        // Check all hobbies

        // Input Address

        // Click Submit button

        // Check info from Output info textbox

        // Click Clear button

        // Check info from Output info textbox after clearing
        System.out.println("Info after clearing: ");

    }

    @Test(description = "Login > Dashboard > Sản phẩm")
    public void testSearchProducts() {
        String url = "https://testek.vn/lab/auto/login";
        mWebDriver.get(url);
        waitForDebug(3000);

        // Login credentials
        String username = "admin_com_role";
        String password = "aA12345678@";

        // Login input
        // Username input

        // Password input

        // Click login button

        waitForDebug(5000);

        //Access menu > product

        waitForDebug(2000);

        //Input keyword: Tivi

        //Click button search

        waitForDebug(3000);
    }

    @Test(description = "Element Interaction: Click, Double Click, Right Click")
    public void testClick() {
        gotoTestWebsite(Menu.WIDGETS, Menu.ACCORDION);

        // Handle your code here

        for (int i = 1; i <= 3; i++) {
            // Click to open

            waitForDebug(2000);

            // Get the content

            //Double-click

            waitForDebug(2000);
        }
    }

    @Test(description = "Element Interaction: Hover")
    public void testHover() {
        gotoTestWebsite(Menu.WIDGETS, Menu.MENU);

        // Define list menu element
        String mnuLstXPath = "//a[starts-with(@test-id,'menu')]";
        List<WebElement> mnuEleList = mWebDriver.findElements(By.xpath(mnuLstXPath));

    }

    /**
     * Go to Test Website
     */
    private void gotoTestWebsite(Menu parent, Menu subMenu) {
        String url = "https://testek.vn/lab/auto/web-elements/";
        mWebDriver.get(url);

        String XPATH_MENU_FORMAT = "//div[@test-id='%s']";

        // Access: Form > [Student Form]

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