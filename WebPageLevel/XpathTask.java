package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://automationexercise.com/product_details/1");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement addToCartBox = driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/button"));
		boolean enabled = addToCartBox.isEnabled();
		System.out.println(enabled);
		boolean displayed = addToCartBox.isDisplayed();
		System.out.println(displayed);
		addToCartBox.click();		
		
		WebElement viewCartLink = driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div/div/div/div[2]/p[2]/a"));
		boolean enabled1 = viewCartLink.isEnabled();
		System.out.println(enabled1);
		boolean displayed1 = viewCartLink.isDisplayed();
		System.out.println(displayed1);
		viewCartLink.click();
		
		WebElement proceedBox = driver.findElement(By.xpath("/html/body/section/div/section/div/div/div/a"));
		boolean enabled2 = proceedBox.isEnabled();
		System.out.println(enabled2);
		boolean displayed2 = proceedBox.isDisplayed();
		System.out.println(displayed2);
		proceedBox.click();
		
		WebElement registerLoginLink = driver.findElement(By.xpath("/html/body/section/div/section/div[2]/div/div/div[2]/p[2]/a/u"));
		boolean enabled3 = registerLoginLink.isEnabled();
		System.out.println(enabled3);
		boolean displayed3 = registerLoginLink.isDisplayed();
		System.out.println(displayed3);
		registerLoginLink.click();
		
		WebElement nameText = driver.findElement(By.xpath("/html/body/section/div/div/div[3]/div/form/input[2]"));
		boolean enabled4 = nameText.isEnabled();
		System.out.println(enabled4);
		boolean displayed4 = nameText.isDisplayed();
		System.out.println(displayed4);
		nameText.sendKeys("Sangeetha");
		
		WebElement emailText = driver.findElement(By.xpath("/html/body/section/div/div/div[3]/div/form/input[3]"));
		boolean enabled5 = emailText.isEnabled();
		System.out.println(enabled5);
		boolean displayed5 = emailText.isDisplayed();
		System.out.println(displayed5);
		emailText.sendKeys("Sangeetha@gmail.com");
		
	}

}
