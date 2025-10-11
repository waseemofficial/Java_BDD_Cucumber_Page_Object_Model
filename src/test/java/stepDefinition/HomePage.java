package stepDefinition;

import io.cucumber.java.en.Given;
//import io.qameta.allure.Allure;

import static pages.HomePage.*;
import static pages.LoginPage.*;

public class HomePage {

    @Given("User navigates to the Login page")//User navigates to the Login page
    public void user_navigates_to_the_login_page() throws InterruptedException {
//        Allure.feature("Given");
//        Allure.addAttachment("HTML Snapshot","text/html", driver.getPageSource(), "html");
        click_hamburger_menu();
        click_signIn_link();

    }

    @Given("User navigates to the Online products page")
    public void user_navigates_to_the_Online_product_page() throws InterruptedException {
//        Allure.getLifecycle().getCurrentTestCase();
        click_hamburger_menu();
        click_OnlineProducts_link();

    }
    @Given("User navigates to Login page")//User navigates to Login page
    public void user_navigates_to_login_page() throws InterruptedException {
        click_hamburger_menu();
        click_signIn_link();
    }

    @Given("User navigates to Registration page")
    public void user_navigates_to_Registration_page() throws InterruptedException {
        click_hamburger_menu();
        click_signIn_link();
        click_NewRegister_btn();
    }
}