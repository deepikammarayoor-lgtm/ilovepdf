package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void verifyLogin() throws Throwable {

        LoginPage lp = new LoginPage(driver);

        lp.login(
                "deepikammarayoor@gmail.com",
                "Deepika@123");
        
        lp.clickLoginButton();
    }
}