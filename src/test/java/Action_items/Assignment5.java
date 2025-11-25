package Action_items;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Assignment5 {
    public static void main(String[] args) throws InterruptedException {
        //setup chromeoptions to maximized and incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized","incognito");

        //initialize the webDriver
        WebDriver driver = new ChromeDriver(options);

        ArrayList<String> zipcode = new ArrayList<>();
        zipcode.add("11218");
        zipcode.add("11201");
        zipcode.add("11215");

        //loop through each zipcode and search for the zipcode
        for (int i = 0; i < zipcode.size(); i++) {


            //navigate to weightwatchers.com/us
            driver.navigate().to("https://www.weightwatchers.com/us");
            //add wait time
            Thread.sleep(2000);
            driver.findElements(By.xpath("//*[text() = 'Find a Workshop']")).get(0).click();

            //click on in person link
            driver.findElements(By.xpath("//*[@class='buttonText-0YATk']")).get(0).click();

            //add wait time
            Thread.sleep(3000);

            WebElement SearchField = driver.findElement(By.xpath("//*[@id='location-search']"));
            SearchField.clear();
            SearchField.sendKeys(zipcode.get(i));

            //click on search arrow
            driver.findElement(By.xpath("//*[@class='ww button primary cta-DyoKt']")).click();
            //add wait time
            Thread.sleep(3000);

            //call the scroll method
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("scroll(0,600)");
            //click on first search link
            ArrayList <WebElement> links = new ArrayList<>(driver.findElements(By.xpath("//*[@class='heading-oK8Ox']")));
            links.get(0).click();
            //add wait time
            Thread.sleep(3000);
            //capture the location name and print it
            String results = driver.findElement(By.xpath("//*[@class='address-FnT8k']")).getText();
            System.out.println("The location name for zipcode " + zipcode.get(i) + " is " + results);



            WebElement Workshop = driver.findElement(By.xpath("//*[contains(text(),'Upcoming In-Person Workshops')]"));
            jse.executeScript("arguments[0].scrollIntoView(true);",Workshop);

            //capture the schedule for upcoming workshops
            String schedule = driver.findElement(By.xpath("//*[@class='scheduleContainerMobile-ps6Rm']")).getText();
            System.out.println("Schedule is: " + schedule);

        }//end of for loop
        driver.quit();
        




    }//end of main

}//end of class
