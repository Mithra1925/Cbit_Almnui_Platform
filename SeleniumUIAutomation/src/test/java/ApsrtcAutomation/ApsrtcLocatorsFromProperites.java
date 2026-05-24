package ApsrtcAutomation;

import java.io.IOException;
import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApsrtcLocatorsFromProperites {
	
	WebDriver driver;
	Actions actions;
	String root;
	ReadPropertiesUtility propUtil;
	String testDataFile;
	WebDriverWait explicitWait;
	DriverUtilities driverUtil;
	public ApsrtcLocatorsFromProperites() {
		
		driver = new ChromeDriver();
		actions = new Actions(driver);
		root = System.getProperty("user.dir");
		testDataFile = root + "\\TestData\\ApsrtcData.properties";
		propUtil = new ReadPropertiesUtility(testDataFile);
		explicitWait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driverUtil = new DriverUtilities(driver);
	}
	
	@Before
	public void launchApplication() throws IOException {

		System.out.println("Session ID :" + driver.getWindowHandle());

		driver.get(propUtil.getData("URL"));

		driver.manage().window().maximize();
	}
	
	@Test
	public void bookBusTicket_LocatorsFromProperties() {

		driverUtil.getElement(propUtil.getData("fromCity")).sendKeys(propUtil.getData("FROM_CITY"));

		actions.pause(Duration.ofSeconds(1)).sendKeys(Keys.ENTER).build().perform();

		driverUtil.getElement(propUtil.getData("toCity")).sendKeys(propUtil.getData("TO_CITY"));

		actions.pause(Duration.ofSeconds(1)).sendKeys(Keys.ENTER).build().perform();

		driverUtil.getElement(propUtil.getData("openCalender")).click();

		String dJourney = propUtil.getData("JDate");

		driverUtil.getElement("//a[text()='" + dJourney + "']").click();

		driverUtil.getElement(propUtil.getData("searchBtn")).click();
	}
	
	@After
	public void closeApplication() throws InterruptedException {
		
		Thread.sleep(4000);

		driver.quit();
	}

}
