//package stepDefinitions;
//
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Iterator;
//import java.util.Set;
//
//public class GreenCartStepDefinitions {
//
//    public static long DEFAULT_WAIT = 20;
//    public WebDriver webDriver;
//    public String landingPageProductName;
//    public String offerPageProductName;
//
//    @Given("User is on GreenCart Landing Page")
//    public void user_is_on_green_cart_landing_page() throws IOException {
//
//        System.setProperty("webdriver.chrome.driver","C:\\Users\\yatkundr\\Downloads\\chromedriver-win64\\chromedriver-win64/chromedriver.exe");
//        webDriver = new ChromeDriver();
//        webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(DEFAULT_WAIT));
//        webDriver.manage().window().maximize();
//        webDriver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//    }
//
//    @When("User search with short name {string} and extracted  actual name of Product")
//    public void user_search_with_short_name_and_extracted_actual_name_of_product(String searchString) throws InterruptedException {
//        webDriver.findElement(By.xpath("//input[@type='search']")).sendKeys(searchString);
//        Thread.sleep(2000);
//        landingPageProductName = webDriver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
//        System.out.println(landingPageProductName+" is extracted from homePage");
//
//    }
//
//    @Then("User searched for {string} short name in offers page")
//    public void user_searched_for_same_short_name_in_offers_page_to_check_if_product_exists(String searchString) throws InterruptedException {
//        webDriver.findElement(By.linkText("Top Deals")).click();
//        Set<String> windowHandles = webDriver.getWindowHandles();
//        Iterator<String> windowIterator = windowHandles.iterator();
//        String parentWindow = windowIterator.next();
//        String childWindow = windowIterator.next();
//
//        webDriver.switchTo().window(childWindow);
//
//        webDriver.findElement(By.xpath("//input[@type='search']")).sendKeys(searchString);
//        Thread.sleep(2000);
//        offerPageProductName = webDriver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
//        System.out.println(offerPageProductName+" is extracted on offers page");
//    }
//
//    @Then("validate product name in offers page matches with Landing page.")
//    public void validateMatches(){
//        Assert.assertEquals(landingPageProductName,offerPageProductName);
//        webDriver.close();
//    }
//}