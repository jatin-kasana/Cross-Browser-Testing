package com.MultipleBrowserParallel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import org.testng.annotations.Parameters;



public class MultipleBrowserParallel {
	WebDriver driver;
	String Baseurl = "https://www.nocommerce.com/en";
	
	@Parameters({"browser"})
	@BeforeTest
	public void setUp(String browser) {
		if (browser.equalsIgnoreCase("Chrome") || browser.equalsIgnoreCase("GC")
				|| browser.equalsIgnoreCase("Google Chrome")) {
			System.setProperty("webdriver.chrome.driver", ".\\Chrome Web Drivers\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("FF") || browser.equalsIgnoreCase("Firefox")
				|| browser.equalsIgnoreCase("Mozila")) {
			System.setProperty("webdriver.gecko.driver", "C:\\Selenium-Programs\\Cross Browser Testing\\Firefox Web Drivers\\geckodriver.exe");
			//com.Utilities
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("Edge") || browser.equalsIgnoreCase("EG")
				|| browser.equalsIgnoreCase("Microsoft Edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\Selenium-Programs\\Cross Browser Testing\\Edge Web Drivers\\msedgedriver.exe");
			driver = new EdgeDriver();
		} 
	}
	@Test
	public void BrowserTest() throws Exception{
		driver.get(Baseurl);
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	
	@AfterTest
	public static void teardown(WebDriver driver) {
		driver.quit();
	}
	
}
