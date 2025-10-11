package stepDefinition;

import static pages.RegistrationPage.*;

//import io.cucumber.java.en.Then;
//import stepDefinition.HomePage.*;
import io.cucumber.java.en.When;

public class UserRegistration {
    @When("User successfully enters Registration details")//User successfully enters Registration details
    public void user_successfully_enters_the_log_in_details() throws InterruptedException {
        user_registration_form();
        //close_browser();
    }
    //user_registration_form()
}
