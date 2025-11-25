package Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_Dropdown_Xpath_Click {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator home page
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2500);
        //select december from the start month dropdown
        driver.findElement(By.xpath("//*[contains(name, 'start_month')]")).click();
        driver.findElement(By.xpath(""));


    }//end of main
}//end of class
