package ApsrtcAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DriverUtilities {

	WebDriverWait explicitWait;

	Actions actions;

	public DriverUtilities(WebDriver driver) {

		explicitWait = new WebDriverWait(driver, Duration.ofSeconds(15));

		actions = new Actions(driver);
	}

	public WebElement getElement(String myxpath) {

		WebElement element = explicitWait.until(
				ExpectedConditions.elementToBeClickable(By.xpath(myxpath)));

		System.out.println("Element found with xpath :" + myxpath);

		return element;
	}

	public void clickEnter() {

		actions.pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER)
				.build()
				.perform();
	}
}