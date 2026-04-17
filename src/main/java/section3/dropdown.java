package section3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
driver.get("https://demoapps.qspiders.com/ui?scenario=1");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
WebElement SelectCountry = driver.findElement(By.id("select3"));
Select slct = new Select(SelectCountry);
		slct.selectByContainsVisibleText("China");
		Thread.sleep(6000);
		driver.quit();
		
	}

}
