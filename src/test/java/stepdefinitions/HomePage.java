package stepdefinitions;

import io.cucumber.java.en.Given;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.BrowserDriver;

import java.time.Duration;

import static org.junit.Assert.*;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;
    
    public HomePage() {
        this.driver = BrowserDriver.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Given("User navigates to the Login page")
    public void user_navigates_to_the_login_page() {
        Allure.step("Navigating to Login page");
        
        driver.get("https://www.saucedemo.com/");
        
        // USE THE WAIT: Wait for login page to load
        wait.until(ExpectedConditions.titleContains("Swag Labs"));
        
        // USE THE WAIT: Verify login form is visible
        WebElement loginButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("login-button"))
        );
        assertTrue("Login button should be visible", loginButton.isDisplayed());
        
        Allure.addAttachment("Navigation", "Navigated to Login page successfully");
        Allure.addAttachment("Page Source", "text/html", driver.getPageSource(), "html");
    }

    @Given("User navigates to the Online products page")
    public void user_navigates_to_the_online_products_page() {
        Allure.step("Navigating to Products page");
        
        // First navigate to login and login
        user_navigates_to_the_login_page();
        
        // Login with credentials
        WebElement usernameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
        );
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("login-button"));
        
        usernameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginBtn.click();
        
        // USE THE WAIT: Wait for products page to load
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        
        // USE THE WAIT: Verify products are visible
        WebElement productsContainer = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("inventory_container"))
        );
        assertTrue("Products container should be visible", productsContainer.isDisplayed());
        
        Allure.addAttachment("Navigation", "Navigated to Products page successfully");
        Allure.addAttachment("Page Source", "text/html", driver.getPageSource(), "html");
    }
    
    @Given("User navigates to Login Page")
    public void user_navigates_to_login_page() {
        user_navigates_to_the_login_page(); // Reuse existing method
    }
}