package WebPageLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorSet2Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.facebook.com/");
    System.out.println(driver.getCurrentUrl());
    System.out.println(driver.getTitle());
    driver.findElement(By.partialLinkText("Mes")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.partialLinkText("Facebook")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Video")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Meta AI")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Meta AI more content")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    //driver.findElement(By.partialLinkText("Insta")).click();
    //driver.navigate().back();
    driver.findElement(By.linkText("Threads")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.partialLinkText("Voting Information")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Privacy Policy")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Privacy Centre")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("About")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Create ad")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Create Page")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Developers")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Careers")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Cookies")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("AdChoices")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Terms")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.linkText("Help")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
    driver.findElement(By.partialLinkText("Contct uplod and non-users")).click();
    System.out.println(driver.getCurrentUrl());
    driver.navigate().back();
	}

}
