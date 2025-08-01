package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjectsHelper.LandingPageObjectHelper;
import pageObjectsHelper.PageObjectManager;
import testUtils.TestContext;

public class LandingPageStepDef {
//    public static final int DEFAULT_WAIT=10;
    PageObjectManager pageObjectManager;
    LandingPageObjectHelper helper;

    private TestContext testContext;
    public LandingPageStepDef(TestContext testContext){
        this.testContext = testContext;
        helper = testContext.pageObjectManager.getLandingPage();

    }


    @Given("User is on GreenCart Landing Page")
     public void user_is_on_green_cart_landing_page() {

//        System.setProperty("webdriver.chrome.driver","C:\\chromedriver\\chromedriver-win64/chromedriver.exe");
//        testContext.webDriver = new ChromeDriver();
//        testContext.webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(DEFAULT_WAIT));
//        testContext.webDriver.manage().window().maximize();
//        testContext.webDriver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

    }

    @When("User search with short name {string} and extracted  actual name of Product")
//    @When("^User search with short name (.+) and extracted  actual name of Product$")
    public void user_search_with_short_name_and_extracted_actual_name_of_product(String searchString) throws InterruptedException {
//        testContext.webDriver.findElement(By.xpath("//input[@type='search']")).sendKeys(searchString);

//        1. ********************
//        LandingPageObjectHelper helper = new LandingPageObjectHelper(testContext.webDriver);
//        helper.searchItem(searchString);

//        2. ****************************
//        pageObjectManager = new PageObjectManager(testContext.webDriver);
//        LandingPageObjectHelper helper = pageObjectManager.getLandingPage();
//        helper.searchItem(searchString);
//
//      3. *****************
//        LandingPageObjectHelper helper = testContext.pageObjectManager.getLandingPage();
//        helper.searchItem(searchString);

//        4.************** //moved landingPageObjectHelper assignment  to constructor
            helper.searchItem(searchString);

        Thread.sleep(2000);

//        testContext.landingPageProductName = testContext.webDriver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
        testContext.landingPageProductName = helper.getProductName().split("-")[0].trim();
        System.out.println(testContext.landingPageProductName+" is extracted from homePage");
    }

    @When("User add {string} of the selected product to cart")
    public void selectQuantityOfProductsOnLandingPage(String quantity){
//        LandingPageObjectHelper helper = testContext.pageObjectManager.getLandingPage();
        System.out.println("quantity to select is"+quantity);
        helper.addQuantity(quantity);
        System.out.println("Adding to cart");
        helper.addToCart();
    }
}
