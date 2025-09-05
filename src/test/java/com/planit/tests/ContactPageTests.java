package com.planit.tests;

import com.planit.pages.ContactPage;
import com.planit.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactPageTests extends BaseTest {

    @Test
    public void testCase1_validateErrors() {
        HomePage home = new HomePage(driver);
        home.goToContactPage();
        ContactPage contact = new ContactPage(driver);
        contact.clickSubmit();
        contact.setForename("John");
        contact.setEmail("john@example.com");
        contact.setMessage("Hello!");
    }

    @Test(invocationCount = 5)
    public void testCase2_successfulSubmission() {
        HomePage home = new HomePage(driver);
        home.goToContactPage();
        ContactPage contact = new ContactPage(driver);
        contact.setForename("Jane");
        contact.setEmail("jane@example.com");
        contact.setMessage("Great service!");
        contact.clickSubmit();
        String success = contact.getSuccessMessage();
        Assert.assertTrue(success.contains("we appreciate your feedback"));
    }
}
