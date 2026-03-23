package finaltaskpackage.task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class Login {
  
	protected WebDriver br;
	private By FirstName = By.name("customer[first_name]");
	private By LastName = By.name("customer[last_name]");
	private By Email = By.name("customer[email]");
	private By Password = By.name("customer[password]");
	private By Create = By.xpath("//*[@id=\"create_customer\"]/div[6]/input");
	
	public Login(WebDriver br)
	{
		this.br = br;
	}

	public void FirstName(String fn)
	{
		br.findElement(FirstName).sendKeys(fn);
		
	}
	public void LastName(String ln)
	{
		br.findElement(LastName).sendKeys(ln);
		
	}
	public void Email(String mail)
	{
		br.findElement(Email).sendKeys(mail);
		
	}
	public void Password(String pwd)
	{
		br.findElement(Password).sendKeys(pwd);
		
	}
	public void Create()
	{
		br.findElement(Create).click();
		
	}
	

}
