package project.ApexGlobal.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import java.time.Duration;
import project.ApexGlobal.Utilities.DriverManager;
import project.ApexGlobal.Utilities.ExtentReportManager;
import project.ApexGlobal.Utilities.Utilities;

public class DashboardPage {

	public WebDriver driver;
	
	@FindBy(id="welcomeGreeting")
	private WebElement welcomeGreet;
	
	@FindBy(id="quickBillPayBtn")
	private WebElement payUtilityBill;
	
	@FindBy(xpath="//div[@class='account-card savings']/div")
	private WebElement savingsAccountTxt;
	
	@FindBy(xpath="//div[@class='account-card savings']/div[2]")
	private WebElement savingsAccountNo;
	
	@FindBy(xpath="//div[@class='account-card savings']/div[4]")
	private WebElement savingsAccountBalance;
	
	@FindBy(xpath="//div[@class='account-card savings']/div[5]//strong")
	private WebElement savingsAccountStatus;
	
	@FindBy(linkText="logoutBtn")
	private WebElement logOut;
	
	@FindBy(id="totalCombinedBalance")
	private WebElement totalBal;
	
	@FindBy(name="toggleBalanceVisibilityButton")
	private WebElement toggleButton;
	
	@FindBy(linkText="Full Statement & Reports")
	private WebElement btnStatementReports;
	
	private static double savingsBal;
	private static double checkingBal;
	private static double fdBal;
	
	
	public DashboardPage() {
		System.out.println("UPDATED DASHBOARD CONSTRUCTOR EXECUTED");
		this.driver = DriverManager.getDriver();
		PageFactory.initElements(driver, this);
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// if(savingsAccountBalance.isDisplayed() && savingsAccountBalance.getText()!=null) {
			
		// 	savingsBal = Double.parseDouble(savingsAccountBalance.getText().replaceAll("[^\\d.]", ""));
		// }
		
	}
	
	public void verifyLoginSuccessfull() {
		System.out.println("Current URL: " + driver.getCurrentUrl());
		System.out.println("Page title: " + driver.getTitle());
		Utilities.waitForVisibilityOfElement(driver, 5, welcomeGreet);
		Assert.assertTrue(welcomeGreet.getText().contains("Welcome back"), "Logged in successfully");
	}
	
	public void navigateToBillPaymentPage() {		
		payUtilityBill.click();		
	}
	
	public void getTitle() {
		
		Assert.assertTrue(driver.getTitle().contains("Dashboard"));
		ExtentReportManager.getTest().pass("Navigated to Dashboard successfully");
	}
	
	public Double getSavingsAccountBalance() {
		
		return savingsBal;
		 
	}
	
	public void setSavingsAccountBalance(double amount) {
		
		if(amount<savingsBal) {
			
			savingsBal=amount;
		}
	}
	
	public void clickLogout() {
		
		logOut.click();
	}
	
	public WebElement getSavingsAccountBalanceFromDashboard() {
		
		return savingsAccountBalance;
	}
	
	public void verifyMaskedBalance() {
		
		String bal = totalBal.getText().trim();
		System.out.println("balance:"+bal);
		String pattern = "^\\u2022*$";
		Assert.assertTrue(bal.matches(pattern));
		ExtentReportManager.getTest().pass("Total Balance is masked successfully.");
		
	}
	
	public void verifyTotalBalanceIsDisplayed() {
		
		Assert.assertTrue(totalBal.isDisplayed(),"Total balance is displayed");
		ExtentReportManager.getTest().pass("Total Balance is displayed successfully.");
	}
	
	public WebElement getToggleButton() {
		
		return toggleButton;
	}
	
	public WebElement getFullStatementReports() {
		
		return btnStatementReports;
	}
}
