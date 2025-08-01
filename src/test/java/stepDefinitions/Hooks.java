package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import testUtils.TestContext;

import java.io.File;
import java.io.IOException;

public class Hooks {

    private TestContext testContext;
    public Hooks(TestContext testContext){
        this.testContext = testContext;
    }

    @Before()
    public  void initialize(){
            System.out.println("This stpe is not performing anything here.");
            System.out.println("Ideally every execution starts from here but in this case we are doing");
            System.out.println("Everything in TestContext constructor, " +
                    "initializes TestBase object creates webdriver, get the webdriver map it to class property.");
        System.out.println("Initiates the Page specific objects using the same webdriver and initiates and provides Utils class object");
    }

    @After
    public void afterScenario() throws IOException {
        WebDriver webDriver = testContext.testBase.webDriverManager();
//        webDriver.close();
        webDriver.quit();
    }

    @AfterStep
    public void takeScreenshotOnFailure(Scenario scenario) throws IOException {
        if(scenario.isFailed()){
            WebDriver webDriver = testContext.testBase.webDriverManager();
            File sourcePath = ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.FILE);
            byte[] fileContents = FileUtils.readFileToByteArray(sourcePath);
            scenario.attach(fileContents,"image/png","image");
        }
    }
}
