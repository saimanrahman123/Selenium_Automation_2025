package Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_WebElement_Mcalc {
    public static void main(String[] args) throws InterruptedException {
        //setup chromeoptions to maximized and incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized","incognito");
        WebDriver driver = new ChromeDriver(options);
        //navigate to mlcalc homepage
        driver.navigate().to("https://www.mlcalc.com");
        //wait a few seconds to normalize the automation speed
        Thread.sleep(3000);

        //clear and then enter a new purchase price
        WebElement pRrice = driver.findElement(By.xpath("//*[@id='ma']"));
        pRrice.clear();
        pRrice.sendKeys("40000");






    }//end of main

}//end of class
