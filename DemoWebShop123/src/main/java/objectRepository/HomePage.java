package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(xpath = "//p/..//input[@type='text']")
	private WebElement SearchInputField;
	
	@FindBy(xpath = "//button[text()='Find']")
	private WebElement FindButton;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getSearchInputField() {
		return SearchInputField;
	}

	public WebElement getFindButton() {
		return FindButton;
	}

}
