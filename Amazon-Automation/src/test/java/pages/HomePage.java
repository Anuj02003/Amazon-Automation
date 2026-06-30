package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	    WebDriver driver;
	    WebDriverWait wait;

	    public HomePage(WebDriver driver) {

	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    }

	    By searchBox = By.id("twotabsearchtextbox");
	    By searchButton = By.id("nav-search-submit-button");

	    By account = By.id("nav-link-accountList");
	    By signOut = By.xpath("//span[text()='Sign Out']");

	    public void searchProduct(String product) {

	        WebElement search = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(searchBox));

	        search.clear();
	        search.sendKeys(product);

	        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
	    }

	    public boolean verifySearch() {

	        return driver.getTitle().contains("Boat");

	    }

	    public void logout() {

	        Actions action = new Actions(driver);

	        action.moveToElement(driver.findElement(account)).perform();

	        wait.until(ExpectedConditions.elementToBeClickable(signOut)).click();

	    }

	}