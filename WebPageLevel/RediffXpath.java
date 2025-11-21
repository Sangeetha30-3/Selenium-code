package WebPageLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RediffXpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement newUser = driver.findElement(By.xpath("//a[@title='Create new Rediffmail account']"));
		newUser.click();
		
		WebElement fullName = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		boolean displayed = fullName.isDisplayed();
		System.out.println(displayed);
		boolean enabled = fullName.isEnabled();
		System.out.println(enabled); 
		fullName.sendKeys("Sangeetha");
		
		WebElement mailID = driver.findElement(By.cssSelector("input[placeholder='Enter Rediffmail ID']"));
		boolean displayed1 = mailID.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1 = mailID.isEnabled();
		System.out.println(enabled1); 
		mailID.sendKeys("Sangeetha@rediffmail.com");
		
		WebElement newPassword = driver.findElement(By.cssSelector("input#newpasswd"));
		boolean displayed2 = newPassword.isDisplayed();
		System.out.println(displayed2);
		boolean enabled2 = newPassword.isEnabled();
		System.out.println(enabled2); 
		newPassword.sendKeys("Selenium");
		
		WebElement rePassword = driver.findElement(By.cssSelector("input#newpasswd1"));
		boolean displayed3 = rePassword.isDisplayed();
		System.out.println(displayed3);
		boolean enabled3 = rePassword.isEnabled();
		System.out.println(enabled3); 
		rePassword.sendKeys("Selenium123");
		
		WebElement dayMenu = driver.findElement(By.xpath("//Select[@class='day']"));
		Select select = new Select(dayMenu);
		select.selectByIndex(5);
		List<WebElement> dayOption = select.getOptions();
		for(WebElement aa:dayOption)
		{
        	System.out.println(aa.getText());

		}
    	System.out.println("===========Month===========");

		WebElement monthMenu = driver.findElement(By.xpath("//Select[@class='middle month']"));
		Select select1=new Select(monthMenu);
		select1.selectByValue("07");
		List<WebElement> monthOption = select1.getOptions();
        for(WebElement aa:monthOption)
        {
        	System.out.println(aa.getText());
        }
    	System.out.println("===========Year===========");
		WebElement yearMenu = driver.findElement(By.xpath("//Select[@class='year']"));
		Select yearSelect=new Select(yearMenu);
		yearSelect.selectByVisibleText("1999");
		List<WebElement> yearOption = yearSelect.getOptions();
		for(WebElement aa:yearOption)
		{
        	System.out.println(aa.getText());

		}
		WebElement femaleRadioButton = driver.findElement(By.xpath("//input[@value='f']"));
		boolean displayed4 = femaleRadioButton.isDisplayed();
		System.out.println(displayed4);
		boolean enabled4 = femaleRadioButton.isEnabled();
		System.out.println(enabled4);
		boolean selected = femaleRadioButton.isSelected();
		System.out.println(selected);
		if (femaleRadioButton.isSelected()!=true)
		{
			femaleRadioButton.click();
		}
		WebElement dropDown = driver.findElement(By.cssSelector("select#country"));
		Select select2=new Select(dropDown);
		select2.selectByIndex(12);
		List<WebElement> countryOption = select2.getOptions();
		for(WebElement aa:countryOption)
		{
			System.out.println(aa.getText());
		}
		WebElement recoveryEMail = driver.findElement(By.xpath("//input[@placeholder='Enter recovery email']"));
		boolean displayed5 = recoveryEMail.isDisplayed();
		System.out.println(displayed5);
		boolean enabled5 = recoveryEMail.isEnabled();
		System.out.println(enabled5); 
		recoveryEMail.sendKeys("prabhu27@gamil.com");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//WebElement register = driver.findElement(By.cssSelector("input#Register"));
		//js.executeScript("arguments[0].scrollIntoView();",register);
		WebElement countryCode = driver.findElement(By.cssSelector("div.countryCodeText"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(countryCode)).click();
		List<WebElement> countryCodeList = driver.findElements(By.cssSelector("div#country_id>ul>li"));
			    js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
	    for (WebElement aa:countryCodeList)
        { 
         	if (aa.getText().startsWith("Australia"))
        	{ 
         		Thread.sleep(2000);
        		aa.click();
        	}
        }
	    WebElement mobileNo = driver.findElement(By.cssSelector("input#mobno"));
	    boolean displayed6 = mobileNo.isDisplayed();
		System.out.println(displayed6);
		boolean enabled6 = mobileNo.isEnabled();
		System.out.println(enabled6); 
		mobileNo.sendKeys("783245673");
		
		WebElement submit = driver.findElement(By.cssSelector("input#Register"));
		boolean displayed7 = submit.isDisplayed();
		System.out.println(displayed7);
		boolean enabled7 = submit.isEnabled();
		System.out.println(enabled7); 
		submit.click();
       
	}
}
