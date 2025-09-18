package Alerts_And_Drop_Down;

import java.util.Collections;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Al_And_DD {
	public static void main(String[] args) {
		try {
			System.setProperty("Webdriver.chrome.driver",
					"C:\\Users\\Santhiyasan\\eclipse-workspace\\Maven_Sabari\\target\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.navigate().to("https://demo.automationtesting.in/Alerts.html");
			driver.manage().window().maximize();
			Thread.sleep(1000);

			// Simple Alert

			driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]")).click();
			Alert al = driver.switchTo().alert();
			Thread.sleep(1000);
			al.accept();

			// Confirm Alert

			driver.findElement(By.xpath("(//a[@class=\"analystic\"])[2]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]")).click();
			al.dismiss();
			Thread.sleep(1000);

			// Prompt Alert
			driver.findElement(By.xpath("(//a[@class=\"analystic\"])[3]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[@class=\"btn btn-info\"]")).click();
			al.sendKeys("Sabarivasan");
			Thread.sleep(1000);
			String name = al.getText();
			System.out.println(name);
			Thread.sleep(1000);
			al.accept();
			Thread.sleep(1000);

			// Single Drop_Down
			driver.switchTo().newWindow(WindowType.TAB);
			driver.navigate().to("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
			Thread.sleep(1000);

			WebElement dropdown = driver.findElement(By.tagName("select"));
			Select sl = new Select(dropdown);

			Thread.sleep(1000);
			sl.selectByIndex(31);

			Thread.sleep(1000);
			sl.selectByValue("AND");

			Thread.sleep(1000);
			sl.selectByVisibleText("Greece");

			List<WebElement> options = sl.getOptions();

			System.out.println(options.size());

			// Reverse the list
			Collections.reverse(options);

			for (WebElement opt : options) {
				System.out.println(opt.getText());
			}

			boolean multiple = sl.isMultiple();
			System.out.println(multiple);

			// Double Drop_Down
			driver.switchTo().newWindow(WindowType.TAB);
			driver.navigate().to("https://theautomationzone.blogspot.com/2020/07/basic-dropdown.html");
			Thread.sleep(1000);
			WebElement dropdown1 = driver.findElement(By.xpath("//select[@name=\"cars\"]"));
			Select sl1 = new Select(dropdown1);
			sl1.selectByIndex(0);

			sl1.selectByIndex(1);

			sl1.selectByIndex(2);

			sl1.selectByIndex(3);

			List<WebElement> all_selected_option = sl1.getAllSelectedOptions();

			Collections.reverse(all_selected_option);

			for (WebElement all_opt : all_selected_option) {
				System.out.println(all_opt.getText());
			}

			WebElement first_selected_option = sl1.getFirstSelectedOption();
			System.out.println(first_selected_option.getText());

			sl1.deselectByIndex(2);

			sl1.deselectAll();

			Thread.sleep(1000);
			driver.quit();
		} catch (Exception e) {

		}
	}
}
