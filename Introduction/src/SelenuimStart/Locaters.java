package SelenuimStart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locaters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
//		System.setProperty("webdriver.chrome.driver",
//				"C:\\Users\\vinis\\OneDrive\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
	
  		WebDriver driver = new ChromeDriver();
  		driver.get("https://rahulshettyacademy.com/locatorspractice/");
  		driver.findElement(By.id("inputUsername")).sendKeys("Vinisha");
  		driver.findElement(By.name("inputPassword")).sendKeys("Ha");
  		driver.findElement(By.className("signInBtn")).click();
  		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
  		

	}

}
