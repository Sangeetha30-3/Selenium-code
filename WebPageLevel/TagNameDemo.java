package WebPageLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        driver.get("https://www.facebook.com/");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        
        List<WebElement> divtag=driver.findElements(By.tagName("div"));
        System.out.println("Div Tag " +divtag.size());
        List<WebElement> scripttag = driver.findElements(By.tagName("Script"));
        System.out.println("Script Tag " +scripttag.size());
        List<WebElement> linktag = driver.findElements(By.tagName("link"));
        System.out.println("Link Tag " +linktag.size());
        List<WebElement> atag = driver.findElements(By.tagName("a"));
        System.out.println("A Tag " +atag.size());
        for(WebElement aa:atag)
        {
          System.out.println("href" + "---->"  + aa.getText());
	}
        WebElement forgotlink = driver.findElement(By.partialLinkText("Forgotten"));
        System.out.println(forgotlink.getAttribute("href")+"---->" + forgotlink.getText());
}
}