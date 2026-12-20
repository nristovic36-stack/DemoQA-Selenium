package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UploadDownloadPage {

    WebDriver driver;

    public UploadDownloadPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getDownloadButton() {
        return driver.findElement(By.id("downloadButton"));
    }

    public WebElement getUploadFileInput() {
        return driver.findElement(By.id("uploadFile"));
    }

    public WebElement getUploadedFilePath() {
        return driver.findElement(By.id("uploadedFilePath"));
    }

    //-----------------------

    public void clickOnDownloadButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", getDownloadButton());
    }

    public void uploadFile(String filePath) {
        getUploadFileInput().sendKeys(filePath);
    }

    public String uploadedFilePathText() {
        return getUploadedFilePath().getText();
    }

}
