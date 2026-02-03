package com.testek.study.lesson05.exercise;

import com.testek.study.common.Menu;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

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


    @Test(description = "Find element with CSS")
    public void findBasicLocatorWithCSS() {
        gotoTestWebsite();

        //Locate the title "Form đăng ký sinh viên"
        String lblTitleContainsCss = "[id*='registration']";
        webDriver.findElement(By.cssSelector(lblTitleContainsCss));
        String lblTitleIdCss = "#student-registration-title";
        webDriver.findElement(By.cssSelector(lblTitleIdCss));

        //Locate the title First Name

        //Locate the title Last Name

        //Locate the title Email

        //Locate the title Mobile

        //Locate the title Subject

        //Locate the title DOB

        //Locate the radio button gender

        //Locate the checkbox Hobbies

        //Locate the textarea Address

        //Locate the button submit

        //Locate the button clear

        //Locate the textarea Thông tin bạn đã nhập

    }

    @Test(description = "Find element with XPath")
    public void findBasicLocatorWithXPath() {
        gotoTestWebsite();

        //Locate the title: "Form đăng ký sinh viên"
        String lblTitleContainsXpath = "//h3[contains(@id,'registration')]";
        webDriver.findElement(By.xpath(lblTitleContainsXpath));
        String lblTitleStartsWithXpath = "//h3[starts-with(@test-id,'textbox-form-t')]";
        webDriver.findElement(By.xpath(lblTitleStartsWithXpath));

        //Locate the textbox First Name

        //Locate the textbox Last Name

        //Locate the textbox Email

        //Locate the textbox Mobile

        //Locate the textbox Subject

        //Locate the textbox DOB

        //Locate the radio button GENDER

        //Locate the checkbox Hobbies

        //Locate the textarea Address

        //Locate the button submit

        //Locate the textarea Thông tin bạn đã nhập
    }

    /**
     * URL: <a href="https://testek.vn/lab/auto/web-elements">...</a>
     * Access to Elements navigation
     */
    @Test(description = "Dynamic Locator Test")
    public void testDynamicLocator() {
        // Define the locator format then apply to elements
        gotoTestWebsite();

        // Define the locator format then apply to elements
        String XPATH_TITLE_TEST_ID_FORMAT = "//h3[@test-id = '%s']";

        // Locate elements using dynamic XPath
        // Locate the title: "Browser Windows"
        String lblBrowserWindowsTitleDynamicXpath = String.format(XPATH_TITLE_TEST_ID_FORMAT,"browser-windows-title");
        webDriver.findElement(By.xpath(lblBrowserWindowsTitleDynamicXpath));

        // Locate the title: "Student Registration Form"

        // Locate the title: "First Name:"

        // Locate the title: "Last Name:"

        // Locate the title: "Email:"

        // Locate the title: "Gender:"

        // Locate the title: "Mobile:"

        // Locate the title: "Date of Birth:"

        // Locate the title: "Subjects:"

        // Locate the title: "Hobbies:"

        // Locate the title: "Address:"

        // Locate the textbox: "Submit"

        // Locate the textbox: "Last Name"

        // Locate the textbox: "Email"

        // Locate the textbox: "Mobile"

        // Locate the textbox: "Date of Birth"

        // Locate the textbox: "Subjects"

        // Locate the textarea: "Address"

        // Locate the checkbox: "Hobbies"

        // Locate the radio button: "Gender"

        // Locate the button: "Submit"

        // Locate the button: "Clear"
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