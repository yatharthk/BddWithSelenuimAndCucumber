package pageObjectsHelper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class CheckoutPageHelper {

    WebDriver webDriver;
    By cartIcon = By.cssSelector("img[alt='Cart']");
    By checkOutButton = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
    By placeOrder = By.xpath("//button[contains(text(),'Place Order')]");
//    By promoBtn = By.className("promoBtn");
    By promoBtn = By.cssSelector(".promoBtn");
    By className = By.className("product-name");
    By inputPromoCode = By.xpath("//input[@type='text']");


    public CheckoutPageHelper(WebDriver webDriver){
        this.webDriver = webDriver;
    }



    public void checkoutItems(){
        webDriver.findElement(cartIcon).click();
        webDriver.findElement(checkOutButton).click();
    }

    public boolean verifyPromoBtn(){
        System.out.println("current url is "+webDriver.getCurrentUrl());
        return webDriver.findElement(promoBtn).isDisplayed();
    }

    public boolean verifyPlaceOrder(){
        return webDriver.findElement(placeOrder).isDisplayed();
    }

    public String findItemsByProductName(){
//        List<HTMLTableCellElement> elementList = (List<HTMLTableCellElement>) webDriver.findElement(className);
//        System.out.println(elementList);
//        return elementList;
        return webDriver.findElement(className).getText();
    }

    public void clickPromoApply() {
        webDriver.findElement(inputPromoCode).click();
    }

    public void enterPromoCode(String promoCode) {
        webDriver.findElement(inputPromoCode).sendKeys(promoCode);
    }
}
