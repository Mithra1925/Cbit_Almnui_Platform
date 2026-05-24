package ApsrtcAutomation;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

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
	String root;
	ReadPropertiesUtility propUtil;
	String testDataFile;
	WebDriverWait explicitWait;
	DriverUtilities driverUtil;

	public ApsrtcAutomation() {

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

	// ----------------------- Locators -----------------------

	String fromCity = "//input[contains(@title,'Enter bording place name or city')]";

	String toCity = "//input[contains(@title,'Enter alighting place name or city')]";

	String openCalender = "//input[@value='Depart On']";

	String searchBtn = "//input[@value='Check Availability']";

	@Test
	public void bookBusTicket_locatorsAndData() {

		driverUtil.getElement(fromCity)
		.sendKeys(propUtil.getData("FROM_CITY"));

		driverUtil.clickEnter();

		driverUtil.getElement(toCity)
		.sendKeys(propUtil.getData("TO_CITY"));

		driverUtil.clickEnter();

		driverUtil.getElement(openCalender).click();

		String dJourney = propUtil.getData("JDate");

		driverUtil.getElement("//a[text()='" + dJourney + "']").click();

		driverUtil.getElement(searchBtn).click();
	}

	@Test
	public void bookBusTicket_locators() {

		driverUtil.getElement(fromCity).sendKeys("HYDERABAD");

		actions.pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER)
				.build()
				.perform();

		driverUtil.getElement(toCity).sendKeys("KURNOOL");

		actions.pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER)
				.build()
				.perform();

		driverUtil.getElement(openCalender).click();

		String dJourney = "28";

		driverUtil.getElement("//a[text()='" + dJourney + "']").click();

		driverUtil.getElement(searchBtn).click();
	}

	@Test
	public void bookBusTicket_ExplicitWait() {

		driverUtil.getElement("//input[contains(@title,'Enter bording place name or city')]")
				.sendKeys("HYDERABAD");

		actions.pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER)
				.build()
				.perform();

		driverUtil.getElement("//input[contains(@title,'Enter alighting place name or city')]")
				.sendKeys("KURNOOL");

		actions.pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER)
				.build()
				.perform();

		driverUtil.getElement("//input[@value='Depart On']").click();

		String dJourney = "28";

		driverUtil.getElement("//a[text()='" + dJourney + "']").click();

		driverUtil.getElement("//input[@value='Check Availability']").click();
	}

	@Test
	public void bookBusTicket() {

		System.out.println("Test Case : Book Bus Ticket");

		WebElement element = explicitWait.until(
				ExpectedConditions.elementToBeClickable(
						By.xpath("//input[contains(@title,'Enter bording place name or city')]")));

		driver.findElement(
				By.xpath("//input[contains(@title,'Enter bording place name or city')]"))
				.sendKeys("HYDERABAD");

		actions.pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER)
				.build()
				.perform();

		driver.findElement(
				By.xpath("//input[contains(@title,'Enter alighting place name or city')]"))
				.sendKeys("GUNTUR");

		actions.pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER)
				.build()
				.perform();

		driver.findElement(By.xpath("//input[@value='Depart On']")).click();

		String dJourney = "28";

		driver.findElement(By.xpath("//a[text()='" + dJourney + "']")).click();

		driver.findElement(By.xpath("//input[@value='Check Availability']")).click();
	}

	public void workWithWebTable() {

		WebElement table = driver.findElement(By.xpath("table"));

		List<WebElement> rows = table.findElements(By.xpath("//tr"));

		for (WebElement row : rows) {

			List<WebElement> columns = row.findElements(By.xpath("//td"));

			for (WebElement column : columns) {

				column.getText();

				column.click();

				column.sendKeys("abcd");
			}
		}

		driver.findElements(By.xpath(""));
	}
}