package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ProductPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    public ProductPage(WebDriver driver) {

	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    }

	   By firstProduct = By.xpath("(//img[@class='s-image'])[1]");
        By addToCart = By.xpath("//input[@id='add-to-cart-button']");

	    public void selectFirstProduct() {

	    	By firstProduct = By.xpath("(//img[@class='s-image'])[1]");

	        wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));

	        wait.until(ExpectedConditions.elementToBeClickable(firstProduct));

	        driver.findElement(firstProduct).click();

	        String parent = driver.getWindowHandle();

	        for(String window : driver.getWindowHandles()) {

	            if(!window.equals(parent)) {

	                driver.switchTo().window(window);
	                break;
	            }
	        }
	       }

	    public void addToCart() {

	        wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();

	    }

	}