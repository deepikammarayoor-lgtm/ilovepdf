package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;

public class HomeTest extends BaseClass {

    @Test
    public void verifyHomePage() throws Exception {

        HomePage obj = new HomePage(driver);

        // Title Verification
        String actualTitle = obj.getTitle();
        System.out.println("Title: " + actualTitle);

        Assert.assertTrue(actualTitle.contains("iLovePDF"));

        // Link Count
        int totalLinks = obj.getLinkCount();
        System.out.println("Total Links: " + totalLinks);

        Assert.assertTrue(totalLinks > 0);

        // Click PDF to Word Converter
        obj.clickPdfToWord();
        

        // URL Verification
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("pdf_to_word"));
    }
}