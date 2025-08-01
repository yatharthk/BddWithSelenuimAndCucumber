package pageObjectsHelper;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {

    private WebDriver webDriver;
    public LandingPageObjectHelper landingPage;
    public OfferPageHelper offerPage;
    public CheckoutPageHelper checkoutPage;

    public PageObjectManager(WebDriver webDriver){
        this.webDriver= webDriver;
    }

    public LandingPageObjectHelper getLandingPage(){
        landingPage = new LandingPageObjectHelper(webDriver);
        return landingPage;
    }

    public OfferPageHelper getOfferPage(){
        offerPage = new OfferPageHelper(webDriver);
        return offerPage;
    }

    public CheckoutPageHelper getCheckoutPage(){
        checkoutPage = new CheckoutPageHelper(webDriver);
        return checkoutPage;
    }
}
