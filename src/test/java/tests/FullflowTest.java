package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.FileUploadPage;
import pages.HomePage;
import pages.LoginPage;

public class FullflowTest extends BaseClass {

    @Test
    public void verifyFullFlow() throws Exception {

        // Login
        LoginPage lp = new LoginPage(driver);

        lp.login("deepikammarayyor@gmail.com", "Deepika@123");

        System.out.println("Login Successful");

        // Go to Home Page
        driver.get("https://www.ilovepdf.com/");

        // Home Page Verification
        HomePage hp = new HomePage(driver);

        String title = hp.getTitle();
        System.out.println("Title: " + title);

        Assert.assertTrue(title.contains("iLovePDF"));
         Thread.sleep(2000);

        int links = hp.getLinkCount();
        System.out.println("Total Links: " + links);

        Assert.assertTrue(links > 0);

        // PDF to Word
        hp.clickPdfToWord();

        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("pdf_to_word"));

        // Upload File
        FileUploadPage fp = new FileUploadPage(driver);

        fp.uploadFile("D:\\DEEPIKA\\selenium.pdf");

        System.out.println("File Uploaded Successfully");

        fp.clickConvert();

        System.out.println("Conversion Started");
    }
}