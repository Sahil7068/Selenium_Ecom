package Ecom.Test;

import Ecom.Page.MyCartPage;
import Ecom.Page.ProductCataloguePage;
import Ecom.TestComponent.BaseTest;
import Ecom.TestComponent.Retry;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidationTest extends BaseTest {

       @Test(groups = {"ErrorHandling"} , retryAnalyzer = Retry.class)
       public void loginErrorValidationTest() throws IOException {
        String productName = "ZARA COAT 3";
        String countrySelect = "India";

        landingPage.loginApp("slworlduuu@gmail.com", "Test@1234567");
        String ErrortoastMessageforLogin = landingPage.getToastMessageForInvalidLogin();
        Assert.assertEquals(ErrortoastMessageforLogin, "Incorrect email or password.");
       }

       @Test
       public void productValidation(){
           String productName = "ZARA COAT 3";

           ProductCataloguePage productCataloguePage = landingPage.loginApp("slworld1@gmail.com", "Test@1234567");
           List<WebElement> products1 = productCataloguePage.getProductList();
           Assert.assertTrue(products1.size() > 0, "No products found!");


           MyCartPage myCartPage = productCataloguePage.addProductToCart(productName);
           myCartPage.getProductListOnCart();
           Boolean match =  myCartPage.getProductNameOnCart(productName);
           Assert.assertTrue(match);

       }
}
