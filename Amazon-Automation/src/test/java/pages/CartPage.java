package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class CartPage {
	
	WebDriver driver;
	    WebDriverWait wait;

	    public CartPage(WebDriver driver) {

	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    }

	    By cart = By.id("nav-cart");
	    By product = By.cssSelector(".sc-list-item-content");

	    public void openCart() {

	        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();

	    }

	    public boolean verifyCart() {

	        return wait.until(ExpectedConditions.visibilityOfElementLocated(product)).isDisplayed();

	    }

	}