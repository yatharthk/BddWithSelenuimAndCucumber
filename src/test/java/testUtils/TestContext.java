package testUtils;

import org.openqa.selenium.WebDriver;
import pageObjectsHelper.PageObjectManager;

import java.io.IOException;

public class TestContext {
    public WebDriver webDriver;
    public String landingPageProductName;
    public PageObjectManager pageObjectManager;
    public GenericUtils genericUtils;
    public TestBase testBase;

    public TestContext() throws IOException {
        this.testBase = new TestBase();
        this.webDriver = testBase.webDriverManager();
        this.pageObjectManager = new PageObjectManager(webDriver);
        this.genericUtils = new GenericUtils(webDriver);
    }
}
