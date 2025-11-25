package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T1_DataDriven {
    public static void main(String[] args) {

        //initialize Arraylist for sports
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Baseball");
        sports.add("Football");
        sports.add("Tennis");
        sports.add("Cricket");

        //define the webdriver here. Note: dont place it inside the loop
        WebDriver driver = new ChromeDriver();
        //create a for loop to iterate through the entire sports Arraylist
        for (int i = 0; i < sports.size(); i++) {
            //navigate to bing website
            driver.navigate().to("https://www.bing.com");
            driver.manage().window().maximize(); //optional
            //enter  the keyword from the sports Arraylist on the search field
            driver.findElement(By.xpath("//*[@name='q']")).sendKeys(sports.get(i));

            //submit the search field
            driver.findElement(By.xpath("//*[@id='search_icon']")).submit();
        }
    }
    //end of main
}// end of class
