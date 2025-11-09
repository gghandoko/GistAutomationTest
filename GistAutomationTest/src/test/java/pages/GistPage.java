package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class GistPage extends BasePage {

    @FindBy(id ="gists-header-new-gist" )
    WebElement addGistButton;

    @FindBy( css = "[placeholder=\"Gist description…\"]")
    WebElement gistDescription;

    @FindBy(id = "code-editor")
    WebElement gistBody;

    @FindBy(css = "[class=\"select-menu-button btn-primary btn BtnGroup-item float-none\"]")
    WebElement gistDropDown;

    @FindBy(css = "[aria-checked=\"false\"]")
    WebElement gistPublic;

    @FindBy(css = "[class=\"hx_create-pr-button js-sync-select-menu-button btn-primary btn BtnGroup-item\"]")
    WebElement gistSubmitButton;


    public  GistPage(WebDriver driver){
        super(driver);

    }

    public void addNewGist(){
        System.out.println(addGistButton);
        WebElement addGist = this.driverWait.until(
                ExpectedConditions.
                        elementToBeClickable(addGistButton));
        addGist.click();
    }

    public void createNewGist(String desc, String bodyText){
        System.out.println(gistDescription);
        System.out.println(gistBody);
        System.out.println(gistSubmitButton);
        WebElement gistDesc = this.driverWait.until(
                ExpectedConditions.
                        elementToBeClickable(gistDescription));
        gistDesc.sendKeys(desc);
        gistBody.sendKeys(bodyText);
        gistDropDown.click();
        gistPublic.click();
        gistSubmitButton.click();
    }


}
