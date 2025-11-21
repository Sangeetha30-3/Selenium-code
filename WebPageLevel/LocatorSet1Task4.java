package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorSet1Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));//waiting code       
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        
        WebElement newpasstext=driver.findElement(By.id("newpasswd"));
        newpasstext.sendKeys("java123");
        boolean enable = newpasstext.isEnabled();
        System.out.println(enable);
        boolean displayed = newpasstext.isDisplayed();
        System.out.println(displayed);
        
        WebElement newpasstext1=driver.findElement(By.id("newpasswd1"));
        newpasstext1.sendKeys("java123");
        boolean enable1 = newpasstext1.isEnabled();
        System.out.println(enable1);
        boolean displayed1 = newpasstext1.isDisplayed();
        System.out.println(displayed1);

        
        }

}
