package stepDefinitions;

import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.testng.Assert;
import pageObjectsHelper.LandingPageObjectHelper;
import pageObjectsHelper.OfferPageHelper;
import testUtils.GenericUtils;
import testUtils.TestContext;

import java.util.Iterator;
import java.util.Set;

public class OffersPageStepDef {
    private String offerPageProductName;

    private TestContext testContext;
    public OffersPageStepDef(TestContext testContext){
        this.testContext = testContext;
    }

    @Then("User searched for {string} short name in offers page")
//    @Then("^User searched for (.+) short name in offers page$")
    public void user_searched_for_same_short_name_in_offers_page_to_check_if_product_exists(String searchString) throws InterruptedException {
//        testContext.webDriver.findElement(By.linkText("Top Deals")).click();
        switchToOffersPage();

//        testContext.webDriver.findElement(By.xpath("//input[@type='search']")).sendKeys(searchString);
//        OfferPageHelper offerPageHelper = new OfferPageHelper(testContext.webDriver);

        OfferPageHelper offerPageHelper = testContext.pageObjectManager.getOfferPage();
        offerPageHelper.searchItem(searchString);
        Thread.sleep(2000);
//        offerPageProductName = testContext.webDriver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
        offerPageProductName = offerPageHelper.getProductName();
        System.out.println(offerPageProductName+" is extracted on offers page");
    }

    @Then("validate product name in offers page matches with Landing page.")
    public void validateMatches(){
        System.out.println("landing page prod name ="+testContext.landingPageProductName);
        System.out.println(offerPageProductName);
        Assert.assertEquals(testContext.landingPageProductName,offerPageProductName);
//        testContext.webDriver.close();
    }

    private void switchToOffersPage() {
        //check if this page is not already open
        if (!testContext.webDriver.getCurrentUrl().equals("https://rahulshettyacademy.com/seleniumPractise/#/offers")) {
            //testContext.webDriver.findElement(By.linkText("Top Deals")).click();
//            LandingPageObjectHelper helper = new LandingPageObjectHelper(testContext.webDriver);
//            helper.selectTopDeals();

            LandingPageObjectHelper helper = testContext.pageObjectManager.getLandingPage();
            helper.selectTopDealsPage();

//            Set<String> windowHandles = testContext.webDriver.getWindowHandles();
//            Iterator<String> windowIterator = windowHandles.iterator();
//            String parentWindow = windowIterator.next();
//            String childWindow = windowIterator.next();
//
//            testContext.webDriver.switchTo().window(childWindow);

//            GenericUtils genericUtils = new GenericUtils(testContext.webDriver);
//            genericUtils.switchWindowToChild();

            //after providing it to textContext class
            testContext.genericUtils.switchWindowToChild();
        }
    }
}
