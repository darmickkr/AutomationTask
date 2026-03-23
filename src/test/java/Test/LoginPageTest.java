package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver; // Added Import
import org.testng.annotations.Test;

public class LoginPageTest {
    
    WebDriver dr; 
    private By uid = By.name("username");
    private By pwd = By.name("password");
    
    public LoginPageTest (WebDriver dr)
    {
    	 this.dr=dr;
    }
      

    public void enterUserName(String username) {
        dr.findElement(uid).sendKeys(username);
    }

    public void enterPassword(String password) {
        dr.findElement(pwd).sendKeys(password);
    }

    @Test
    public void f() {
        // FIX: You must initialize the driver before using it
        dr = new ChromeDriver(); 
        dr.get("https://your-website.com");

        enterUserName("myUsername");
        enterPassword("myPassword");
    }
}
