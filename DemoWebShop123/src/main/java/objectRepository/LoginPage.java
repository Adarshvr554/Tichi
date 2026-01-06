package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(id = "password")
	private WebElement PasswordInputField;
	
	@FindBy(xpath = "//button[text()='Login']")
	private WebElement LoginButton;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getLoginButton() {
		return LoginButton;
	}

	public WebElement getPasswordInputField() {
		return PasswordInputField;
	}
	

}



