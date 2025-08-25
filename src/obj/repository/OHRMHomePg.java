package obj.repository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OHRMHomePg {
	//To assign element locator values
			@FindBy(name="username")
			WebElement userNameObj;
			
			@FindBy(name="password")
			WebElement pwdObj;
			
			@FindBy(xpath="//button[@type='submit']")
			WebElement loginObj;
			
			//Methods to perform operations on WebElement

			public void setUid(String uid) {
				userNameObj.sendKeys(uid);
			}
			
			public void setPwd(String pwd) {
				pwdObj.sendKeys(pwd);
			}
			
			public void clickBtn() {
				loginObj.click();
			}
	}


