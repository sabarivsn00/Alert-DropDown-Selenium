package Actions;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionMethods {
	public static void main(String[] args) {
		try {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Santhiyasan\\eclipse-workspace\\Maven_Sabari\\target\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);

			driver.navigate().to("https://www.ilovepdf.com/");
			Thread.sleep(2000);

			WebElement allpdftool = driver.findElement(By.xpath("//span[text()='All PDF tools']"));
			Actions action = new Actions(driver);
			action.moveToElement(allpdftool).perform();
//			driver.navigate().back();
			Thread.sleep(2000);

			WebElement login = driver.findElement(By.xpath("(//a[@data-rel=\"user-action\"])[1]"));
			action.click(login).build().perform();

			WebElement username = driver.findElement(By.xpath("//input[@type=\"text\"]"));
			action.sendKeys(username, "Sabarivasan").build().perform();
			Thread.sleep(2000);
			action.doubleClick(username).build().perform();
			Thread.sleep(2000);
			// action.contextClick(username).build().perform();

			Robot cutpaste = new Robot();

			cutpaste.keyPress(KeyEvent.VK_CONTROL);
			cutpaste.keyPress(KeyEvent.VK_X);
			cutpaste.keyRelease(KeyEvent.VK_CONTROL);
			cutpaste.keyRelease(KeyEvent.VK_X);
			Thread.sleep(2000);

			cutpaste.keyPress(KeyEvent.VK_TAB);
			cutpaste.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(2000);

			cutpaste.keyPress(KeyEvent.VK_CONTROL);
			cutpaste.keyPress(KeyEvent.VK_V);
			cutpaste.keyRelease(KeyEvent.VK_CONTROL);
			cutpaste.keyRelease(KeyEvent.VK_V);
			Thread.sleep(2000);

			driver.switchTo().newWindow(WindowType.TAB);
			driver.navigate().to("https://www.demo.guru99.com/test/drag_drop.html");
			WebElement dragbank = driver.findElement(By.xpath("//a[text()= ' BANK ']"));
			WebElement dropdebitAcc = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
			action.dragAndDrop(dragbank, dropdebitAcc).build().perform();
			Thread.sleep(2000);

			WebElement drag5000 = driver.findElement(By.xpath("(//a[@class='button button-orange'])[2]"));
			WebElement dropdebitAmt = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])"));
			action.dragAndDrop(drag5000, dropdebitAmt).build().perform();
			Thread.sleep(2000);

			WebElement dragSale = driver.findElement(By.xpath("(//a[@class='button button-orange'])[6]"));
			WebElement dropCreditAcc = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])"));
			action.dragAndDrop(dragSale, dropCreditAcc).build().perform();
			Thread.sleep(2000);

			WebElement drag_5000 = driver.findElement(By.xpath("(//a[@class='button button-orange'])[4]"));
			WebElement dropCreditAmt = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])"));
			action.dragAndDrop(drag_5000, dropCreditAmt).build().perform();
			Thread.sleep(2000);

			TakesScreenshot screenshot = (TakesScreenshot) driver;
			File tempmemory = screenshot.getScreenshotAs(OutputType.FILE);
			File permanentmemory = new File(
					"C:\\Users\\Santhiyasan\\eclipse-workspace\\Maven_Sabari\\target\\Action_Task.jpeg");
			FileUtils.copyFile(tempmemory, permanentmemory);

			Thread.sleep(3000);
			driver.quit();
		} catch (Exception e) {
		}
	}

}
