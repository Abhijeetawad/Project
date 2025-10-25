package Arise.Runner;

import Arise.Base.BaseTest;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

@CucumberOptions(
        features = "src/test/java/Arise/Features",
        glue = "Arise/StepDefination",
        monochrome = true,
        tags = "@Login", //single tag for single feature file run,  //tags="@background or @arise or @@Login_outline"  ---for multiple
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:target/extent-report/"
        }
)

public class Runner extends AbstractTestNGCucumberTests {

    @BeforeClass
    public void precondition(){
        BaseTest.launchBrowser();
        System.out.println("Browser launched");

    }

    @AfterClass
    public void postcondition() throws InterruptedException {
        Thread.sleep(6000);
        BaseTest.driver.quit();
        System.out.println("Browser closed");

    }
}
