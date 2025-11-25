package Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T2Extra {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //loop through the list of months using Arraylist by passing the list values in your xpath text
        ArrayList<String> monthslist = new ArrayList<>();
        monthslist.add("January");
        monthslist.add("February");
        monthslist.add("March");
        monthslist.add("April");
        monthslist.add("May");

        for (int i = 0; i < monthslist.size(); i++) {
            //navigate to the website
            driver.navigate().to("https://www/mortgagecalculator.org");
            Thread.sleep(2500);
            //select december from the start month dropdown
            driver.findElement(By.xpath("//*[contains(name, 'start_month')]")).click();
            driver.findElement(By.xpath("//*[text()='" + monthslist.get(i)+"']")).click();
            Thread.sleep(2500);

        }
    }//end of main
}//end of class
