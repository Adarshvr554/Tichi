package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignInPage {
	
	@FindBy(id = "email")
	private WebElement emailInputField;
	
	@FindBy(xpath = "//button[contains(text(),'Continue')]")
	private WebElement ContinueButton;
	
	public SignInPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getContinueButton() {
		return ContinueButton;
		
	}

	public WebElement getEmailInputField() {
		return emailInputField;
	}
	

}



