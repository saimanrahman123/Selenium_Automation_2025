package Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T1_SelectStatement {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator home page
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2500);
        //select december from the start month dropdown
        WebElement startMonth = driver.findElement(By.xpath("//*[contains(@name,'start_month')]"));
        Select dropdown = new Select(startMonth);
        //select  by visible text
        //dropdown.selectByVisibleText("Dec");
        //select by index
        //dropdown.selectByIndex(11);
        //select by value
        dropdown.selectByValue("12");


    }//end of main
}//end of class
