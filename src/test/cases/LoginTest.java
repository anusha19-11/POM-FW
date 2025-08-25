package test.cases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import obj.repository.OHRMDashboardPg;
import obj.repository.OHRMHomePg;

public class LoginTest {

	public static void main(String[] args) throws InterruptedException {
		// To Initialize Browser
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		// To initialize "object.repository" package classes
		OHRMHomePg ohp = PageFactory.initElements(driver, OHRMHomePg.class);
		OHRMDashboardPg odp = PageFactory.initElements(driver, OHRMDashboardPg.class);

		// To perform login operation
		ohp.setUid("Admin");
		ohp.setPwd("admin123");
		ohp.clickBtn();

		Thread.sleep(5000);

		// to verify login successful or not
		if (odp.dashboardDisplayed()) {
			System.out.println("Successful login operation");
		} else {
			System.out.println("Unsuccessful login operation");
		}

	}

}
