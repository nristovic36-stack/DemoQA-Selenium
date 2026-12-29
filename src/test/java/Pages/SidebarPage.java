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


    public List<WebElement> getHeaderTexts() {
        return driver.findElements(By.className("header-text"));
    }

    public List<WebElement> getExpandedMenuItems() {
        return driver.findElements(By.cssSelector(".menu-list li span"));
    }

    //-----------------------

    public void clickOnHeader(String headerName) {
        for (int i = 0; i < getHeaderTexts().size(); i++) {
            if (getHeaderTexts().get(i).getText().equals(headerName)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getHeaderTexts().get(i));
                getHeaderTexts().get(i).click();
                break;
            }
        }
    }

    public void clickOnMenuItem(String itemName) {
        for (int i = 0; i < getExpandedMenuItems().size(); i++) {
            if (getExpandedMenuItems().get(i).getText().equals(itemName)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getExpandedMenuItems().get(i));
                getExpandedMenuItems().get(i).click();
                break;
            }
        }
    }


}
