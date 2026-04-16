package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class OrderTest extends BaseTest {

    @Test
    public void loginTest() throws InterruptedException {

        //LoginPage loginPage = new LoginPage(driver);
        ProductsPage ProductPageObj = new ProductsPage(driver);

        System.out.println("--- TEST STARTED ---");
        
       if(ProductPageObj.OrangeBagImage().isDisplayed()) {
        	System.out.println("Orange bag Image is displayed");
        }
        
       Thread.sleep(2000);
        
        try {
        	ProductPageObj.OrangeBagImage().click();
        	System.out.println("Orange Icon clicked successfully");
        }
        catch(Exception e) {
        	System.out.println(e);
        }
        
        Thread.sleep(2000);
        Thread.sleep(2000);
/*
        loginPage.login("protest@gmail.com", "Test@123");

        Assert.assertTrue(homePage.isHomePageDisplayed(), "Login Failed");

        System.out.println("Welcome Text: " + homePage.getWelcomeText());
    }*/
    }
}