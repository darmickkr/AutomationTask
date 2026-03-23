package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver dr;
	private By uid =By.name("username");
	private By pwd = By.name("password");
	
	public void enterUsername(String username)
	{
		dr.findElement(pwd).sendKeys("ALL");
	}

}
