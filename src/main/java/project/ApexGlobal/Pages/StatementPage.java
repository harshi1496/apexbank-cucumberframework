package project.ApexGlobal.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class StatementPage {

	@FindBy(id="filterAccountSelect")
	private WebElement filterByAccount;
	
	@FindBy(id="filterTypeSelect")
	private WebElement transactionType;
	
	@FindBy(id="filterCategorySelect")
	private WebElement category;
	
	@FindBy(id="filterMinAmountInput")
	private WebElement minAmount;
	
	@FindBy(id="filterMaxAmountInput")
	private WebElement maxAmount;
	
	@FindBy(id="statementTable")
	private WebElement statementTable;
	
	public WebElement getFilterByAccount() {
		
		return filterByAccount;
	}
	
	public WebElement getTransactionType() {
		
		return transactionType;
	}
	
	public WebElement getCategory() {
		return category;
	}
	
	public WebElement getMinAmount() {
		
		return minAmount;
	}
	
	public WebElement getMaxAmount() {
		
		return maxAmount;
	}
	
	public WebElement getStatementTable() {
		
		return statementTable;
	}
}
