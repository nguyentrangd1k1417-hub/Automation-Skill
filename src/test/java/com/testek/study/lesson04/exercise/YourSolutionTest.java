package com.testek.study.lesson04.exercise;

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

    /**
     * Description: Find element with CSS
     */
    @Test(description = "Find element with CSS")
    public void findLocatorWithCSSOfTextBox() {
        gotoTestWebsite(Menu.TEXT_BOX);

        // Handle other elements similarly
        //Locate the text: Textbox form title
        String lblTitleContainsCSS = "h3[test-id*='form-title']";
        webDriver.findElement(By.cssSelector(lblTitleContainsCSS));

        String lblTitleStartsWithCSS = "h3[test-id^='textbox-form-tit']";
        webDriver.findElement(By.cssSelector(lblTitleStartsWithCSS));

        //Locate Name label

        //Locate Name textbox

        //Locate Email label

        //Locate Email textbox

        //Locate Phone label

        //Locate Phone textbox

        //Locate Address label

        //Locate Address textbox

        //Locate Button submit

        //Locate Button clear

        //Locate Textbox form output title

        //Locate Output textarea
    }

    /**
     * Description: Find element with XPath
     */
    @Test(description = "Find element with XPath")
    public void findLocatorWithXPathOfTextBox() {
        gotoTestWebsite(Menu.TEXT_BOX);

        //Locate Textbox form title
        String lblTextboxFormTitleContainsXPath = "//h3[contains(@test-id,'form-title')]";
        webDriver.findElement(By.xpath(lblTextboxFormTitleContainsXPath));

        String lblTextboxFormTitleTextXPath = "//h3[text()='Nhập thông tin người dùng:']";
        webDriver.findElement(By.xpath(lblTextboxFormTitleTextXPath));

        //Locate Name label

        //Locate Name textbox

        //Locate Email label

        //Locate Email textbox

        //Locate Phone label

        //Locate Phone textbox

        //Locate Address label

        //Locate Address textbox

        //Locate Submit button

        //Locate Button clear

        //Locate Textbox form output title

        //Locate Output text
    }

    /**
     * Description: Find element with CSS
     */
    @Test(description = "Find element with CSS")
    public void findLocatorWithCSSOfRadioButton() {
        gotoTestWebsite(Menu.RADIO_BUTTON);

        //Locate Radio title
        String lblRadioTitleContainsCSS = "h3[test-id*='radio-title']";
        webDriver.findElement(By.cssSelector(lblRadioTitleContainsCSS));

        String lblRadioTitleStartsWithCSS = "h3[test-id^='radio-t']";
        webDriver.findElement(By.cssSelector(lblRadioTitleStartsWithCSS));

        //Locate Radio button yes

        //Locate Radio Impressive

        //Locate Radio No

    }

    /**
     * Description: Find element with XPath
     */
    @Test(description = "Find element with XPath")
    public void findLocatorWithXPathOfRadioButton() {
        gotoTestWebsite(Menu.RADIO_BUTTON);

        //Locate Rado title
        String lblRadioTitleContainsXPath = "//h3[contains(@test-id,'radio-title')]";
        webDriver.findElement(By.xpath(lblRadioTitleContainsXPath));

        String lblRadioTitleStartsWithXPath = "//h3[starts-with(@test-id,'radio-')]";
        webDriver.findElement(By.xpath(lblRadioTitleStartsWithXPath));

        //Locate Radio button yes

        //Locate Radio button impressive

        //Locate Radio button no
    }

    /**
     * Description: Find element with CSS
     */
    @Test(description = "Find element with CSS")
    public void findLocatorWithCSSOfButtons() {
        gotoTestWebsite(Menu.BUTTONS);

        //Locate Button title
        String lblButtonTitleContainsCSS = "h3[test-id*='buttons-title']";
        webDriver.findElement(By.cssSelector(lblButtonTitleContainsCSS));

        String lblButtonTitleStartsWithCSS = "h3[test-id^='buttons-t']";
        webDriver.findElement(By.cssSelector(lblButtonTitleStartsWithCSS));

        //Locate Button click me

        //Locate Button confirm me

        //Locate Button prompt me

        //Locate Button different actions title

        //Locate Button 1

        //Locate Button 2

        //Locate Button3

        //Locate Result

    }

    /**
     * Description: Find element with XPath
     */
    @Test(description = "Find element with XPath")
    public void findLocatorWithXPathOfButtons() {
        gotoTestWebsite(Menu.BUTTONS);

        //Locate Button title
        String lblButtonTitleDescendantXPath = "//div[@test-id='content-root']/descendant::h3[@test-id='buttons-title']";
        webDriver.findElement(By.xpath(lblButtonTitleDescendantXPath));

        String lblButtonTitleTextXPath = "//h3[text()='Buttons']";
        webDriver.findElement(By.xpath(lblButtonTitleTextXPath));

        String lblButtonTitlePrecedingSiblingXPath = "//button[@test-id='button-click-me']/preceding-sibling::h3";
        webDriver.findElement(By.xpath(lblButtonTitlePrecedingSiblingXPath));

        String lblButtonTitleChildXPath = "//div[@test-id='buttons-section']/child::h3[@test-id='buttons-title']";
        webDriver.findElement(By.xpath(lblButtonTitleChildXPath));

        //Locate Button click me

        //Locate Button confirm me

        //Locate Button Prompt me

        //Locate Buttons different actions title

        //Locate Button 1

        //Locate Button 2

        //Locate Button 3

        //Locate Interaction result

    }


    /**
     * Description:
     */
    @Test(description = "Find element with CSS")
    public void findLocatorWithCSSOfDynamicPro() {
        gotoTestWebsite(Menu.DYNAMIC_PROPERTIES);

        //Locate Dynamic properties title
        String lblDynamicPropertiesTitleContainsCSS = "h3[test-id*='ies-title']";
        webDriver.findElement(By.cssSelector(lblDynamicPropertiesTitleContainsCSS));


        //Locate Change color button


    }

    /**
     * Description:
     */
    @Test(description = "Find element with XPath")
    public void findLocatorWithXPathOfDynamicPro() {
        gotoTestWebsite(Menu.DYNAMIC_PROPERTIES);

        //Locate Dynamic properties title
        String lblDynamicPropertiesTitleStartsWithXPath = "//h3[starts-with(@test-id,'dynamic-pro')]";
        webDriver.findElement(By.xpath(lblDynamicPropertiesTitleStartsWithXPath));


        //Locate Change color button

    }


    /**
     * Go to Test Website
     */
    void gotoTestWebsite(Menu menu) {
        String url = "https://testek.vn/lab/auto/web-elements/";
        webDriver.get(url);

        // Access: Elements > [Menu]
        String mnuElementXPath = "//div[@test-id='menu-elements']";
        WebElement mnuElementEle = webDriver.findElement(By.xpath(mnuElementXPath));
        mnuElementEle.click();

        String mnuXPath = String.format("//div[@test-id='%s']", menu.getName());
        WebElement mnuEle = webDriver.findElement(By.xpath(mnuXPath));
        mnuEle.click();
    }

    /**
     * Find the element with advanced search methods
     */
    @Test
    public void practicesAdvanceXPath(){
        gotoTestWebsite( Menu.FORM, Menu.STUDENT_FORM);

        // Implement your code here
    }

    /**
     * Go to Test Website
     */
    private void gotoTestWebsite(Menu parent, Menu subMenu) {
        String url = "https://testek.vn/lab/auto/web-elements/";
        webDriver.get(url);

        String XPATH_MENU_FORMAT = "//div[@test-id='%s']";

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