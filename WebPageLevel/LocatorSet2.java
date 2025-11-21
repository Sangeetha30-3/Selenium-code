package WebPageLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorSet2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  WebDriver driver=new ChromeDriver();
  driver.manage().window().maximize();
  driver.get("https://www.facebook.com/");
  System.out.println(driver.getCurrentUrl());
  System.out.println(driver.getTitle());
  driver.findElement(By.partialLinkText("Forgotten")).click();
  driver.navigate().back();
  System.out.println(driver.getCurrentUrl());
  System.out.println(driver.getTitle());
  driver.findElement(By.partialLinkText("Create new")).click();
  driver.navigate().back();
  System.out.println(driver.getCurrentUrl());
  System.out.println(driver.getTitle());
  driver.findElement(By.linkText("Create a Page")).click();
  driver.navigate().back();
  System.out.println(driver.getCurrentUrl());
  System.out.println(driver.getTitle());
	}

}
