package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ContactPage {

	WebDriver driver;
	
	public ContactPage(WebDriver driver) {
		this.driver = driver;		
	}
	
	public void submitContactFrom(String name, String email, String subject, String message) {
		
		driver.findElement(By.name("name")).sendKeys(name);
		driver.findElement(By.name("email")).sendKeys(email);
		driver.findElement(By.name("subject")).sendKeys(subject);
		driver.findElement(By.id("message")).sendKeys(message);
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		try {
		
			//Alert handling
			driver.switchTo().alert().accept(); 
			
		} catch (Exception e) {
			//No alert present - ignore
		}
		
	}
		
		public String getSuccessMessage() {
		return
		driver.findElement(By.cssSelector(".status.alert.alert-success")).getText();
		
		}
		
		public boolean isSuccessMessageDisplayed() {
			try {
				return driver.findElement(By.cssSelector(".status.alert.alert-success")).isDisplayed();
			}catch (Exception e) {
				return false;
				
			}
		}
	
}
