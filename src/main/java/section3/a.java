package section3;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

import com.vtiger.propertiesUtility.PropertiesUtility;

public class a {
	public static void main(String[] args) throws IOException, InterruptedException {
		 PropertiesUtility proputil= new  PropertiesUtility();
		String url = proputil.getDataFromProperties("url");
		String un = proputil.getDataFromProperties("Username");
		String pass = proputil.getDataFromProperties("Password");
		ChromeDriver driver=new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys(un,Keys.TAB,pass,Keys.ENTER);;
		
	}


}
