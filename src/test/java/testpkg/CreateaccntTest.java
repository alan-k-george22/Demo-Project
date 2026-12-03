package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclase;
import basepkg.Baseclase;
import pagepkg.Createaccnt;

public class CreateaccntTest extends Baseclase {

    @Test
    public void testCreateAccount()
    {
        Createaccnt ob = new Createaccnt(driver);

        ob.clickCreateAccount();

        ob.setRegistrationValues("Alan", "George");

      //  driver.navigate().back();
    }
}