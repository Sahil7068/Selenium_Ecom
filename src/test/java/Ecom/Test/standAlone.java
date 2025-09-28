package Ecom.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class standAlone {

    public static void main(String[] args) {

        String productName = "ZARA COAT 3";

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/client");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));


        driver.findElement(By.id("userEmail")).sendKeys("slworld@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Test@1234567");
        driver.findElement(By.id("login")).click();


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class, 'mb-3')]")));


        List<WebElement> productList = driver.findElements(By.xpath("//div[contains(@class, 'mb-3')]"));

        WebElement prod = productList.stream().filter(s ->s.findElement(By.xpath(".//b"))
                .getText().equalsIgnoreCase("ZARA COAT 3"))
                .findFirst().orElse(null);

        prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ngx-spinner-overlay"))));


        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

        List<WebElement> products = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));

        Boolean match = products.stream().anyMatch(s -> s.getText().equalsIgnoreCase(productName));
        Assert.assertTrue(match);

        driver.findElement(By.xpath("//li[@class='totalRow']//button")).click();

        driver.findElement(By.xpath("//div[@class='form-group']/input")).sendKeys("India");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[contains(@class, 'ta-results')]")));




        List<WebElement> country = driver.findElements(By.xpath("//button[contains(@class, 'ta-item')]"));

        WebElement coun = country.stream().filter(s->s.getText().trim().equalsIgnoreCase("India")).findFirst().orElse(null);

        coun.click();


        driver.findElement(By.xpath("//a[contains(@class, 'btnn action__submit')]")).click();


    }
}
