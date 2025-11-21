package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FBCSSSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://www.facebook.com/");
		WebElement inputtext=driver.findElement(By.xpath("/html/body/div/div[2]/div[2]/div/div[2]/div[2]/div/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div[1]/input[1]"));
		boolean displayed = inputtext.isDisplayed();
		System.out.println(displayed);
		boolean enabled = inputtext.isEnabled();
		System.out.println(enabled); 
		inputtext.sendKeys("Sangeetha");
		

	}

}
