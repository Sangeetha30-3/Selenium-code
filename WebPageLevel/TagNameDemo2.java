package WebPageLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        driver.get("https://www.facebook.com/");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        
        List<WebElement> divtag = driver.findElements(By.tagName("div"));
        System.out.println(divtag.size());
        for(WebElement aa:divtag)
        {
        	System.out.println("Class" + "---->" + aa.getAttribute("class"));
        	        }
        
	}
	
	

}
