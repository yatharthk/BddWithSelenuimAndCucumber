package pageObjectsHelper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPageObjectHelper {

    WebDriver webDriver;
    By search = By.xpath("//input[@type='search']");
    By productName = By.cssSelector("h4.product-name");
    private By topDeals = By.linkText("Top Deals");

    By quantityIncrement = By.cssSelector(".increment");
    By addToCartBtn = By.cssSelector(".product-action button");


    public LandingPageObjectHelper(WebDriver webDriver){
        this.webDriver = webDriver;
    }



    public void searchItem(String searchString){
        webDriver.findElement(search).sendKeys(searchString);
    }

    public void getSearchText(){
       webDriver.findElement(productName).getText();
    }

    public String getProductName(){
        return webDriver.findElement(productName).getText();
    }

    public void selectTopDealsPage(){
        webDriver.findElement(topDeals).click();
    }

    public void addQuantity(String quantity) {
        int count = Integer.parseInt(quantity);
        while(count-1>0){
            webDriver.findElement(quantityIncrement).click();
            count--;
        }
    }

    public void addToCart(){
        webDriver.findElement(addToCartBtn).click();
    }
}
