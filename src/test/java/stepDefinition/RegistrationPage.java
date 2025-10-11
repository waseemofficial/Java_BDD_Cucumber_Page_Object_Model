package stepDefinition;


import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;

import static pages.RegistrationPage.user_registration_successfull;
//import static pages.LoginPage.*;
import static pages.RegistrationPage.visibility_user_registration_page;
import static pages.HomePage.*;
public class RegistrationPage {

    @Then("User should be able to view the Registration page")//User should be able to view the Registration page
    public void user_successfully_enters_the_log_in_details() throws InterruptedException {
        visibility_user_registration_page();
        close_browser();
    }
    @Then("User should be able to view the Registration successfull page")//User should be able to view the Registration page
    public void user_should_be_able_to_view_the_Registration_successfull_page() throws InterruptedException {
        user_registration_successfull();
        close_browser();
    }
}