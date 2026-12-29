package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SidebarPage {

    WebDriver driver;

    public SidebarPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public List<WebElement> getHeaderTexts() {
        return driver.findElements(By.className("header-text"));
    }

    public List<WebElement> getExpandedMenuItems() {
        return driver.findElements(By.cssSelector(".menu-list li span"));
    }

    //-----------------------

    // Scroll to main sidebar category and click on it
    public void clickOnHeader(String headerName) {
        for (int i = 0; i < getHeaderTexts().size(); i++) {
            if (getHeaderTexts().get(i).getText().trim().equals(headerName)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getHeaderTexts().get(i));
                getHeaderTexts().get(i).click();
                break;
            }
        }
    }

    // Scroll to sidebar sub-item and click on it
    public void clickOnMenuItem(String itemName) {
        for (int i = 0; i < getExpandedMenuItems().size(); i++) {
            if (getExpandedMenuItems().get(i).getText().trim().equals(itemName)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getExpandedMenuItems().get(i));
                getExpandedMenuItems().get(i).click();
                break;
            }
        }
    }



}
