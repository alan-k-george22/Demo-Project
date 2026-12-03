package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;
	@FindBy(name="email")
	WebElement fbmail;
	
	@FindBy(name="pass")
	WebElement fbpassword;
	
	@FindBy(name="login")
	WebElement fbloginbutton;
	
	public Loginpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void setValues(String email,String password) {
		fbmail.sendKeys(email);
		fbpassword.sendKeys(password);
	}
	
	public void login() {
		fbloginbutton.click();
	}

}
