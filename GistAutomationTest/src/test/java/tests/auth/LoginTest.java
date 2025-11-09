package tests.auth;

import core.BaseTest;
import core.DriverManager;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void testLogin(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("randugits", "randug3moy");

    }
}
