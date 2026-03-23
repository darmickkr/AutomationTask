package finaltaskpackage.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LaunchWebsite {
	protected WebDriver br;
  @Test
  public void f() {
  }
  @BeforeMethod
  public void SetUp()
  {
	  br = new ChromeDriver();
	  br.get("https://sauce-demo.myshopify.com/account/register\n");
  }
  @AfterMethod
  public void TearDown() throws InterruptedException
  {
	  Thread.sleep(5000);
	  br.quit();
	  
  }
}
