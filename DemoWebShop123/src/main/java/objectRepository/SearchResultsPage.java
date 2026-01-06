package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultsPage {
	@FindBy(xpath = "//span[contains(text(),'Jan 5, 2026')]/../../..//div[contains(text(),'Product Manager')]")
	private WebElement ProductManagerItem;
	
	public SearchResultsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getProductManagerItem() {
		return ProductManagerItem;
	}

}
