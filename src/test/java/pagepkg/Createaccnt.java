package pagepkg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Createaccnt {

    WebDriver driver;

    @FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[5]/div/a/div")
    WebElement createaccount;
    

    @FindBy(xpath="//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]")
    WebElement firstname;

    @FindBy(xpath="//*[@id=\"_R_1kl2p4jikacppb6amH1_\"]")
    WebElement surname;

    public Createaccnt(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickCreateAccount()
    {
        createaccount.click();
    }

    public void setRegistrationValues(String fname, String lname)
    {
        firstname.sendKeys(fname);
        surname.sendKeys(lname);
    }
}