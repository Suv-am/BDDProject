package StepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.apache.poi.ss.formula.functions.Column;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.LoginPage;


public class LoginStepsDefinition {
	static WebDriver driver;
	LoginPage loginpage;
	@Given("User is on home page")
	public void user_is_on_home_page() {
	    driver = new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://www.saucedemo.com/");
	}

//	@When("User enters valid username and credentials")
//	public void user_enters_valid_username_and_credentials() {
//	    driver.findElement(By.id("user-name")).sendKeys("standard_user");
//	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
//	}
	
	@When("User enters valid {string} and {string}")
	public void user_enters_valid_and(String uname, String password) throws InterruptedException {
		loginpage = new LoginPage(driver);
	    loginpage.usernameEntry(uname);
	    loginpage.passwordEntry(password);
	}

	@And("User clicks on login button")
	public void user_clicks_on_login_button() {
	    loginpage.loginAction();
	}

	@Then("User is navigated to inventory page")
	public void user_is_navigated_to_inventory_page() throws InterruptedException {
	    String actualurl = driver.getCurrentUrl();
	    Thread.sleep(2000);
	    Assert.assertTrue(actualurl.contains("inventory.html"),"URL doesn't match");
	    System.out.println("User has successfully logged in");
	}
	

@When("User finds lowest price item")
public void user_finds_lowest_price_item() throws IOException {
    FileInputStream ip = new FileInputStream("src/test/resources/excels/Book1.xlsx");
    Workbook workbook = new XSSFWorkbook(ip);
    
    Sheet sheet = workbook.getSheet("Sheet1");
    
    Row row = sheet.getRow(2);
    Cell cell = row.getCell(0);
    String value = cell.getStringCellValue();
    System.out.println(value);
    
    workbook.close();
    ip.close();
}

@When("User clicks on add to cart button")
public void user_clicks_on_add_to_cart_button() {
	System.out.println("when");
}

@Then("Cart count increased")
public void cart_count_increased() {
	System.out.println("then");
}

	@And("Close the browser")
	public void close_the_browser() {
	    driver.close();
	}

}
