package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class LoginPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    public LoginPage(WebDriver driver) {

	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    }

	    By signIn = By.id("nav-link-accountList");

	    By email = By.id("ap_email_login");

	    By continueBtn = By.id("continue");

	    By password = By.id("ap_password");

	    By loginBtn = By.id("signInSubmit");

	    By account = By.id("nav-link-accountList-nav-line-1");

	    public void clickSignIn() {

	        wait.until(ExpectedConditions.elementToBeClickable(signIn)).click();

	    }

	    public void enterEmail(String mail) {

	        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(mail);

	    }

	    public void clickContinue() {

	        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();

	    }

	    public void enterPassword(String pass) {

	        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);

	    }

	    public void clickLogin() {

	        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

	    }

	    public boolean verifyLogin() {

	        return wait.until(ExpectedConditions.visibilityOfElementLocated(account)).isDisplayed();

	    }

	}