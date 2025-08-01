package stepDefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjectsHelper.CheckoutPageHelper;
import pageObjectsHelper.PageObjectManager;
import testUtils.TestContext;

public class CheckoutPageStepDef {

    PageObjectManager pageObjectManager;
    CheckoutPageHelper checkoutPageHelper;

    private TestContext testContext;
    public CheckoutPageStepDef(TestContext testContext){
        this.testContext = testContext;
        this.checkoutPageHelper = testContext.pageObjectManager.getCheckoutPage();
    }


    @Then("User proceeds to Checkout Page and validate the {string} on checkout page")
//    @Then("^User proceeds to Checkout Page and validate the (.+) on checkout page$")
    public void proceeds_to_checkout(String searchString){
        String productName;
        // moved this line to constructor as is used in both the methods and dry
        // checkoutPageHelper= testContext.pageObjectManager.getCheckoutPage();
        checkoutPageHelper.checkoutItems();

        //need to proceed forward switch the window
//        List<HTMLTableCellElement> productsInCheckoutPage = checkoutPageHelper.findItemsByProductName();
////        List<Object> optionalProductNameList = productsInCheckoutPage.stream().
////                filter(x->x.toString().contains(searchString)).collect(Collectors.toList());
//        List<HTMLTableCellElement> filteredList = productsInCheckoutPage.stream().filter(x->x.getTextContent().contains(searchString)).collect(Collectors.toList());
//        Optional<String> optionalProductName = filteredList.stream().map(Node::getTextContent).filter(x->x.contains(searchString)).findFirst();
//        if(optionalProductName.isPresent()){
            productName = checkoutPageHelper.findItemsByProductName().split("-")[0].trim().replace("[\"\"","");
//        }
        System.out.println("productName extracted is "+ productName);
        // select find the name and extract the product
        Assert.assertEquals(productName,searchString);
    }

    @Then("User places the order")
    public void user_places_the_order(){
        Assert.assertTrue(checkoutPageHelper.verifyPlaceOrder());
    }

    @Then("User promo code {string} is applied")
    public void user_promo_code_is_applied(String promoCode) throws InterruptedException {
//        checkoutPageHelper= testContext.pageObjectManager.getCheckoutPage();
        Thread.sleep(3000);
        if(promoCode!=null || !promoCode.trim().isEmpty()){
            checkoutPageHelper.enterPromoCode(promoCode);
            checkoutPageHelper.clickPromoApply();
        }
        Assert.assertTrue(checkoutPageHelper.verifyPromoBtn());
    }

}
