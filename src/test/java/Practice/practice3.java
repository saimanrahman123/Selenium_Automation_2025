package Practice;

import org.openqa.selenium.WebDriver;

import static Reusable_Methods.Static_Methods.*;

public class practice3 {

    public static void main(String[] args) {
        WebDriver driver = getChromeDriver();
        navigateToWebsite(driver, "https://www.google.com", "navigate");
        clickMethodByIndex(driver, "//*[@class='gb_Z']", 0, "click on gmail");
    }
}