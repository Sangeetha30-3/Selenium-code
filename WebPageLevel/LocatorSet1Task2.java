package WebPageLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LocatorSet1Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        driver.findElement(By.name("email")).sendKeys("sangeetha.3@gmail.com");
        driver.findElement(By.name("pass")).sendKeys("deepa12");
        driver.findElement(By.name("login")).click();
        
        driver.switchTo().newWindow(WindowType.TAB).get("https://mail.rediff.com/cgi-bin/login.cgi");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        driver.findElement(By.id("login1")).sendKeys("Tester@rediffmail.com");
        driver.findElement(By.id("login1")).clear();
        driver.findElement(By.id("login1")).sendKeys("Prabhu30@rediffmail.com");
        driver.findElement(By.name("passwd")).sendKeys("java123");
        driver.findElement(By.name("proceed")).click();
	}

}
