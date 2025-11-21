package WebPageLevel;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class RahulChettyTask {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement radioButton = driver.findElement(By.xpath("//input[@value='radio3']"));
		boolean enabled = radioButton.isEnabled();
		System.out.println(enabled);
		boolean displayed = radioButton.isDisplayed();
		System.out.println(displayed);
		radioButton.click();
		
		WebElement countryName = driver.findElement(By.cssSelector("input#autocomplete"));
		boolean enabled3 = countryName.isEnabled();
		System.out.println(enabled3);
		boolean displayed3 = countryName.isDisplayed();
		System.out.println(displayed3);
		countryName.sendKeys("America");	
		
		WebElement dropDown = driver.findElement(By.cssSelector("select#dropdown-class-example"));
		Select Select =new Select(dropDown);
		Select.selectByVisibleText("Option3");
		List<WebElement> dropDownOption = Select.getOptions();
		for(WebElement aa:dropDownOption)
		{
			System.out.println(aa.getText());
		}
		
		WebElement checkBox = driver.findElement(By.cssSelector("input#checkBoxOption3"));
		boolean enabled1 = checkBox.isEnabled();
		System.out.println(enabled1);
		boolean displayed1 = checkBox.isDisplayed();
		System.out.println(displayed1);
		checkBox.click();
		
		WebElement newWindow = driver.findElement(By.cssSelector("button#openwindow"));
		newWindow.click();
		driver.switchTo().defaultContent();
		
		WebElement newTab = driver.findElement(By.cssSelector("a#opentab"));
		newTab.click();
		Set<String> tabHandle = driver.getWindowHandles();
		ArrayList<String> tabList = new ArrayList<String>(tabHandle);
		driver.switchTo().window(tabList.get(0));
		driver.switchTo().defaultContent();
		
		WebElement nameText = driver.findElement(By.cssSelector("input#name"));
		nameText.sendKeys("Sangeetha");
		
		WebElement alertButton = driver.findElement(By.cssSelector("input#alertbtn"));
		alertButton.click();
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.accept();
		
		WebElement confirmButton = driver.findElement(By.cssSelector("input#confirmbtn"));
		confirmButton.click();
		Alert alt1 = driver.switchTo().alert();
		System.out.println(alt1.getText());
		alt1.accept();
		
		WebElement hideButton = driver.findElement(By.cssSelector("input#hide-textbox"));
		hideButton.click();
		
		WebElement showButton = driver.findElement(By.cssSelector("input#show-textbox"));
		showButton.click();
		
		WebElement textBox = driver.findElement(By.cssSelector("input#displayed-text"));
		textBox.sendKeys("Prabhu");
		
		WebElement scrollDownhandle = driver.findElement(By.xpath("//div[@class='tableFixHead']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,6000)");
		System.out.println("Page Scroll down");
		
		WebElement moveHover = driver.findElement(By.cssSelector("button#mousehover"));
		Actions action = new Actions(driver);
		              
		WebElement topScreen = driver.findElement(By.xpath("//a[text()='Top']"));
		//action.click(topScreen).perform();
		topScreen.click();
		System.out.println("Page went to Top Screen");
		action.moveToElement(moveHover).perform();

		WebElement reloadPage = driver.findElement(By.xpath("//a[text()='Reload']"));
        reloadPage.click();	
		System.out.println("Page reloaded");
		
		WebElement iframeLink = driver.findElement(By.cssSelector("iframe#courses-iframe"));
		driver.switchTo().frame(iframeLink);
		WebElement loginLink = driver.findElement(By.xpath("//a[text()='Login']"));
		loginLink.click();
		System.out.println("Iframe Login clicked");
	}

}

