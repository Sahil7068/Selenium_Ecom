package Ecom.Test;

import Ecom.Page.CheckoutPage;
import Ecom.Page.MyCartPage;
import Ecom.Page.OrderPage;
import Ecom.Page.ProductCataloguePage;
import Ecom.TestComponent.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class standAlonepractisePOM extends BaseTest {

    public String productName = "ZARA COAT 3";
    public String countrySelect = "India";

       @Test(dataProvider = "getData", groups = {"purchaseOrder"})
       public void standAloneTest(HashMap<String, String> input) throws IOException {


        ProductCataloguePage productCataloguePage = landingPage.loginApp(input.get("email"), input.get("password"));
        List<WebElement> products1 = productCataloguePage.getProductList();
        Assert.assertTrue(products1.size() > 0, "No products found!");


        MyCartPage myCartPage = productCataloguePage.addProductToCart(input.get("product"));
        myCartPage.getProductListOnCart();
        Boolean match =  myCartPage.getProductNameOnCart(input.get("product"));
        Assert.assertTrue(match);

        CheckoutPage checkoutPage = myCartPage.clickOnCheckout();

        checkoutPage.getCheckoutAndEnterLocation();
        checkoutPage.getCountry();
        checkoutPage.selectCountryAndCheckout(countrySelect);

       }

       @Test(dependsOnMethods = {"standAloneTest"})
       public void orderHistoryTest(){
        ProductCataloguePage productCataloguePage = landingPage.loginApp("slworld@gmail.com", "Test@1234567");
        OrderPage orderPage = productCataloguePage.goToOrderPage();
        Assert.assertTrue(orderPage.verifyOrderDisplay(productName));

       }




       //Using Hashmap
       @DataProvider
       public Object[][] getData() throws IOException {

//           HashMap<String, String> map = new HashMap<>();
//           map.put("email", "slworld@gmail.com");
//           map.put("password", "Test@1234567");
//           map.put("product", "ZARA COAT 3");
//
//           HashMap<String, String> map1 = new HashMap<>();
//           map1.put("email", "slworld1@gmail.com");
//           map1.put("password", "Test@1234567");
//           map1.put("product", "ADIDAS ORIGINAL");

           List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\Ecom\\data\\PurchaseOrder.json");
           return new Object[][] {{data.get(0)}, {data.get(1)}};
       }



       //General Method
//       @DataProvider
//       public Object[][] getData(){
//           return new Object[][] {
//                   {"slworld@gmail.com",  "Test@1234567", "ZARA COAT 3"},
//                   {"slworld1@gmail.com", "Test@1234567", "ADIDAS ORIGINAL"}
//           };
//       }
}
