package WebPageLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RahulChettyWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 500)"); 
		List<WebElement>  headingRow = driver.findElements(By.xpath("/html/body/div[3]/div/fieldset/table/tbody/tr"));
		for(int i=1;i<=headingRow.size();i++)
		{
			List<WebElement> headingColumn = driver.findElements(By.xpath("/html/body/div[3]/div/fieldset/table/tbody/tr["+i+"]/th"));
			for(int j=1;j<=headingColumn.size();j++)
			{
				WebElement headingData = driver.findElement(By.xpath("/html/body/div[3]/div/fieldset/table/tbody/tr["+i+"]/th["+j+"]"));
				System.out.print(headingData.getText());
			}
		}
		System.out.println();
		List<WebElement> bodyRow = driver.findElements(By.xpath("/html/body/div[3]/div/fieldset/table/tbody/tr"));
		for(int i=1;i<=bodyRow.size();i++)
		{
			List<WebElement> bodyColumn = driver.findElements(By.xpath("/html/body/div[3]/div/fieldset/table/tbody/tr["+i+"]/td"));
			for(int j=1;j<=bodyColumn.size();j++)
			{
				WebElement bodyData = driver.findElement(By.xpath("/html/body/div[3]/div/fieldset/table/tbody/tr["+i+"]/td["+j+"]"));
				System.out.print(bodyData.getText());
			}
			System.out.println();
		}
		System.out.println();
		}

}
