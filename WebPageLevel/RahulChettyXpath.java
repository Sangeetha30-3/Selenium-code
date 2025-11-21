package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RahulChettyXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement radioButton = driver.findElement(By.xpath("//input[@value='radio3']"));
		boolean enabled = radioButton.isEnabled();
		System.out.println(enabled);
		boolean displayed = radioButton.isDisplayed();
		System.out.println(displayed);
		radioButton.click();	
		
		WebElement checkBox = driver.findElement(By.cssSelector("input#checkBoxOption3"));
		boolean enabled1 = checkBox.isEnabled();
		System.out.println(enabled1);
		boolean displayed1 = checkBox.isDisplayed();
		System.out.println(displayed1);
		checkBox.click();	
		
		

	}

}
