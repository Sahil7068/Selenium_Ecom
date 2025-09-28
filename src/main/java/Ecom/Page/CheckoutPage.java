package Ecom.Page;

import Ecom.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutPage extends AbstractComponent {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//li[@class='totalRow']//button")
    WebElement clickOnCheckout;


    @FindBy(xpath = "//div[@class='form-group']/input")
    WebElement selectFieldAndEnterCountry;


    @FindBy(xpath = "//button[contains(@class, 'ta-item')]")
    List<WebElement> allCountries;


    @FindBy(xpath = "//a[contains(@class, 'btnn action__submit')]")
    WebElement clickPurchase;



    By CountryDropdown = By.xpath("//section[contains(@class, 'ta-results')]");





    public void getCheckoutAndEnterLocation(){
        selectFieldAndEnterCountry.sendKeys("India");
        waitForElementToAppear(CountryDropdown);

    }

    public List<WebElement> getCountry(){
        waitForElementToAppear(CountryDropdown);
        return allCountries;

    }

    public void selectCountryAndCheckout(String countrySelect){
        WebElement coun = getCountry().stream().filter(s->s.getText().trim().equalsIgnoreCase(countrySelect)).findFirst().orElse(null);

        coun.click();

        clickPurchase.click();
    }
}
