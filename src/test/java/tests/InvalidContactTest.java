package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ContactPage;

public class InvalidContactTest extends BaseTest {

	@Test
	public void invalidsubmission() {
		
		ContactPage contactPage = new ContactPage(driver);
		contactPage.submitContactFrom("Denmark", "", "Invalid", "Testing invalid submission request");
		
		Assert.assertFalse(contactPage.isSuccessMessageDisplayed());
		
	}
	
}
