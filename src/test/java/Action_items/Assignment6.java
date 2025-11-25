package Action_items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class Assignment6 {
    public static void main(String[] args) throws InterruptedException {


        //set up  Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("Start-Maximized");
        options.addArguments("Incognito");
        //initialize WebDriver
        WebDriver driver = new ChromeDriver(options);
        //create array lists for zip codes, policy start date, first name, last name, street address, dob, co first name, co last name
        ArrayList<String> zipCode = new ArrayList<>();
        zipCode.add("11218");
        zipCode.add("11219");
        //create array list for policy start date
        ArrayList<String>  policyStart = new ArrayList<>();
        policyStart.add("2024-07-01");
        policyStart.add("2024-08-01");
        //create array list for first name
        ArrayList<String>  firstName = new ArrayList<>();
        firstName.add("John");
        firstName.add("David");
        //create array list for last name
        ArrayList<String>  lastName = new ArrayList<>();
        lastName.add("Doe");
        lastName.add("Smith");
        //create array list for street address
        ArrayList<String> StreetAdd = new ArrayList<>();
        StreetAdd.add("1234 5th Ave");
        StreetAdd.add("5678 6th Ave");
        //create array list for date of birth
        ArrayList<String>  dob = new ArrayList<>();
        dob.add("01/15/1985");
        dob.add("02/20/1990");
        //create array list for co first name
        ArrayList<String> coFirstName = new ArrayList<>();
        coFirstName.add("Jane");
        coFirstName.add("Emily");
        //create array list for co last name
        ArrayList<String> coLastName = new ArrayList<>();
        coLastName.add("Doe");
        coLastName.add("Johnson");
        //loop through each set of data
        for (int i = 0; i < zipCode.size(); i++) {
            //add all the variables
            String zip = zipCode.get(i);
            String policy = policyStart.get(i);
            String fName = firstName.get(i);
            String lName = lastName.get(i);
            String address = StreetAdd.get(i);
            String birthDate = dob.get(i);
            String coFName = coFirstName.get(i);
            String coLName = coLastName.get(i);
            //navigate to state farm home page
            driver.navigate().to("https://www.statefarm.com/");
            //wait 2 seconds
            Thread.sleep(2000);

            //use try and catch method to handle clicking on 'get a quote' tab exceptions
            try {
                //click on get a quote tab
                driver.findElements(By.xpath("//*[@class='-oneX-header-top-menu-btn ']")).get(1).click();
            } catch (Exception e) {
                System.out.println("Unable to click on get a quote tab " + e);
            }//end of try catch

            //use try and catch method to handle clicking on product dropdown exceptions
            try {
                //click on product dropdown
                WebElement productDropDown = driver.findElement(By.xpath("//*[@id='product-select1']"));
                Select slectProduct = new Select(productDropDown);
                slectProduct.selectByVisibleText("Homeowners");
            } catch (Exception e) {
                System.out.println("Unable to select product from dropdown " + e);
            }//end of try catch

            //enter zip code
            try {
                WebElement zipCodeField = driver.findElement(By.xpath("//*[@id='quote-main-zip-code-input1']"));
                zipCodeField.clear();
                zipCodeField.sendKeys(zip);
            } catch (Exception e) {
                System.out.println("Unable to enter zip code " + e);
            }//end of try catch

            //click on start quote button
            try {
                driver.findElement(By.xpath("//*[text()='Start a quote']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on start quote button " + e);
            }//end of try catch

            //enter policy start date
            try {
                WebElement policyStartDate = driver.findElement(By.xpath("//*[@id='policyStartDate-id']"));
                policyStartDate.clear();
                policyStartDate.sendKeys(policy);
            } catch (Exception e) {
                System.out.println("Unable to enter policy start date " + e);
            }//end of try catch

            //enter street address
            try {
                WebElement streetAddress = driver.findElement(By.xpath("//*[@id='insuredStreet1-id']"));
                streetAddress.clear();
                streetAddress.sendKeys(address);
            } catch (Exception e) {
                System.out.println("Unable to enter street address " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[text()='Continue']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            }//end of try catch

            //enter total square feet
            try {
                WebElement totalSqFeet = driver.findElement(By.xpath("//*[@id='squareFootage-id']"));
                totalSqFeet.click();
                totalSqFeet.sendKeys("2500");
            } catch (Exception e) {
                System.out.println("Unable to enter total square feet " + e);
            }//end of try catch

            //enter year built in search field
            try {
                WebElement yearBuilt = driver.findElement(By.xpath("//*[@id='yearBuilt-id']"));
                yearBuilt.click();
                yearBuilt.sendKeys("2500");
            } catch (Exception e) {
                System.out.println("Unable to enter year built " + e);
            }//end of try catch

            //select fire protection from dropdown
            try {
                WebElement fireProtection = driver.findElement(By.xpath("//*[@id='fireProtectionArea-id']"));
                Select dropmenu = new Select(fireProtection);
                dropmenu.selectByVisibleText("BUFFALO CITY");
            } catch (Exception e) {
                System.out.println("Unable to select fire protection from dropdown " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[class='px38']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            }//end of try catch

            //enter the year of roof installed
            try {
                WebElement roofInstalled = driver.findElement(By.xpath("//*[@id='yearRoofInstalled-id']"));
                roofInstalled.click();
                roofInstalled.sendKeys("2019");
            } catch (Exception e) {
                System.out.println("Unable to enter year of roof installed " + e);
            }//end of try catch

            //capture the cost to replace the home
            try {
              driver.findElement(By.xpath("//*[contains(@class,'-oneX-heading--h1')]")).getText();
            } catch (Exception e) {
                System.out.println("Unable to capture the cost to replace the home " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[class='px38']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            }//end of try catch

            //enter first name
            try {
                ArrayList <WebElement> NameField = new ArrayList<>(driver.findElements(By.xpath("//*[class=-oneX-textfield--floating-input]")));
                //enter first name
                NameField.get(0).sendKeys(fName);
                //enter last name
                NameField.get(2).sendKeys(lName);
                //enter date of birth
                NameField.get(3).sendKeys(birthDate);
                //enter email address
                NameField.get(5).sendKeys("saimanprobir@gmail.com");

            } catch (Exception e) {
                System.out.println("Unable to enter first name " + e);
            }//end of try catch

            //click on i have read and agree checkbox
            try {
                driver.findElement(By.xpath("//*[@for='consumerReportConsent-id']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on i have read and agree checkbox " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[text()='Continue']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            } //end of try catch

            //enter number of household members
            try {
                WebElement householdMembers = driver.findElement(By.xpath("//*[@id='numberOfResidents-id']"));
                householdMembers.click();
                householdMembers.sendKeys("3");
            } catch (Exception e) {
                System.out.println("Unable to enter number of household members " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[text()='Continue']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            }//end of try catch

            //enter co first name
            try {
                ArrayList <WebElement> coNameField = new ArrayList<>(driver.findElements(By.xpath("//*[class=-oneX-textfield--floating-input]")));
                //enter co first name
                coNameField.get(0).sendKeys(coFName);
                //enter co last name
                coNameField.get(1).sendKeys(coLName);
                //enter co date of birth
                coNameField.get(2).sendKeys("03251988");
            } catch (Exception e) {
                System.out.println("Unable to enter co first name " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[text()='Continue']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            }//end of try catch

            //enter years of insurance history
            try {
                WebElement insurancehistory = driver.findElement(By.xpath("//*[@id='yearsWithPriorCarrier-id']"));
                insurancehistory.click();
                insurancehistory.sendKeys("3");
            } catch (Exception e) {
                System.out.println("Unable to enter years of insurance history " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[text()='Continue']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            }//end of try catch

            //click on no for losses or injury
            try {
                driver.findElement(By.xpath("//*[@for='for='anyApplicantPriorLoss-id-1']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on no for losses or injury " + e);
            }//end of try catch

            //click on continue button
            try {
                driver.findElement(By.xpath("//*[text()='Continue']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on continue button " + e);
            }//end of try catch

            //print out homeowners quote price
            try {
                String results = driver.findElement(By.xpath("//*[contains(@class,'-oneX-row')]")).getText();
                System.out.println("Homeowners quote price is: " + results);
            } catch (Exception e) {
                System.out.println("Unable to print out homeowners quote price " + e);
            }//end of try catch

        }//end of for loop
        driver.quit();
    }//end of main
}//end of class

