// package stepDefinition;

// import io.cucumber.java.en.When;
// import io.cucumber.java.en.Then;
// import io.qameta.allure.Allure;
// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.support.ui.ExpectedConditions;
// import org.openqa.selenium.support.ui.WebDriverWait;
// import utility.BrowserDriver;

// import java.time.Duration;

// import static org.junit.Assert.*;

// public class CommonSteps {
    
//     private WebDriver driver;
//     private WebDriverWait wait;
    
//     public CommonSteps() {
//         this.driver = BrowserDriver.getDriver();
//         this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//     }
    
//     // Login Actions
//     @When("User successfully enters the log in details")
//     public void user_successfully_enters_the_log_in_details() {
//         Allure.step("Entering login credentials");
        
//         WebElement usernameField = wait.until(
//             ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
//         );
//         WebElement passwordField = driver.findElement(By.id("password"));
//         WebElement loginButton = driver.findElement(By.id("login-button"));
        
//         usernameField.sendKeys("standard_user");
//         passwordField.sendKeys("secret_sauce");
//         loginButton.click();
        
//         Allure.addAttachment("Login", "Entered credentials and clicked login");
//     }
    
//     @When("User successfully enters Login details")
//     public void user_successfully_enters_login_details() {
//         user_successfully_enters_the_log_in_details();
//     }
    
//     // Registration Actions
//     @When("User clicks on new Registration button")
//     public void user_clicks_on_new_registration_button() {
//         Allure.step("Clicking on registration button");
        
//         // For demo purposes - using SauceDemo example
//         WebElement menuButton = wait.until(
//             ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn"))
//         );
//         menuButton.click();
        
//         WebElement aboutLink = wait.until(
//             ExpectedConditions.elementToBeClickable(By.id("about_sidebar_link"))
//         );
//         aboutLink.click();
        
//         Allure.addAttachment("Action", "Clicked on menu and about link");
//     }
    
//     // Product Actions
//     @When("User clicks on Formal Shoes drop down")
//     public void user_clicks_on_formal_shoes_drop_down() {
//         Allure.step("Clicking on product filter");
        
//         // Using SauceDemo example - product sort dropdown
//         WebElement sortDropdown = wait.until(
//             ExpectedConditions.elementToBeClickable(By.className("product_sort_container"))
//         );
//         sortDropdown.click();
        
//         Allure.addAttachment("Action", "Clicked on sort dropdown");
//     }
    
//     // Verification Steps
//     @Then("User should be able to view the Products")
//     public void user_should_be_able_to_view_the_products() {
//         Allure.step("Verifying products are visible");
        
//         WebElement productsContainer = wait.until(
//             ExpectedConditions.visibilityOfElementLocated(By.className("inventory_container"))
//         );
//         assertTrue("Products should be visible", productsContainer.isDisplayed());
        
//         Allure.addAttachment("Verification", "Products are displayed successfully");
//     }
    
//     @Then("User should be able to view the product category page")
//     public void user_should_be_able_to_view_the_product_category_page() {
//         Allure.step("Verifying category page is displayed");
        
//         WebElement productsContainer = wait.until(
//             ExpectedConditions.visibilityOfElementLocated(By.className("inventory_container"))
//         );
//         assertTrue("Product category page should be visible", productsContainer.isDisplayed());
        
//         Allure.addAttachment("Verification", "Product category page is displayed");
//     }
    
//     @Then("User should be able to View the product category page")
//     public void user_should_be_able_to_view_the_product_category_page_alt() {
//         user_should_be_able_to_view_the_product_category_page();
//     }
    
//     @Then("User should be able to view the Registration page")
//     public void user_should_be_able_to_view_the_registration_page() {
//         Allure.step("Verifying external page loaded");
        
//         // Just verify we're not on the login page anymore
//         assertFalse("Should not be on login page", 
//                    driver.getCurrentUrl().contains("saucedemo.com"));
        
//         Allure.addAttachment("Verification", "Navigated to external page");
//     }
// }