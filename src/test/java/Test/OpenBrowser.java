package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {
	public static void main(String[] args) {
		WebDriver d= new ChromeDriver();
		 d.get("https://practicetestautomation.com/practice-test-login/");
		 d.findElement(By.id("Username")).sendKeys("student");
		 d.findElement(By.name("password")).sendKeys("Password123");	}

}
