package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestAutomation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement inputtext=driver.findElement(By.xpath("/html/body/div/div[2]/div[2]/div/div[2]/div[2]/div/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div[1]/input[1]"));
		boolean displayed = inputtext.isDisplayed();
		System.out.println(displayed);
		boolean enabled = inputtext.isEnabled();
		System.out.println(enabled); 
		inputtext.sendKeys("Sangeetha");
		
		WebElement emailtext=driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div/input[2]"));
		boolean displayed1 = emailtext.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1 = emailtext.isEnabled();
		System.out.println(enabled1); 
		emailtext.sendKeys("Sangeetha@gamil.com");
		
		WebElement Phonetext=driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div/input[3]"));
		boolean displayed2 = Phonetext.isDisplayed();
		System.out.println(displayed2);
		boolean enabled2 = Phonetext.isEnabled();
		System.out.println(enabled2); 
		Phonetext.sendKeys("9894363749");
		
		WebElement Addresstext=driver.findElement(By.xpath("/html/body/div/div[2]/div[2]/div/div[2]/div[2]/div/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div[2]/textarea"));
		boolean displayed3 = Addresstext.isDisplayed();
		System.out.println(displayed3);
		boolean enabled3 = Addresstext.isEnabled();
		System.out.println(enabled3); 
		Addresstext.sendKeys("Kundrathur");		
		
		WebElement femaleRadioButton=driver.findElement(By.xpath("/html/body/div/div[2]/div[2]/div/div[2]/div[2]/div/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div[3]/div[2]/input"));
		boolean displayed4 = femaleRadioButton.isDisplayed();
		System.out.println(displayed4);
		boolean enabled4 = femaleRadioButton.isEnabled();
		System.out.println(enabled4); 
		if (femaleRadioButton.isSelected()!=true)
		{
			femaleRadioButton.click();
		}
		
		WebElement mondayCheckBox=driver.findElement(By.xpath("/html/body/div/div[2]/div[2]/div/div[2]/div[2]/div/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div[4]/div[2]/input"));
		boolean displayed5 = mondayCheckBox.isDisplayed();
		System.out.println(displayed5);
		boolean enabled5 = mondayCheckBox.isEnabled();
		System.out.println(enabled5); 
		if (mondayCheckBox.isSelected()!=true)
		{
			mondayCheckBox.click();
		}


		
	}

}
