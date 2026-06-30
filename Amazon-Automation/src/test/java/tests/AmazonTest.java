package tests;
import org.testng.Assert;

import org.testng.annotations.Test;

import Base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;


public class AmazonTest extends BaseTest{


	    @Test
	    public void amazonAssignment() {

	        LoginPage login = new LoginPage(driver);

	        login.clickSignIn();
	        login.enterEmail("anujpatil1746@gmail.com");
	        login.clickContinue();
	        login.enterPassword("Anuj@2003");
	        login.clickLogin();

	        Assert.assertTrue(login.verifyLogin());

	        HomePage home = new HomePage(driver);

	        home.searchProduct("Boat Earphones");
	        
	        System.out.println(driver.getCurrentUrl());
	        System.out.println(driver.getTitle());
	        System.out.println(driver.getPageSource().contains("s-search-result"));
	        

	        Assert.assertTrue(home.verifySearch());

	        ProductPage product = new ProductPage(driver);

	        product.selectFirstProduct();
	        product.addToCart();

	        CartPage cart = new CartPage(driver);

	        cart.openCart();

	        Assert.assertTrue(cart.verifyCart());

	        home.logout();

	    }

	}