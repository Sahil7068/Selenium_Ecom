package Ecom.Page;

import Ecom.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class MyCartPage extends AbstractComponent {

    WebDriver driver;

    public MyCartPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//div[@class='cartSection']/h3")
    List<WebElement> productsOnCart;

    @FindBy(xpath = "//li[@class='totalRow']//button")
    WebElement clickOnCheckout;

    By BuyNowButton = By.xpath("//button[text()='Buy Now']");


    public List<WebElement> getProductListOnCart(){
        waitForElementToAppear(BuyNowButton);

        return productsOnCart;
    }

    public Boolean getProductNameOnCart(String productName){
        Boolean match = getProductListOnCart().stream().anyMatch(s -> s.getText().equalsIgnoreCase(productName));
        return match;
    }

    public CheckoutPage clickOnCheckout(){
        clickOnCheckout.click();
        return new CheckoutPage(driver);

    }
}
