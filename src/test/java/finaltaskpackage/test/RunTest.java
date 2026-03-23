package finaltaskpackage.test;

import org.testng.annotations.Test;

import finaltaskpackage.base.LaunchWebsite;
import finaltaskpackage.task.Login;

public class RunTest extends LaunchWebsite {
  @Test
  public void f() {
	  Login lg = new Login(br);
	  lg.FirstName("leo");
	  lg.LastName("das");
	  lg.Email("leodas@gmail.com");
	  lg.Password("leodaspassword");
	  lg.Create();
  }
}
