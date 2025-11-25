package Action_items8;

import Reusable_Methods.Annotation_Methods;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import static Reusable_Methods.Static_Methods_Logger.*;
public class Assignment8_Part1 extends Annotation_Methods {
    @Test
    public void TC1_UHC_Insurance() throws InterruptedException {
        //navigate to UHC insurance homepage
        driver.navigate().to("https://www.uhc.com");
        //click on shop for plan
        clickMethod(driver, "//*[text()='Find a doctor']", "Find a doctor", logger);
        Thread.sleep(2000);
        //click on search as a guest
        clickMethodByIndex(driver, "//*[@class='cta--desktop-item ']", 3, "Search as a guest", logger);
        Thread.sleep(6000);
        //click on dental directory link
        clickMethodByIndex(driver, "//*[@class='sc-iugpza kDcyKX']", 2, "Dental directory", logger);
        Thread.sleep(3000);
        //click on medicaid plan
        clickMethodByIndex(driver, "//*[@class='sc-iugpza kDcyKX']", 3, "Medicaid plan", logger);
        Thread.sleep(3000);
        //enter street address
        sendKeysMethod(driver, "//*[@id='location']", "19 Elmwood Avenue, Buffalo, NY 14222", "Street address", logger);
        System.out.println("Entered street address");
        Thread.sleep(2000);
        //click on continue button
        Thread.sleep(3000);
        clickMethod(driver, "//*[text()='Continue']", "Continue button", logger);
        Thread.sleep(3000);
        //click on NY Community Plan Essential Plan Program
        clickMethodByIndex(driver, "//*[@class='sc-ifjxht fIHPez']", 0, "NY Community Plan Essential Plan Program", logger);
        Thread.sleep(3000);
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("scroll(0, 400)");
        //click on general dentist
        clickMethodByIndex(driver, "//*[@class='sc-iugpza kDcyKX']", 0 , "General dentist", logger);
        Thread.sleep(3000);
        jse.executeScript("scroll(0, 400)");
        //capture the first dentist phone number
        String phonenumber = getTextMethodByIndex(driver, "//*[@data-test-id='phone-number']", 0, "Phone number", logger);
        Thread.sleep(2000);
        System.out.println("The phone number of the first dentist is: " + phonenumber);
        Thread.sleep(2000);
    }//end of TC1_UHC_Insurance

}//end of class


