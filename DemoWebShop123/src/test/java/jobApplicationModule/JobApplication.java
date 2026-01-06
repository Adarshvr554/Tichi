package jobApplicationModule;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;
import org.testng.annotations.Test;

import GenericUtility.BaseClassUtility;
import GenericUtility.ExcelUtility;
import objectRepository.HomePage;
import objectRepository.JobApplicationPage;
import objectRepository.SearchResultsPage;

public class JobApplication extends BaseClassUtility
	{
	@Test
	public void JobApplicationFunctionality() throws EncryptedDocumentException, IOException
		{
		ExcelUtility e = new ExcelUtility();
		String searchInput = e.getStringExcelData("Sheet1", 0, 0);
		HomePage hm = new HomePage(driver);
		hm.getSearchInputField().sendKeys(searchInput);
		hm.getFindButton().click();
		
		SearchResultsPage sr = new SearchResultsPage(driver);
		sr.getProductManagerItem().click();
		
		JobApplicationPage j = new JobApplicationPage(driver);
		j.getRequestButton().click();
		boolean withdrawButtonDisplayStatus = j.getWithdrawButton().isDisplayed();
		if(withdrawButtonDisplayStatus==true)		
			{
			Reporter.log("Request sent successfully",true);		
			}
		else
			{
			Reporter.log("Request haven't sent successfuly",true);	
			}
		
		
		}
	}
	


