package tests.gist;

import core.BaseTest;
import core.DriverManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;
import pages.GistPage;
import pages.LoginPage;

public class CreateGistTest  extends BaseTest {
    @Test
    public void createNewGistTest(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("algoreherrman@gmail.com","randug3moy");

        GistPage gistPage = new GistPage(DriverManager.getDriver());
        gistPage.addNewGist();
        gistPage.createNewGist("testDesc","testBody");
    }
}
