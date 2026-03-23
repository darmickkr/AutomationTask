package Test;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollBarHandling {
  @Test
      public void f() throws InterruptedException {
	  WebDriver d = new ChromeDriver();
	  d.get("https://practice.expandtesting.com/scrollbars");
	  JavascriptExecutor j = (JavascriptExecutor) d;
	  j.executeScript("window.scrollBy(0,500)");
	  Thread.sleep(4000);
	  j.executeScript("window.scrollBy(0,500)");
  }
}
