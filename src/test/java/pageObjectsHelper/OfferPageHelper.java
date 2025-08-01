package pageObjectsHelper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OfferPageHelper {
    private WebDriver webDriver;

    public OfferPageHelper(WebDriver webDriver){
        this.webDriver = webDriver;
    }

    private By search = By.xpath("//input[@type='search']");
    private By productName = By.cssSelector("tr td:nth-child(1)");


    public void searchItem(String searchText){
        webDriver.findElement(search).sendKeys(searchText);
    }

    public String getProductName(){
        return webDriver.findElement(productName).getText();
    }


}
