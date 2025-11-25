package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_FindElements {
    public static void main(String[] args) throws InterruptedException {
        //ChromeOptions is a command that utilizes some preconditions for your Chrome browser/driver

        //initialize the ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximized argument to the chromeoption
        options.addArguments("start-maximized");
        //add incognito argument to the chromeoption
        options.addArguments("incognito");
        //add headless argument to the chromeoption
        //options.addArguments("headless");

        //define the webdriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);

        //navigate to uhc home page
        System.out.println("Navigating to UHC home page");
        driver.navigate().to("https://www.uhc.com");

        Thread.sleep(3000);

        //click on Shop Insurance link
        driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();
        //click on health insurance plans link
        //Thread.sleep(2000);
        driver.findElements(By.xpath("//*[text()='Health insurance plans']")).get(2).click();





    }//end of main
}//end of class
