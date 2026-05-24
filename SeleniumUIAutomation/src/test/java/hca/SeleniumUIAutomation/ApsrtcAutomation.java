package hca.SeleniumUIAutomation;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ApsrtcAutomation {

    WebDriver driver;
    Actions actions;
    WebDriverWait wait;

    String root;
    String testDataFile;

    ReadPropertiesUtility propUtil;

    // Constructor
    public ApsrtcAutomation() {

        driver = new ChromeDriver();

        actions = new Actions(driver);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        root = System.getProperty("user.dir");

        testDataFile = root + "\\TestData\\ApsrtcData.properties";

        propUtil = new ReadPropertiesUtility(testDataFile);
    }

    @Before
    public void launchApplication() throws IOException {

        System.out.println("Session ID : " + driver.getWindowHandle());

        driver.get(propUtil.getData("URL"));

        driver.manage().window().maximize();
    }

    @Test
    public void bookBusTicket() throws IOException, InterruptedException {

        System.out.println("Test Case : Book Bus Ticket");

        // FROM CITY
        WebElement fromCity = driver.findElement(
                By.xpath("//input[contains(@title,'Enter bording place name or city')]"));

        fromCity.sendKeys(propUtil.getData("FROM_CITY"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'ui-autocomplete')]//li[1]")));

        driver.findElement(
                By.xpath("//ul[contains(@class,'ui-autocomplete')]//li[1]")).click();

        // TO CITY
        WebElement toCity = driver.findElement(
                By.xpath("//input[contains(@title,'Enter alighting place name or city')]"));

        String to = propUtil.getData("TO_CITY");

        // Typing slowly
        for(char ch : to.toCharArray()) {

            toCity.sendKeys(String.valueOf(ch));

            Thread.sleep(300);
        }

        // Wait little for suggestions
        Thread.sleep(2000);

        // Press ENTER
        toCity.sendKeys(Keys.ENTER);

        // OPEN CALENDAR
        driver.findElement(By.id("txtJourneyDate")).click();

        // SELECT DATE
        driver.findElement(
                By.xpath("//a[text()='" + propUtil.getData("DATE") + "']")).click();

        // CLICK SEARCH BUTTON
        driver.findElement(
                By.xpath("//input[@value='Check Availability']")).click();

        System.out.println("Search completed successfully");
    }

    // WEB TABLE HANDLING
    public void workWithWebTable() {

        WebElement table = driver.findElement(By.xpath("//table"));

        List<WebElement> rows = table.findElements(By.xpath(".//tr"));

        for (WebElement row : rows) {

            List<WebElement> columns = row.findElements(By.xpath(".//td"));

            for (WebElement column : columns) {

                System.out.println(column.getText());
            }
        }
    }

    //@After
    /*public void tearDown() {

        if (driver != null) {

            driver.quit();

            System.out.println("Browser closed successfully");
        }
    }*/
}