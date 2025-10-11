package pages;

import org.openqa.selenium.By;
import utility.BrowserDriver;

//import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationPage extends BrowserDriver {

    public static String userregistration_xpath = "/html/body/center/h1";
    public static String userregisteredsuccessfully_xpath = "//center//h1";
    public static String userfirstname_xpath="//input[@id='firstname']";
    public static String userlastname_xpath="//input[@id='lastname']";
    public static String useremailId_xpath="//input[@id='emailId']";
    public static String usercontactNumber_xpath="//input[@id='contactNumber']";
    public static String userusr_xpath="//input[@id='usr']";
    public static String userpwd_xpath="//input[@id='pwd']";
    public static String submitbutten_xpath="//input[@value='Submit']";


    public static void visibility_user_registration_page() throws InterruptedException {
        String actualproductcategory_fs = driver.findElement(By.xpath(userregistration_xpath)).getText();
        assertEquals("User Registration Page",actualproductcategory_fs);
    }

    public static void user_registration_form() throws InterruptedException {

        driver.findElement(By.xpath(userfirstname_xpath)).sendKeys("first");
        driver.findElement(By.xpath(userlastname_xpath)).sendKeys("last");
        driver.findElement(By.xpath(useremailId_xpath)).sendKeys("first_last@email.com");
        driver.findElement(By.xpath(usercontactNumber_xpath)).sendKeys("123456789");
        driver.findElement(By.xpath(userusr_xpath)).sendKeys("firstlast");
        driver.findElement(By.xpath(userpwd_xpath)).sendKeys("123");
        driver.findElement(By.xpath(submitbutten_xpath)).click();;

        
    }

    public static void user_registration_successfull() throws InterruptedException {

        String userregisteredsuccessfully_fs = driver.findElement(By.xpath(userregisteredsuccessfully_xpath)).getText();
        assertEquals("User Registered Successfully !!!",userregisteredsuccessfully_fs);
    }
}