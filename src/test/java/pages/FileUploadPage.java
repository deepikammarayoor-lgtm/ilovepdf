package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage {

    WebDriver driver;

    By uploadBtn =
            By.xpath("//input[@type='file']");

    By convertBtn =
            By.id("processTask");

    public FileUploadPage(WebDriver driver) {
        this.driver = driver;
    }

    public void uploadFile(String path) throws Exception {

        driver.findElement(uploadBtn)
                .sendKeys(path);
        
        Thread.sleep(200);
    }

    public void clickConvert() throws Exception {

        driver.findElement(convertBtn).click();
        
        
    }
}