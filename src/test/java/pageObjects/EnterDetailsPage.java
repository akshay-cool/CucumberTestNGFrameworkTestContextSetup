package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class EnterDetailsPage {

private WebDriver driver;
private By nameField=By.xpath("//div[@class='form-group']/child::input[@name='name']");

private By emailField=By.xpath("//input[@name='email']");

private By passwordField=By.xpath("//input[@type='password']");

private By submitButton=By.xpath("//input[@type='submit']");

private By successMessage=By.xpath("//div[@class=\"alert alert-success alert-dismissible\"]");

public EnterDetailsPage(WebDriver driver) {
	this.driver=driver;
	
}

public void getTitle() {
	System.out.println(driver.getTitle());
}
		
public void enterName(String name) {
	driver.findElement(nameField).sendKeys(name);
}

public void enterEmail(String email) {
	driver.findElement(emailField).sendKeys(email);
}

public void enterPassword(String password) {
	driver.findElement(passwordField).sendKeys(password);
}

public void submitButton() {
	driver.findElement(submitButton).click();
}

public void checkMessage() {
	String actualText= driver.findElement(successMessage).getText();
	System.out.println("the actual text is" +actualText);
	Assert.assertEquals(actualText, " The Form has been submitted successfully!.\n"
			+ "                  ");
}
	

}
