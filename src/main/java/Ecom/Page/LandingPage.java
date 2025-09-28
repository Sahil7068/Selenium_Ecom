package Ecom.Page;

import Ecom.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponent {

    WebDriver driver;

    public LandingPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(id = "userEmail")
    WebElement userEmail;

    @FindBy(id = "userPassword")
    WebElement userPassword;

    @FindBy(id = "login")
    WebElement submit;

    @FindBy(css = ".toast-message")
    WebElement toastForInvalidLogin;

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client");
    }

    public String getToastMessageForInvalidLogin(){
        waitForElementToAppearWebElement(toastForInvalidLogin);
        return toastForInvalidLogin.getText();
    }

    public ProductCataloguePage loginApp(String username, String password){
        userEmail.sendKeys(username);
        userPassword.sendKeys(password);
        submit.click();
        return new ProductCataloguePage(driver);
    }
}
