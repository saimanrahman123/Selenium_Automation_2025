package Day6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_GetTitle {
    public static void main(String[] args) {
        //initial the wenDriver
        WebDriver driver = new ChromeDriver();
        //navigate to google home page
        driver.navigate().to("https://www.google.com");
        //maximize the driver
        driver.manage().window().maximize();
        //capture the title of the page
        String actualTitle = driver.getTitle();
        //System.out.println("Actual Title of the page is: " + actualTitle);
        //verify the actual tiel matches expected google
        if(actualTitle.equals("Google")){
            System.out.println("Title matches as expected");
        }else{
            System.out.println("Title doesn't match. Actual title is: " + actualTitle);
        }




    }//end of main
}//end of class
