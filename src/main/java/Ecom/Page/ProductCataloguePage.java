package Ecom.Page;

import Ecom.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCataloguePage extends AbstractComponent {

    WebDriver driver;

    public ProductCataloguePage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//div[contains(@class, 'mb-3')]")
    List<WebElement> products;

    @FindBy(css = ".ngx-spinner-overlay")
    WebElement spinner;

    @FindBy(css = "[routerlink*='cart']")
    WebElement clickOnCart;





    By Productby = By.xpath("//div[contains(@class, 'mb-3')]");
    By AddToCart = By.cssSelector(".card-body button:last-of-type");
    By ProductToastMessage = By.cssSelector("#toast-container");

    public List<WebElement> getProductList(){
        waitForElementToAppear(Productby);
        return products;
    }

    public WebElement getProductsName(String ProductName){
        WebElement prod = getProductList().stream().filter(s ->s.findElement(By.xpath(".//b"))
                        .getText().equalsIgnoreCase(ProductName))
                .findFirst().orElse(null);

        return prod;
    }

    public MyCartPage addProductToCart(String ProductName){
        WebElement prod = getProductsName(ProductName);
        prod.findElement(AddToCart).click();
        waitForElementToAppear(ProductToastMessage);
        waitForElementToDisappear(spinner);
        clickOnCart.click();
        return new MyCartPage(driver);
    }





}
