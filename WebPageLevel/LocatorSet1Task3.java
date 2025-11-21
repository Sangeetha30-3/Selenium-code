package WebPageLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorSet1Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          WebDriver driver = new ChromeDriver();
          driver.manage().window().maximize();
          driver.get("https://www.facebook.com/r.php?entry_point=login");
          System.out.println(driver.getCurrentUrl());
          System.out.println(driver.getTitle());
          driver.findElement(By.name("firstname")).sendKeys("sang");
          driver.findElement(By.name("lastname")).sendKeys("geetha");
          driver.findElement(By.id("password_step_input")).sendKeys("java123");
	}

}
