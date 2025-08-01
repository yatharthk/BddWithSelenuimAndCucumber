package testUtils;

import org.openqa.selenium.WebDriver;

import java.util.Iterator;
import java.util.Set;

public class GenericUtils {
    WebDriver webDriver;

    public GenericUtils(WebDriver webDriver){
        this.webDriver=webDriver;
    }

    public void switchWindowToChild(){
        Set<String> windowHandles = webDriver.getWindowHandles();
        Iterator<String> windowIterator = windowHandles.iterator();
        String parentWindow = windowIterator.next();
        String childWindow = windowIterator.next();
        webDriver.switchTo().window(childWindow);
    }

}
