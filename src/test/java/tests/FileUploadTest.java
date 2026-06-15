package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.FileUploadPage;
import pages.HomePage;

public class FileUploadTest extends BaseClass {

    @Test
    public void uploadAndConvertPDF() throws Exception {

        HomePage hp = new HomePage(driver);
        hp.clickPdfToWord();

        FileUploadPage fp =
                new FileUploadPage(driver);

        fp.uploadFile(
                "D:\\DEEPIKA\\selenium.pdf");

        fp.clickConvert();
    }
}