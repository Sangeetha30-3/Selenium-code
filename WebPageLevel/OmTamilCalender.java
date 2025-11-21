package WebPageLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OmTamilCalender {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://www.omtamilcalendar.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 1500)");
		
		List<WebElement> headingRow = driver.findElements(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr"));
		for(int i=1;i<=headingRow.size();i++)
		{
			List<WebElement> headingColumn = driver.findElements(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr["+i+"]/td"));
			for(int j=1;j<=headingColumn.size();j++)
			{
				WebElement headingBody = driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr["+i+"]/td["+j+"]"));
				System.out.print(headingBody.getText());
			}
		}
		System.out.println();

		
		List<WebElement> bodyRow = driver.findElements(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr[3]"));
		for(int i=1;i<=bodyRow.size();i++)
		{
			List<WebElement> bodyColumn = driver.findElements(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr["+i+"]/td[2]"));
			for(int j=1;j<=bodyColumn.size();j++)
			{
				WebElement bodyContent = driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr["+i+"]/td["+j+"]/div"));
				System.out.print(bodyContent.getText());
				}
			System.out.println();
		}
		List<WebElement> bodyRow1 = driver.findElements(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr[3]"));
		for(int i=1;i<=bodyRow1.size();i++)
		{
			List<WebElement> bodyColumn1= driver.findElements(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr["+i+"]/td[2]"));
			for(int j=1;j<=1;j++)
			{
				WebElement bodyContent1 = driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/table/tbody/tr["+i+"]/td["+j+"]/div"));
				
				if (bodyContent1.getText().startsWith("23 "))
				{
					System.out.println("Found 23: " + bodyContent1);
				    bodyContent1.click();
					break;
				}
				}
			
		}
		
		

		
		}

}
