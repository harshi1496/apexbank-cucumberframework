package project.ApexGlobal.StepDefinitions;

import java.time.Duration;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import project.ApexGlobal.Pages.DashboardPage;
import project.ApexGlobal.Pages.LoginPage;
import project.ApexGlobal.Utilities.ConfigReader;
import project.ApexGlobal.Utilities.DriverManager;

public class Login_Steps{	
 
	private LoginPage lp;
    private DashboardPage db;
	
	@Given("the user is on the login Page")
	public void launchURL() {

		DriverManager.getDriver().get(ConfigReader.getURL());		
		DriverManager.getDriver().manage().window().maximize();
		DriverManager.getDriver().manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
		lp = new LoginPage();
	}
	
	@When("the user enters username and password")
    public void enterCredentialsAndLogin() {
        
		
        lp.getUsername().sendKeys(ConfigReader.getUsername());
        lp.getPassword().sendKeys(ConfigReader.getPassword());
        
    }
	
	@When("the user clicks login button")
	public void clickLoginButton() {
	
		lp.getLoginBtn().click();
	}
	
	@Then("the user should be logged in successfully")
	public void verifySuccessfullLogin() {
		db = new DashboardPage();
		db.verifyLoginSuccessfull();
	}
	
	@Then("An error message should be displayed on login page")
	public void verifyLoginFailure() {
		
		lp.verifyErrorMessage();
		
	}
	
	@When("the user enters invalid username and valid password")
	public void enterCredentialsWithInvalidUsername() {

		lp.getUsername().sendKeys(ConfigReader.getInvalidUsername());
		lp.getPassword().sendKeys(ConfigReader.getPassword());
	}
	
	@When("the user enters valid username and invalid password")
	public void enterCredentialsWithInvalidPassword() {

		lp.getUsername().sendKeys(ConfigReader.getUsername());
		lp.getPassword().sendKeys(ConfigReader.getInvalidPassword());
	}
}
