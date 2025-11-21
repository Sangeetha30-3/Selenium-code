package WebPageLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TwitterXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://x.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement createAccount = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/main/div/div/div/div/div/div[3]/a/div"));
		createAccount.click();
		
		WebElement inputText = driver.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div/div/div[2]/div[1]/label[1]/div[1]/div[2]/div[1]/input[1]"));
		inputText.sendKeys("Sangeetha");
		
		WebElement emailText = driver.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div/div/div[2]/div[2]/label/div/div[2]/div/input"));
		emailText.sendKeys("sangeetha@gmail.com");
		
		WebElement monthDropdown = driver.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div/div/div[2]/div[3]/div[3]/div/div[1]/select[1]"));
        Select select = new Select(monthDropdown);
        select.selectByIndex(10);
        List<WebElement> monthOption = select.getOptions();
        for(WebElement aa:monthOption)
        {
        	System.out.println(aa.getText());
        }
        
        System.out.println("==========Day=========");
        
        WebElement dayDropDown = driver.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div/div/div[2]/div[3]/div[3]/div/div[2]/select"));
        Select select1 = new Select(dayDropDown);
        select1.selectByIndex(23);
        List<WebElement> DayOption = select1.getOptions();
        for(WebElement aa:DayOption)
        {
        	System.out.println(aa.getText());
        }
        
        System.out.println("==========Year=========");
        
        WebElement yearDropDown = driver.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div/div/div[2]/div[3]/div[3]/div/div[3]/select"));
        Select select2 = new Select(yearDropDown);
        select2.selectByValue("2023");
        List<WebElement> yearOption = select2.getOptions();
        for(WebElement aa:yearOption)
        {
        	System.out.println(aa.getText());
        }
        
        
	}

}
