package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelenumWebDeiver {

	public static void main(String[] args) {
		try {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Santhiyasan\\eclipse-workspace\\Maven_Sabari\\target\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.instagram.com/");// web driver method to get web page

			Thread.sleep(3000);
			driver.navigate().refresh();

			Thread.sleep(3000);
			driver.manage().window().minimize();

			Thread.sleep(3000);
			driver.manage().window().maximize();

			String FindURL = driver.getCurrentUrl();
			System.out.println(FindURL);

			Thread.sleep(3000);
			driver.switchTo().newWindow(WindowType.TAB);// open an other new browser window

			Thread.sleep(3000);
			driver.navigate().to("https://mail.google.com//mail//u//0//#inbox");// other method to run web page

			Thread.sleep(3000);
			driver.navigate().back();

			Thread.sleep(3000);
			driver.navigate().forward();

			String FindURL1 = driver.getCurrentUrl();
			System.out.println(FindURL1);

			String WebSite = "https://www.facebook.com/";

			Thread.sleep(3000);
			driver.switchTo().newWindow(WindowType.TAB);

			Thread.sleep(3000);
			driver.get(WebSite);

			String webTitle = driver.getTitle();
			System.out.println(webTitle);

			String SiteSource = driver.getPageSource();
			System.out.println(SiteSource);

			if (WebSite.equals(FindURL1)) {
				System.out.println("Site Match");
			} else {
				System.out.println("Not Match");
			}

			Thread.sleep(3000);
			driver.close();

			Thread.sleep(3000);
			driver.quit();

		} catch (Exception e) {
		}
	}

}
