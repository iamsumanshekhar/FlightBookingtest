package Test1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest{
	@Test
	public void roundTripBookingTest() throws IOException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		//1.Title check
		Assert.assertTrue(driver.getTitle().contains("Practice Page"));
		
		
		//2.Round Trip Radio Button
		WebElement roundTrip = driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1"));
		roundTrip.click();
		Assert.assertTrue(roundTrip.isSelected());
		
		
		//3.From Dropdown
		WebElement fromInput = driver.findElement(By.id("ct.100_mainContent_ddl_originStation1_CTXT"));
		fromInput.click();
		driver.findElement(By.xpath("//a[@value='DEL']")).click();
		
		// 4. To Dropdown
        WebElement toInput = driver.findElement(By.id("ctl00_mainContent_ddl_destinationStation1_CTXT"));
        driver.findElement(By.xpath("(//a[@value='BLR'])[2]")).click();

        // 5. Departure Date
        driver.findElement(By.cssSelector(".ui-state-default.ui-state-highlight")).click();

        // 6. Return Date (select next available date)
        driver.findElement(By.id("ctl00_mainContent_view_date2")).click();
        driver.findElement(By.xpath("(//td[@data-handler='selectDay'])[3]")).click();

        // 7. Senior Citizen Checkbox
        WebElement seniorCitizen = driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount"));
        seniorCitizen.click();
        Assert.assertTrue(seniorCitizen.isSelected());

        // 8. Passenger Dropdown (set Adults = 3)
        driver.findElement(By.id("divpaxinfo")).click();
        WebElement adultSelect = driver.findElement(By.id("hrefIncAdt"));
        for (int i = 1; i < 3; i++) adultSelect.click();
        driver.findElement(By.id("btnclosepaxoption")).click();
        Assert.assertTrue(driver.findElement(By.id("divpaxinfo")).getText().contains("3 Adult"));

        // 9. Search Button
        WebElement searchBtn = driver.findElement(By.id("ctl00_mainContent_btn_FindFlights"));
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();

        // 10. Screenshot
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body"))); // Wait for page load
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("screenshots/resultsPage.png"));

        // 11. Scroll with JavaScriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

	}   
	

}
