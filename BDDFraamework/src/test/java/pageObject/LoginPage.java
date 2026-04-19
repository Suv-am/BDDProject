package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id='user-name']")
	private WebElement user_name;
	@FindBy(xpath="//*[@id='password']")
	private WebElement password;
	@FindBy(xpath="//*[@id='login-button']")
	private WebElement loginbtn;
	
	public LoginPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void usernameEntry(String uname) throws InterruptedException {
		user_name.sendKeys(uname);
		Thread.sleep(2000);
	}
	public void passwordEntry(String pwd) throws InterruptedException {
		password.sendKeys(pwd);
		Thread.sleep(2000);
	}
	public void loginAction() {
		loginbtn.click();
	}

}
