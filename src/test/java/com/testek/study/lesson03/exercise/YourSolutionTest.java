package com.testek.study.lesson03.exercise;

import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Objects;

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
        webDriver.manage().window().maximize(); // Set the window size to maximum
    }

    /**
     * Method will be executed after each class, will close all running chrome sessions - Debug Mode
     **/
    @AfterClass
    public void afterClass() {
        if (Objects.nonNull(webDriver)) webDriver.quit();
    }



    /**
     * Description:
     * This method demonstrates how to locate various elements on a webpage using CSS selectors.
     * It navigates to the test website and uses different CSS selector strategies such as `contains`, `starts-with`, etc.
     **/
    @Test(description = "Find element with CSS")
    public void findAdvanceLocatorWithCSS() {
        // Navigate to the test website
        gotoTestWebsite();

        // Locate the text: “TESTEK - KIỂM THỬ THỰC CHIẾN”
        String lblTitleCSSWithContains = "[test-id*='me-title']"; // CSS selector using `contains`
        webDriver.findElement(By.cssSelector(lblTitleCSSWithContains));
        String lblTitleCSSWithStarts = "[test-id^='about-me-t']"; // CSS selector using `starts-with`
        webDriver.findElement(By.cssSelector(lblTitleCSSWithStarts));

        // Locate the text: "Đào tạo API Testing, Performance Testing, Automation Testing"

        // Locate the link: Website

        // Locate the link: Discord

        // Locate the link: Facebook

        // Locate the text: Hotline

        // Locate the text: Các hệ thống Testek cung cấp

        // Locate the link text: API System

        // Locate the link text: Automation Web

        // Locate the link text: Web Element

        // Locate the text: ACCOUNT

        // Locate the text: Admin_com_role

        // Locate the text: user_com_role

        // Locate the text: guest_com_role

        // Locate the text: Password: aA12345678@

        // Locate the text: Database: Updating...

        // Locate the text: HỆ THỐNG CÁC WEB ELEMENTS CƠ BẢN

        // Locate the QR code image

    }


    @Test(description = "Find element with XPath")
    /*
     * Description:
     * This method demonstrates how to locate various elements on a webpage using XPath selectors.
     * It navigates to the test website and uses different XPath selector strategies such as `contains`, `starts-with`, etc.
     */
    public void findAdvanceLocatorWithXPath() {
        gotoTestWebsite();

        // Locate the text: “TESTEK - KIỂM THỬ THỰC CHIẾN”
        String lblTitleXPathWithContains = "//h2[contains(@test-id,'about-me')]";
        webDriver.findElement(By.xpath(lblTitleXPathWithContains));
        String lblTitleXPathWithStarts = "//h2[starts-with(@test-id,'about-')]";
        webDriver.findElement(By.xpath(lblTitleXPathWithStarts));
        String lblTitleXPathWithNormalize = "//b[normalize-space()='TESTEK - KIỂM THỬ THỰC CHIẾN']";
        webDriver.findElement(By.xpath(lblTitleXPathWithNormalize));
        String lblTitleXPathWithAncestor = "//b[normalize-space()='TESTEK - KIỂM THỬ THỰC CHIẾN']/ancestor::h2";
        webDriver.findElement(By.xpath(lblTitleXPathWithAncestor));
        String lblTitleXPathWithPrecedingSibling = "//h4[starts-with(@test-id,'about-me-web')]/preceding-sibling::h2/b";
        webDriver.findElement(By.xpath(lblTitleXPathWithPrecedingSibling));
        String lblTitleXPathWithDescendant = "//div[@test-id='content-root']/descendant::h2";
        webDriver.findElement(By.xpath(lblTitleXPathWithDescendant));
        String lblTitleXPathWithFollowingSibling = "//div[@test-id='sidebar-root']/following-sibling::div/descendant::h2";
        webDriver.findElement(By.xpath(lblTitleXPathWithFollowingSibling));
        String lblTitleXPathWithPreceding = "//h4[@test-id='about-me-web-elements']/preceding::h2";
        webDriver.findElement(By.xpath(lblTitleXPathWithPreceding));
        String lblTitleXPathWithFollowing = "//div[@test-id='sidebar-root']/following::div[@test-id='content-root']";
        webDriver.findElement(By.xpath(lblTitleXPathWithFollowing));
        String lblTitleXPathWithParent = "//b/parent::h2[@test-id='about-me-title']";
        webDriver.findElement(By.xpath(lblTitleXPathWithParent));
        String lblTitleXPathWithChild = "//div[@id='about-me']/child::h2";
        webDriver.findElement(By.xpath(lblTitleXPathWithChild));

        // Locate the text: "Đào tạo API Testing, Performance Testing, Automation Testing"

        // Locate the link: Website

        // Locate the link: Discord

        // Locate the Facebook section

        // Locate the text: Hotline

        // Locate the text: Các hệ thống Testek cung cấp

        // Locate the link text: API System

        // Locate the link text: Automation Web:

        // Locate the link text: Web Element

        // Locate the text: ACCOUNT

        // Locate the text: Admin_com_role

        // Locate the text: user_com_role

        // Locate the text: guest_com_role

        // Locate the text: Password: aA12345678@

        // Locate the text: Database: Updating...

        // Locate the text: HỆ THỐNG CÁC WEB ELEMENTS CƠ BẢN

        // Locate the QR code image
    }

    /**
     * Go to Test Website
     */
    private void gotoTestWebsite() {
        String url = "https://testek.vn/lab/auto/web-elements/";
        webDriver.get(url);
    }
}