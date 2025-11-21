package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MTripXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://www.makemytrip.com/");
		
		WebElement closeButton=driver.findElement(By.xpath("//span[@data-cy='closeModal']"));//single
		boolean displayed = closeButton.isDisplayed();
		System.out.println(displayed);
		boolean enabled = closeButton.isEnabled();
		System.out.println(enabled); 
		closeButton.click();
		
		WebElement studentRadio = driver.findElement(By.xpath("/html/body/div/div/div[2]/div/div/div/div/div/div[2]/div[2]/div/div[2]/div[2]/div[2]/div"));
		boolean displayed1 = studentRadio.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1 = studentRadio.isEnabled();
		System.out.println(enabled1); 
		studentRadio.click();

	}

}
