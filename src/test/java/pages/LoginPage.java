package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By loginLink = By.xpath("//a[contains(text(),'Log')]");
    By email = By.xpath("//*[@id=\"loginEmail\"]");
    By password = By.xpath("//*[@id=\"inputPasswordAuth\"]");
    By loginButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    public void enterEmail(String userEmail) {
        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterPassword(String userPassword) {
        driver.findElement(password).sendKeys(userPassword);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void login(String userEmail, String userPassword) throws Exception {
        clickLoginLink();
        enterEmail(userEmail);
        enterPassword(userPassword);
        clickLoginButton();
        Thread.sleep(2000);
    }
}