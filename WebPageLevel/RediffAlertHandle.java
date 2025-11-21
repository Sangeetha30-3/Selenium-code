package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffAlertHandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement logIn = driver.findElement(By.xpath("//button[@type='submit']"));
		logIn.click();
		Alert alt1 = driver.switchTo().alert();
		Thread.sleep(1000);
        System.out.println(alt1.getText());
        alt1.accept();
        driver.switchTo().defaultContent();

	}

}
