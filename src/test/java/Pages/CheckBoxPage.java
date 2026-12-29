package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckBoxPage {

    WebDriver driver;

    public CheckBoxPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public List<WebElement> getSwitchers() {
        return driver.findElements(By.className("rc-tree-switcher"));
    }

    public List<WebElement> getCheckBoxes() {
        return driver.findElements(By.className("rc-tree-checkbox"));
    }

    public List<WebElement> getTreeTitles() {
        return driver.findElements(By.className("rc-tree-title"));
    }

    public WebElement getResultMessage() {
        return driver.findElement(By.id("result"));
    }

    //-----------------------

    // Expand or collapse folder arrow by its name
    public void clickOnSwitcherByName(String name) {
        for (int i = 0; i < getTreeTitles().size(); i++) {
            if (getTreeTitles().get(i).getText().trim().equals(name)) {
                WebElement switcher = getSwitchers().get(i);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", switcher);
                switcher.click();
                break;
            }
        }
    }

    // Select or uncheck checkbox by folder or file name
    public void clickOnCheckBoxByName(String name) {
        for (int i = 0; i < getTreeTitles().size(); i++) {
            if (getTreeTitles().get(i).getText().trim().equals(name)) {
                WebElement checkbox = getCheckBoxes().get(i);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", checkbox);
                checkbox.click();
                break;
            }
        }
    }

    // Get text from the result message
    public String resultText() {
        return getResultMessage().getText();
    }



}
