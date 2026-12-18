package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SidebarPage {

    WebDriver driver;
    List<WebElement> headerTexts;
    List<WebElement> expandedMenuItems;

    public SidebarPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getHeaderTexts() {
        return driver.findElements(By.className("header-text"));
    }

    public List<WebElement> getExpandedMenuItems() {
        return driver.findElements(By.cssSelector(".menu-list li span"));
    }

    //-----------------------

    public void clickOnHeader(String headerName) {
        for (int i = 0; i < getHeaderTexts().size(); i++) {
            if (getHeaderTexts().get(i).getText().trim().equals(headerName)) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", getHeaderTexts().get(i));
                js.executeScript("arguments[0].click();", getHeaderTexts().get(i));
                break;
            }
        }
    }

    public void clickOnMenuItem(String itemName) {
        for (int i = 0; i < getExpandedMenuItems().size(); i++) {
            if (getExpandedMenuItems().get(i).getText().trim().equals(itemName)) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", getExpandedMenuItems().get(i));
                js.executeScript("arguments[0].click();", getExpandedMenuItems().get(i));
                break;
            }
        }
    }

}