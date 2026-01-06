package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class JobApplicationPage {
	@FindBy(xpath = "//button[text()='Request']")
	private WebElement RequestButton;
	@FindBy(xpath = "//button[text()='Withdraw']")
	private WebElement WithdrawButton;
	
	public JobApplicationPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getRequestButton() {
		return RequestButton;
	}

	public WebElement getWithdrawButton() {
		return WithdrawButton;
	}
	

}
