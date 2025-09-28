package Ecom.Page;

import Ecom.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderPage extends AbstractComponent {

    WebDriver driver;

    public OrderPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//tr/td[2]")
    List<WebElement> productsOnOrders;

    @FindBy(xpath = "//button[text()='View']")
    WebElement viewButton;





    public List<WebElement> getProductListOnOrders(){
        waitForElementToAppearWebElement(viewButton);

        return productsOnOrders;
    }

    public Boolean verifyOrderDisplay(String productName){
        Boolean match = getProductListOnOrders().stream().anyMatch(s -> s.getText().equalsIgnoreCase(productName));
        return match;
    }





}
