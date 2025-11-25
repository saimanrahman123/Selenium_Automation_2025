package Action_items8;

import Reusable_Methods.Annotation_Methods;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import static Reusable_Methods.Static_Methods_Logger.*;
public class Assignment8_Part2 extends Annotation_Methods {
    @Test ()
    public void TC1_FidelisCare() throws InterruptedException {

        //navigate to fideliscare
        driver.navigate().to("https://www.fideliscare.org");
    clickMethod(driver, "//*[@id='root-2']","providers", logger);
    Thread.sleep(3000);
    //click on providers button by index

    clickMethodByIndex(driver, "//*[@class='btn btn-primary']",2,"providers", logger);
//scroll down by 400 pixels
    JavascriptExecutor jse = (JavascriptExecutor) driver;
    jse.executeScript("scroll(0, 400)");
    //click on log in button by index

    clickMethodByIndex(driver, "//*[@class='btn btn-outline-primary btn-show link-external']",0,"Log in", logger);
    //switch to new tab

    switchToNewTabMethod(driver, 1,"Login");
    Thread.sleep(3000);
    //enter username
    sendKeysMethod(driver, "//*[@id='username']", "saimanr123", "username", logger);
    Thread.sleep(3000);
    //enter password
    sendKeysMethod(driver, "//*[@id='password']", "Computer123", "password", logger);
    //click on login button
    clickMethod(driver, "//*[@id='btnSubmitLogin']","login button", logger);
    //get text of error message
    String loginerror = getTextMethod(driver, "//*[@id='loginError']","Login error message", logger);
    System.out.println("Login error message: " + loginerror);
    Thread.sleep(3000);

    }//end of fideliscare


}//end of class
