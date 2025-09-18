package Selenium_WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebpageLogin {
	public static void main(String[] args) {
		try {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Santhiyasan\\eclipse-workspace\\Maven_Sabari\\target\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.navigate().to("https://www.instagram.com/");

			Thread.sleep(2000);

			WebElement username = driver.findElement(By.name("username"));
			if (username.isDisplayed()) {
				username.sendKeys("Sabari@gmail.com");
			}
			String attributename = username.getAttribute("name");
			System.out.println(attributename);

			Thread.sleep(2000);

			WebElement pass = driver.findElement(By.name("password"));
			pass.sendKeys("Sabai@123");
			String attributevalue = username.getAttribute("value");
			System.out.println(attributevalue);

			Thread.sleep(2000);

			WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
			login.click();

			Thread.sleep(2000);

			List<WebElement> links = driver.findElements(By.tagName("a"));
			for (WebElement X : links) {
				System.out.println(X.getText());
			}

			Thread.sleep(2000);

			WebElement forgotPass = driver.findElement(By.xpath("//a[contains(@href,'/accounts/password')]"));
			forgotPass.click();

			Thread.sleep(2000);
			driver.navigate().back();

			WebElement loginWithFB = driver.findElement(By.xpath("//span[contains(text(),'Facebook')]"));
			loginWithFB.click();

			Thread.sleep(2000);
			driver.navigate().back();

			Thread.sleep(2000);
			driver.quit();

		} catch (Exception e) {
		}
	}
}
