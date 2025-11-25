package Reusable_Methods;


import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class Annotation_Methods {


        //initialize all the global variables needed for the annotations methods
        public static WebDriver driver;
        public static ExtentReports reports;
        public static ExtentTest logger;


        @BeforeSuite
        public void setUpSuite() {
            //initialize the driver here
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            //define the extent reports here
            reports = new ExtentReports("src/html_reports/AutomationReport.html", true);
        }//end of setUpSuite

        @AfterSuite
        public void postActions() {
            //quit the driver here
            driver.quit();
            //we need to end the logger/status for all test
            reports.endTest(logger);
            //write everything to the report
            reports.flush();
        }//end of postActions

        @BeforeMethod //this will run before each @Test annotation
        public void captureTestName(Method methodName) {
            //this method will capture the test name before every @Test annotation method
            logger = reports.startTest(methodName.getName());
        }//end of captureTestName

    }//end of class
