package Ecom.Test.AbstractComponents;

import Ecom.Page.OrderPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponent {

    WebDriver driver;

    public AbstractComponent(WebDriver driver){
        this.driver = driver;

    }

    @FindBy(css = "button[routerlink*=myorders]")
    WebElement orderHeader;

    public void waitForElementToAppear(By FindBy){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated((FindBy)));

    }

    public void waitForElementToAppearWebElement(WebElement e){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf((e)));

    }

    public void waitForElementToDisappear(WebElement ele){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf((ele)));

    }

    public OrderPage goToOrderPage(){
        waitForElementToAppearWebElement(orderHeader);
        orderHeader.click();
        return new OrderPage(driver);
    }
}
