package Action_items;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import static Reusable_Methods.Static_Methods.*;

public class Assignment7 {
    WebDriver driver;

    @BeforeSuite
    public void setupDriver() {
        driver = getChromeDriver();
    } //end of setup driver


    @Test(priority = 1)
    public void loantype() throws InterruptedException {
        navigateToWebsite(driver, "https://www.mortgagecalculator.org/", "mortgage calculator");

        scrollintoView(driver, "//*[@name='param[milserve]']", "Loan");
        Thread.sleep(3000);
        SelectByVisibleTextMethod(driver, "//*[@name='param[milserve]']", "FHA", "loan type");
        Thread.sleep(3000);
    }//end of TC1
    @Test(priority = 2)
    public void providers() throws InterruptedException {
        navigateToWebsite(driver, "https://www.fideliscare.org/", "fidelis website");
        clickMethod(driver, "//*[@id='root-2']", "providers");
        Thread.sleep(3000);
        clickMethodByIndex(driver, "//*[@class='btn btn-primary']", 2, "providers");
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("scroll(0, 400)");

        clickMethodByIndex(driver, "//*[@class='btn btn-outline-primary btn-show link-external']", 0, "Log in");
        switchToNewTabMethod(driver, 1, "Login");
        getTextMethod(driver, "//*[@id='loginError']", "Login");
        Thread.sleep(3000);

    }//end of TC2

    @AfterSuite
    public void quitDriver() {
        driver.quit();
    }//end of quit driver


}//end of class
