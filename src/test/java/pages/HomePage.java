package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;

    By pdfToWord = By.xpath("(//a[contains(@href,'pdf_to_word')])[1]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public int getLinkCount() {
        return driver.findElements(By.tagName("a")).size();
    }

    public void clickPdfToWord() throws Exception {

        WebElement element = driver.findElement(pdfToWord);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
        
        Thread.sleep(2000);
    }
}