
package com.assignment;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

public class Junit_Webdriver {

    WebDriver driver;

    @Before
    public void setUp() {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void verifyGoogleTitle() {
        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println("Page Title is: " + title);

        // Assertion
        assertTrue(title.contains("Google"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
