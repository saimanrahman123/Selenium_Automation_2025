package Action_items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Assignment4 {
    public static void main(String[] args) throws InterruptedException {
       //initialize the ChromeOptions
        ChromeOptions options = new ChromeOptions();
        //add the argument to ChromeOptions
        options.addArguments("start-maximized","incognito");
        //add headless argument to ChromeOptions
        //options.addArguments("headless");


        //initialize the webDriver
        WebDriver driver = new ChromeDriver(options);
        //Create arraylist of three doctors
        ArrayList <String> doctors = new ArrayList<>();
        doctors.add("Dentist");
        doctors.add("Cardiologist");
        doctors.add("Dermatologist");
        //loop through each doctor and search for the doctor
        for (int i = 0; i < doctors.size(); i++) {

            //navigate to webmd.com
            driver.navigate().to("https://www.webmd.com");
            Thread.sleep(2000);

            //Click on find a doctor
            driver.findElement(By.xpath("//*[text()='Find a Doctor']")).click();
            Thread.sleep(2000);
            //click on find providor by specialty
            driver.findElement(By.xpath("//*[text()='Find Providers by Specialty']")).click();
            Thread.sleep(2000);
            //click on view all
            driver.findElement(By.xpath("//*[text()=' View All ']")).click();
            //enter the doctor specialty on search field
            driver.findElement(By.xpath("//*[@id='searchkeywords_desktop']")).sendKeys(doctors.get(i));
            Thread.sleep(2000);
            //click on search button
            driver.findElements(By.xpath("//*[@class='webmd-icon-search']")).get(1).click();
            Thread.sleep(5000);
            //split the search results and print only the number
            String result = driver.findElement(By.xpath("//*[@class='count-txt']")).getText();
            String[] arrayResult = result.split(" ");
            //print only the number of search results
            System.out.println("The number of " + doctors.get(i) + " is " + arrayResult[0]);

        } //end of for loop
        driver.quit();

    }//end of main
}//end of class