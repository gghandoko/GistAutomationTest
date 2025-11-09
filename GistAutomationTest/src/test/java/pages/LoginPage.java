package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.time.Instant;

public class LoginPage extends BasePage{

    private static final Logger log = LogManager.getLogger(LoginPage.class);

    @FindBy(css = "[class=\"Header-link no-underline mr-3\"]")
    private WebElement signInButton;

    @FindBy(css="[name=\"login\"]")
    private WebElement usernameInput;

    @FindBy(id="password")
    private  WebElement passwordInput;

    @FindBy(css="[name=\"commit\"]")
    private WebElement loginButton;


    public  LoginPage(WebDriver driver){
        super(driver);

    }


    public void login(String username, String password){
        signInButton.click();
        WebElement usernameField = this.driverWait.until(
                ExpectedConditions.visibilityOf(usernameInput));
        usernameField.sendKeys(username);

        WebElement passwordField = this.driverWait.until(
                ExpectedConditions.visibilityOf(passwordInput));
        passwordField.sendKeys(password);


        loginButton.click();

    }



}
