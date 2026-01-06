package GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import objectRepository.LoginPage;
import objectRepository.SignInPage;
import objectRepository.WelcomePage;


	public class BaseClassUtility
	{
		public  WebDriver driver;
		FileUtility f = new FileUtility();
		
		@BeforeTest
		public void OpenBrowser() throws IOException
		{
			
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			String url = f.getDataFromPropertyFile("url");
			driver.get(url);
			Reporter.log("Opened Browser", true);
		}
		
		@BeforeMethod
		public void login() throws IOException
		{
			WelcomePage wp = new WelcomePage(driver);
			wp.getSignInButton().click();
			
			String uname = f.getDataFromPropertyFile("un");
			SignInPage sp = new SignInPage(driver);
			sp.getEmailInputField().sendKeys(uname);
			sp.getContinueButton().click();
			
			String pass = f.getDataFromPropertyFile("pwd");
			LoginPage lp = new LoginPage(driver);
			lp.getPasswordInputField().sendKeys(pass);
			lp.getLoginButton().click();
			
			
			Reporter.log("login", true);
		}
		
		
	}
	

