package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorSet1Copy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        driver.get("https://www.facebook.com/");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        
        WebElement emailtext=driver.findElement(By.name("email"));
        emailtext.sendKeys("sangeethasakthivel.3@gmail.com");
        boolean displayed = emailtext.isDisplayed();
        System.out.println(displayed);
        boolean enabled = emailtext.isEnabled();
        System.out.println(enabled);
        
        WebElement passtext=driver.findElement(By.id("pass"));
        passtext.sendKeys("java123");
        boolean displayed1 = passtext.isDisplayed();
        System.out.println(displayed1);
        boolean enabled1 = passtext.isEnabled();
        System.out.println(enabled1);

        
        WebElement loginbutton=driver.findElement(By.name("login"));
        loginbutton.click();
        boolean displayed2 = loginbutton.isDisplayed();
        System.out.println(displayed2);
        boolean enabled2 = loginbutton.isEnabled();
        System.out.println(enabled2);
        
        
        driver.switchTo().newWindow(WindowType.TAB).get("https://mail.rediff.com/");
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        
        WebElement login1text=driver.findElement(By.id("login1"));
        login1text.sendKeys("Tester@rediffmail.com");
        boolean displayed3 = login1text.isDisplayed();
        System.out.println(displayed3);
        boolean enabled3 = login1text.isEnabled();
        System.out.println(enabled3);
        
        WebElement passwdtext=driver.findElement(By.name("passwd"));
        passwdtext.sendKeys("java123");
        boolean displayed4 = passwdtext.isDisplayed();
        System.out.println(displayed4);
        boolean enabled4 = passwdtext.isEnabled();
        System.out.println(enabled4);
        
        WebElement proceedbutton=driver.findElement(By.name("proceed"));
        proceedbutton.click();
        boolean displayed5 = proceedbutton.isDisplayed();
        System.out.println(displayed5);
        boolean enabled5 = proceedbutton.isEnabled();
        System.out.println(enabled5);
        }

}
