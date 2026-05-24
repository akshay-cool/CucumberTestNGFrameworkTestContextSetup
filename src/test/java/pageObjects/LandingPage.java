package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {

	private By search=By.cssSelector("input[type='search']");
	private By productName=By.cssSelector("h4[class='product-name']");
	private By topDeals=By.xpath("//a[@class='cart-header-navlink'][1]");
	private By increement=By.cssSelector("a[class='increment']");
	private By addToCartButton=By.xpath("//button[text()='ADD TO CART']");
	
	public WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}
	
	public String getProductName() {
		return driver.findElement(productName).getText();
	}
	
	public void clickTopDeals() {
		driver.findElement(topDeals).click();
	}
	
	public void incrementQuantity(int quantity) {
		int i=quantity-1;
		while(i>0)
		{
			driver.findElement(increement).click();
			i--;
		}
		
	}
	
	public void addToCart() {
		
		driver.findElement(addToCartButton).click();
	}
}
