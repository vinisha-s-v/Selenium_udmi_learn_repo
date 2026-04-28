package SelenuimStart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelenIntro {

	public static void main(String[] args) {
		// invoke browsers
		//no need add manually selenium mamager will manage this if we need add we first download it and use line like this
		
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\vinis\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//		
//		WebDriver driver = new ChromeDriver();

//		System.setProperty("webdriver.gecko.driver", "C:\Users\vinis\OneDrive\Documents\Drivers\geckodriver-v0.36.0-win64\\geckodriver.exe");
//		WebDriver driver =new FirefoxDriver();
		
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\vinis\\OneDrive\\Documents\\Drivers\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.google.com");
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//driver.close();
		driver.quit();

	}

}
