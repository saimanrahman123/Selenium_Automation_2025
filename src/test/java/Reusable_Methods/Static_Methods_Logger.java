package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Static_Methods_Logger {

        //method to click on any element
        public static void clickMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
            //define explicit wait here
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
                status.log(LogStatus.PASS, "Succesfully clicked on " + elementName);
            } catch (Exception e) {
                System.out.println("Unable to click on element: " + elementName + " " + e);
                status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
            }
        }//end of clickMethod

        //method to click on any element by index
        public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName, ExtentTest Status) {
            //define explicit wait here
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
                Status.log(LogStatus.PASS, "Succesfully clicked on " + elementName);
            } catch (Exception e) {
                System.out.println("Unable to click on element: " + elementName + " " + e);
                Status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
            }
        }//end of clickMethodByIndex

        //method to send keys to any element
        public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest status) {
            //define explicit wait here
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
                status.log(LogStatus.PASS, "Unable to click on element " + elementName);
            } catch (Exception e) {
                System.out.println("Unable to send keys to element: " + elementName + " " + e);
                status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
            }
        }//end of sendKeysMethod
    public static void sendKeysMethodByIndex(WebDriver driver, String xpath, int index, String userValue, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath)));
            elements.get(index).sendKeys(userValue);
            status.log(LogStatus.PASS, "Unable to click on element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to send keys to element: " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
        }
    }//end of sendKeysMethod

       // method to return a value from any element using getText

    public static String getTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest Status) {

        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            Status.log(LogStatus.PASS, "Unable to click on element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            Status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
        }//end of get text method

    public static WebDriver getChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        WebDriver driver = new ChromeDriver(options);
        return driver;
    }//end of getChromeDriverWithOptions


        public static void SelectByVisibleTextMethod(WebDriver driver, String xpath, String visibleText, String elementName) {
            //define the explicit wait here
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                Select dropdown = new Select(wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))));
                dropdown.selectByVisibleText(visibleText);
                System.out.println("text was selected " + dropdown);

            } catch (Exception e) {
                System.out.println("Unable to select by visible text on element: " + elementName + " " + e);
            }
        }//end of SelectByVisibleTextMethod

    public static void switchToNewTabMethod(WebDriver driver, int tabIndex, String elementName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            //switch to the new tab
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(tabIndex));
        } catch (Exception e) {
            System.out.println("Unable to switch to new tab for element: " + elementName + " " + e);
        }
    }//end of switchtoTabsmethod

    public static void navigateToWebsite(WebDriver driver, String url, String elementName) {
        try {
            driver.navigate().to(url);
        } catch (Exception e) {
            System.out.println("Unable to navigate to website for element: " + elementName + " " + e);
        }
    }//end of navigatetowebsite

    public static void scrollintoView(WebDriver driver, String xpath, String elementname) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            WebElement scrollview = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            jse.executeScript("arguments[0].scrollIntoView(true);");
        } catch (Exception e) {
            System.out.println("unable to scroll into element " + elementname + " " + e);
        }

    }//end of scrollview method

    //this is another jse method to scroll up, down, left, and right
    public static void scrollByPixelMethod(WebDriver driver, String elementName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("scroll(0,400);");
        } catch (Exception e) {
            System.out.println("Unable to scroll down due to exception " + e);
        }//end of catch block
    }//end of scroll by pixel method

    //method to getText by index
    public static String getTextMethodByIndex(WebDriver driver, String xpath, int index, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String ReturnValue = "";
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath)));
            ReturnValue = elements.get(index).getText();
            status.log(LogStatus.PASS, "Successfully retrieved text from element: " + elementName + " | Text: " + ReturnValue);
        } catch (Exception e) {
            System.out.println("Unable to get text from element: " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to retrieve text from element: " + elementName + " | Exception: " + e);
        }
        return ReturnValue;
    }//end of getTextByIndexMethod













}//end of main
//end of class

