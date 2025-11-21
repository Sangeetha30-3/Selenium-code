package WebPageLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SwagLabsTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--incognito");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://www.saucedemo.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement userName = driver.findElement(By.cssSelector("input#user-name"));
		userName.sendKeys("standard_user");
		WebElement userPassword = driver.findElement(By.cssSelector("input#password"));
		userPassword.sendKeys("secret_sauce");
		WebElement loginButton = driver.findElement(By.cssSelector("input#login-button"));
		loginButton.click();
				
		WebElement packBack = driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-backpack"));
		packBack.click();		
		WebElement bikeLight = driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-bike-light"));
		bikeLight.click();		
		WebElement tShirt = driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-bolt-t-shirt"));
		tShirt.click();		
		WebElement fleeceJacket = driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-fleece-jacket"));
		fleeceJacket.click();		
		WebElement labOnesie = driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-onesie"));
		labOnesie.click();		
		WebElement redShirt = driver.findElement(By.xpath("//button[@name='add-to-cart-test.allthethings()-t-shirt-(red)'][text()='Add to cart']"));
		redShirt.click();
		
		WebElement addToCart = driver.findElement(By.xpath("//span[@class='shopping_cart_badge']"));
		addToCart.click();
		
		WebElement checkOut = driver.findElement(By.cssSelector("button#checkout"));
		checkOut.click();
		
		WebElement firstName = driver.findElement(By.cssSelector("input#first-name"));
		firstName.sendKeys("Sangeetha");
		WebElement lastName = driver.findElement(By.cssSelector("input#last-name"));
		lastName.sendKeys("Prabhu");
		WebElement postalCode = driver.findElement(By.cssSelector("input#postal-code"));
		postalCode.sendKeys("600069");
		WebElement continueButton = driver.findElement(By.cssSelector("input#continue"));
		continueButton.click();
		
		WebElement swagLabs = driver.findElement(By.xpath("//div[text()='Swag Labs']"));
		System.out.println(swagLabs.getText());
		WebElement overView = driver.findElement(By.xpath("//div[@class='header_secondary_container']"));
		System.out.println(overView.getText());
		WebElement cartDetail = driver.findElement(By.xpath("//div[@class='cart_list']"));
		System.out.println(cartDetail.getText());
		WebElement paymentInfo = driver.findElement(By.xpath("//div[@class='summary_info_label'][@data-test='payment-info-label']"));		
		System.out.println(paymentInfo.getText());
		WebElement paymentValue = driver.findElement(By.xpath("//div[@data-test='payment-info-value']"));
		System.out.println(paymentValue.getText());
		WebElement shippingInfo = driver.findElement(By.xpath("//div[@data-test='shipping-info-label']"));
		System.out.println(shippingInfo.getText());
        WebElement shippingValue = driver.findElement(By.xpath("//div[@data-test='shipping-info-value']"));
		System.out.println(shippingValue.getText());
		WebElement totalPrice = driver.findElement(By.xpath("//div[@data-test='total-info-label']"));
		System.out.println(totalPrice.getText());
		WebElement itemTotal = driver.findElement(By.xpath("//div[@data-test='subtotal-label']"));
		System.out.println(itemTotal.getText());
		WebElement taxLabel = driver.findElement(By.xpath("//div[@data-test='tax-label']"));
		System.out.println(taxLabel.getText());
		WebElement totalLabel = driver.findElement(By.xpath("//div[@data-test='total-label']"));
		System.out.println(totalLabel.getText());

	}
	

}
