package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ContactPage;

public class ValidContactTest extends BaseTest {
	
	@Test
	public void validContactSubmission() {
		
		ContactPage contactPage = new ContactPage(driver);
		
		contactPage.submitContactFrom("Jack P", "abc@gmail.com", "Automation", "Welcome Home Buddy");
		
		String SuccessMessage = contactPage.getSuccessMessage();
		
		Assert.assertTrue(SuccessMessage.contains("Success"));
				
	}
	
}
