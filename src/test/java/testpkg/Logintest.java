package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclase;
import pagepkg.Loginpage;

public class Logintest extends Baseclase{
@Test
public void testlogin() {
	Loginpage ob=new Loginpage(driver);
	ob.setValues("abc@gmail.com", "abcddddd");
	ob.login();
	driver.navigate().back();
}
}
