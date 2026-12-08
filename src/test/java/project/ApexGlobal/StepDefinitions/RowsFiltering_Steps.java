package project.ApexGlobal.StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import project.ApexGlobal.Pages.DashboardPage;
import project.ApexGlobal.Pages.StatementPage;
import project.ApexGlobal.Utilities.Utilities;

public class RowsFiltering_Steps {

	
	private  DashboardPage db;
	private StatementPage sp;
	
	@Given("the user is on the statement page")
	public void navigateToStatementFilertaionPage() {
		db.getFullStatementReports().click();
	}
	
	@When("the user filters statment by account {string}, transaction type {string}, and category {string}")
	public void selectDropDownsToFilter(String account, String transactionType, String category) {
		
		Utilities.selectByVisibleText(sp.getFilterByAccount(), account);
		Utilities.selectByVisibleText(sp.getTransactionType(), transactionType);
		Utilities.selectByVisibleText(sp.getCategory(), category);
		
	}
	
	@When("the user sets the range amount between {string} and {string}")
	public void enterMinAndMaxAmount(String minAmt, String maxAmt) {
		
		Utilities.enterValue(sp.getMinAmount(), minAmt);
		Utilities.enterValue(sp.getMaxAmount(), maxAmt);
		
	}
}
