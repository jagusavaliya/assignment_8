
package com.assignment;
import static com.webdriver.DriverSetup.driver;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import io.github.bonigarcia.wdm.WebDriverManager;

	public class Webdriver {

	    public static void main(String[] args) {

	        // Setup ChromeDriver automatically
	        WebDriverManager.chromedriver().setup();

	        // Launch Chrome
	        WebDriver driver = new ChromeDriver();

	        // Maximize window
	        driver.manage().window().maximize();

	        // Open website
	        driver.get("https://www.google.com");

	        // Print title
	        System.out.println("Page Title: " + driver.getTitle());

	        // Close browser
	        driver.quit();
	    }
	}

}
