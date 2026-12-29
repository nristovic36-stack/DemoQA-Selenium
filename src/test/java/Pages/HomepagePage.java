package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomepagePage {

    WebDriver driver;

    public HomepagePage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public List<WebElement> getCards() {
        return driver.findElements(By.className("card-body"));
    }

    //-----------------------

    // Scroll to category card and click on it by name
    public void clickOnCard(String cardName) {
        for (int i = 0; i < getCards().size(); i++) {
            if (getCards().get(i).getText().trim().equals(cardName)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getCards().get(i));
                getCards().get(i).click();
                break;
            }
        }
    }





}
