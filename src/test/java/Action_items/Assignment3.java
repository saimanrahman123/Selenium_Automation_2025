package Action_items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment3 {
    public static void main(String[] args) throws InterruptedException {

        //initialize and define the webdriver
        WebDriver driver = new ChromeDriver();

        //navigate to website
        driver.navigate().to("https://search.brave.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        //enter the keyword lets say chips on search field
        driver.findElement(By.xpath("//*[@id='searchbox']")).sendKeys("chips");


        //click on search icon
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='submit-button']")).click();
        Thread.sleep(2000);

        //capture the results and print it
        String results = driver.findElement(By.xpath("//*-'[@class='results-summary']")).getText();
        System.out.println("Result is: " + results);



    }//end of main

}//end of class

