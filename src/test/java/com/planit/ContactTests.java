package com.planit.tests;

import com.planit.pages.ContactPage;
import com.planit.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTests extends BaseTest {

    @Test(description = "TC1: Validate mandatory errors appear then disappear after filling the fields")
    public void tc1_validateContactErrors(){
        HomePage home = new HomePage(driver).goTo();
        ContactPage contact = home.openContact();
        contact.clickSubmit();

        // Verify error messages shown
        Assert.assertTrue(contact.isForenameErrorVisible(), "Forename error should be visible");
        Assert.assertTrue(contact.isEmailErrorVisible(), "Email error should be visible");
        Assert.assertTrue(contact.isMessageErrorVisible(), "Message error should be visible");

        // Fill mandatory and verify errors gone
        contact.fillMandatory("John", "john@example.com", "Hello");
        Assert.assertFalse(contact.isForenameErrorVisible(), "Forename error should be gone");
        Assert.assertFalse(contact.isEmailErrorVisible(), "Email error should be gone");
        Assert.assertFalse(contact.isMessageErrorVisible(), "Message error should be gone");
    }

    @Test(invocationCount = 5, description = "TC2: Successful contact submission; run 5 times")
    public void tc2_submitContactSuccessfully(){
        HomePage home = new HomePage(driver).goTo();
        ContactPage contact = home.openContact();
        contact.fillMandatory("Jane", "jane@example.com", "Great site!");
        contact.clickSubmit();
        Assert.assertTrue(contact.isSuccessVisible(), "Success message should be visible");
    }
}
