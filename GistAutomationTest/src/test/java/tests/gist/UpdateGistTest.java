package tests.gist;

import core.BaseTest;
import core.DriverManager;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.UpdateGistPage;

public class UpdateGistTest extends BaseTest {

    @Test
    public void updateGist(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("algoreherrman@gmail.com", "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");

        UpdateGistPage updateGistTest = new UpdateGistPage(DriverManager.getDriver());
        updateGistTest.dropdownProfile();

    }

}
