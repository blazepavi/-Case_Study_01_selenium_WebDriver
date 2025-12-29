package com.web_browsers;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Luanch_Web_Browsers {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium_Complete_Programmes\\Case_Study_01_selenium_webdriver\\Chrome_Browser_Folder\\chromedriver-win64\\chromedriver.exe");
		System.setProperty("webdriver.edge.driver", "C:\\Selenium_Complete_Programmes\\Case_Study_01_selenium_webdriver\\Chrome_Browser_Folder\\edgedriver_win64\\msedgedriver.exe");
		System.setProperty("webdriver.gecko.driver", "C:\\Selenium_Complete_Programmes\\Case_Study_01_selenium_webdriver\\Chrome_Browser_Folder\\geckodriver-v0.36.0-win64\\geckodriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		EdgeDriver driver1 = new EdgeDriver();
		FirefoxDriver driver2 = new FirefoxDriver();
		
		driver.get("https://www.hbo.com/");
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.get("https://demo.opencart.com/");
		driver.get("https://www.freecrm.com/");
		driver.get("https://www.demoblaze.com/index.html");
		
		driver1.get("https://www.hbo.com/");
		driver1.get("https://opensource-demo.orangehrmlive.com/");
		driver1.get("https://demo.opencart.com/");
		driver1.get("https://www.freecrm.com/");
		driver1.get("https://www.demoblaze.com/index.html");
		
		driver2.get("https://www.hbo.com/");
		driver2.get("https://opensource-demo.orangehrmlive.com/");
		driver2.get("https://demo.opencart.com/");
		driver2.get("https://www.freecrm.com/");
		driver2.get("https://www.demoblaze.com/index.html");

	}

}
