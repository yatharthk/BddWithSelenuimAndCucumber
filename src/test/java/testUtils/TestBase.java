package testUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class TestBase {
    public static final int DEFAULT_WAIT=10;
    WebDriver webDriver;


    public WebDriver webDriverManager() throws IOException {
        Properties properties = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\global.properties");
        properties.load(fis);
        String url = properties.getProperty("QAUrl");
        String browser_maven_commandLine = properties.getProperty("browser");
        String browser = browser_maven_commandLine!=null?browser_maven_commandLine: properties.getProperty("browser");
        //using maven we can pass in browser value as::  mvn test -Dbrowser=firefox
        //used
        if(webDriver==null) {
            if(browser.equalsIgnoreCase("chrome")){
                System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver-win64/chromedriver.exe");
                webDriver = new ChromeDriver();
            }else if(browser.equalsIgnoreCase("firefox")){
                System.setProperty("webdriver.gecko.driver", "path to gecko driver here");
                webDriver=new FirefoxDriver();
            }


            webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(DEFAULT_WAIT));
            webDriver.manage().window().maximize();
            webDriver.get(url);
        }
        return webDriver;
    }
}
