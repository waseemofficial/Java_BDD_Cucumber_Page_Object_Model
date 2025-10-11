// package stepDefinition;

// import io.cucumber.java.After;
// import io.cucumber.java.Before;
// import io.cucumber.java.Scenario;
// import org.openqa.selenium.OutputType;
// import org.openqa.selenium.TakesScreenshot;
// import utility.BrowserDriver;

// public class Hooks {
    
//     @Before
//     public void setUp(Scenario scenario) {
//         System.out.println("Starting scenario: " + scenario.getName());
//         // Browser initialization happens automatically via BrowserDriver.getDriver()
//     }
    
//     @After
//     public void tearDown(Scenario scenario) {
//         if (scenario.isFailed()) {
//             // Take screenshot on failure
//             try {
//                 byte[] screenshot = ((TakesScreenshot) BrowserDriver.driver).getScreenshotAs(OutputType.BYTES);
//                 scenario.attach(screenshot, "image/png", "Failed Screenshot");
//             } catch (Exception e) {
//                 System.err.println("Failed to take screenshot: " + e.getMessage());
//             }
//         }
        
//         // Quit driver after each scenario
//         BrowserDriver.quitDriver();
//         System.out.println("Completed scenario: " + scenario.getName() + " - Status: " + scenario.getStatus());
//     }
// }