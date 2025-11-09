package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UpdateGistPage extends BasePage {
    @FindBy(id ="user-links")
    private WebElement dropDown;

    @FindBy(linkText = "Your gists")
    private WebElement dropDownYourGist;

    @FindBy(css = "a[href*='bee3bdf5974e561c6bbddcae8c65e96b']")
    private WebElement updateGistLink;


    public UpdateGistPage(WebDriver driver){
        super(driver);

    }

    public void dropdownProfile(){
        WebElement dropDownGist = this.driverWait.until(
                ExpectedConditions.elementToBeClickable(dropDown));

        dropDownGist.click();
        dropDownYourGist.click();
        updateGistLink.click();

    }
}
