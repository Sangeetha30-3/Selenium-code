package WebPageLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FBCreateNewAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		WebElement firstNameText=driver.findElement(By.xpath("//input[@name='firstname']"));//single
		boolean displayed = firstNameText.isDisplayed();
		System.out.println(displayed);
		boolean enabled = firstNameText.isEnabled();
		System.out.println(enabled); 
		firstNameText.sendKeys("San");
		
		WebElement lastNameText=driver.findElement(By.xpath("//input[contains(@name,'lastname')]"));//contains
		boolean displayed1 = lastNameText.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1 = lastNameText.isEnabled();
		System.out.println(enabled1); 
		lastNameText.sendKeys("geetha");
		
		WebElement DayMenu = driver.findElement(By.cssSelector("select#day"));
		Select daySelect = new Select(DayMenu);
        daySelect.selectByIndex(3);
        List<WebElement> dayOptions = daySelect.getOptions();
        for(WebElement aa:dayOptions)
        {
        	System.out.println(aa.getText());

        }
    	System.out.println("========Month========");
    	WebElement monthMenu = driver.findElement(By.cssSelector("select#month"));
    	Select monthSelect = new Select(monthMenu);
    	monthSelect.selectByValue("2");
    	List<WebElement> monthOption = monthSelect.getOptions();
    	for(WebElement aa:monthOption)
    	{
        	System.out.println(aa.getText());
    	}
    	System.out.println("========Year========");
    	WebElement yearMenu = driver.findElement(By.cssSelector("select#year"));
    	Select yearSelect = new Select(yearMenu);
    	yearSelect.selectByValue("1987");
    	List<WebElement> yearOption = yearSelect.getOptions();
    	for(WebElement aa:yearOption)
    	{
        	System.out.println(aa.getText());
    	}
		
		WebElement maleRadioButton =driver.findElement(By.xpath("//input[@type='radio'][@name='sex'][@value='2']"));//multiple
		boolean displayed2 = maleRadioButton.isDisplayed();
		System.out.println(displayed2);
		boolean enabled2 = maleRadioButton.isEnabled();
		System.out.println(enabled2); 
		maleRadioButton.click();
		
		WebElement mobileNoText =driver.findElement(By.xpath("/html/body/div//div/div/div[2]/div/div[2]/div/div/div/form/div/div[6]/div/div/input"));//absolute Xpath
		boolean displayed3 = mobileNoText.isDisplayed();
		System.out.println(displayed3);
		boolean enabled3 = mobileNoText.isEnabled();
		System.out.println(enabled3); 
		mobileNoText.sendKeys("9894363749");	
		
		WebElement newPasswordText =driver.findElement(By.xpath("//input[@autocomplete='new-password']"));//single
		boolean displayed4 = newPasswordText.isDisplayed();
		System.out.println(displayed4);
		boolean enabled4 = newPasswordText.isEnabled();
		System.out.println(enabled4); 
		newPasswordText.sendKeys("java123");	

	
	}

}
