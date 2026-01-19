package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SettingsPage;
import testdata.SettingsDataProvider;

public class SettingsTest extends BaseTest {

    SettingsPage settingsPage;
    LoginPage loginPage;

    @BeforeMethod
    public void beforeTest() throws Exception {
        setUp();
        loginPage = new LoginPage(driver);
        loginPage.loginDefaultUser(DEFAULT_EMAIL, DEFAULT_PASSWORD);
        settingsPage = new SettingsPage(driver);
    }


    @Test(dataProvider = "addFullName", dataProviderClass = SettingsDataProvider.class, priority = 1, enabled = false)
    public void testEditProfile(String fullName) throws InterruptedException {
        settingsPage.editProfile(fullName);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Profile saved successfully!"),
                "❌ Profile saved message not found or incorrect!"
        );

    }

    @Test(dataProvider = "changePassword", dataProviderClass = SettingsDataProvider.class, priority = 2, enabled = false)
    public void testChangePassword(String oldPassword, String newPassword, String confirmNewPassword) {
        settingsPage.changePassword(oldPassword, newPassword, confirmNewPassword);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Password changed successfully."),
                "❌ Password changed message not found or incorrect!"
        );

    }

    @Test(dataProvider = "saveFaq", dataProviderClass = SettingsDataProvider.class, priority = 3, enabled = false)
    public void testSaveFaq(String question, String answer) {
        settingsPage.saveFaq(question, answer);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("FAQ added successfully."),
                "❌ FAQ added message not found or incorrect!"
        );

    }

    @Test(dataProvider = "updateFaq", dataProviderClass = SettingsDataProvider.class, priority = 4, enabled = false)
    public void testUpdateFaq(String answer) {
        settingsPage.updateFaq(answer);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("FAQ updated successfully."),
                "❌ FAQ updated message not found or incorrect!"
        );
    }

    @Test(dataProvider = "deleteFaq", dataProviderClass = SettingsDataProvider.class, priority = 5, enabled = false)
    public void testDeleteFaq(String answer) {
        settingsPage.deleteFaq(answer);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("FAQ deleted successfully."),
                "❌ FAQ deleted message not found or incorrect!"
        );
    }

    @Test(dataProvider = "addSuccessStory", dataProviderClass = SettingsDataProvider.class, priority = 6, enabled = false)
    public void testAddSuccessStory(String categoryTitle, String categoryDescription) {
        settingsPage.addSuccessStory(categoryTitle, categoryDescription);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Success story added successfully."),
                "❌ Success story added message not found or incorrect!"
        );
    }

    @Test(dataProvider = "updateSuccessStory", dataProviderClass = SettingsDataProvider.class, priority = 7, enabled = false)
    public void testUpdateSuccessStory(String categoryTitle) {
        settingsPage.updateSuccessStory(categoryTitle);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Success story updated successfully."),
                "❌ Success story updated message not found or incorrect!"
        );
    }

    @Test(dataProvider = "deleteSuccessStory", dataProviderClass = SettingsDataProvider.class, priority = 8, enabled = false)
    public void testDeleteSuccessStory(String categoryTitle) {
        settingsPage.deleteSuccessStory(categoryTitle);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Success story deleted successfully."),
                "❌ Success story deleted message not found or incorrect!"
        );
    }

    @Test(priority = 9)
    public void testViewTermsAndConditions() {
        settingsPage.viewTermsAndConditions();
        Assert.assertTrue(
                settingsPage.isTextDisplayed("Sample Terms and Conditions Template"),
                "❌ Sample Terms and Conditions Template Message not found or incorrect!"
        );
    }

    @Test(dataProvider = "addEventSchedule", dataProviderClass = SettingsDataProvider.class, priority = 10)
    public void testAddEventSchedule(String eventScheduleTitle, String eventScheduleMapLink, String eventScheduleDescription) {
        settingsPage.addEventSchedule(eventScheduleTitle, eventScheduleMapLink, eventScheduleDescription);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Event added successfully."),
                "❌ Event added Message not found or incorrect!"
        );
    }

    @Test(dataProvider = "updateEventSchedule", dataProviderClass = SettingsDataProvider.class, priority = 11)
    public void testUpdateEventSchedule(String eventScheduleTitle, String updatedEventTitle) {
        settingsPage.updateEventSchedule(eventScheduleTitle, updatedEventTitle);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Event updated successfully."),
                "❌ Event updated Message not found or incorrect!"
        );
    }

    @Test(dataProvider = "deleteEventSchedule", dataProviderClass = SettingsDataProvider.class, priority = 12)
    public void testDeleteEventSchedule(String eventScheduleTitle) {
        settingsPage.deleteEventSchedule(eventScheduleTitle);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Event scheduling deleted successfully."),
                "❌ Event scheduling deleted message not found or incorrect!"
        );
    }

    @Test(dataProvider = "addVirtualVolunteering", dataProviderClass = SettingsDataProvider.class, priority = 13)
    public void testAddVirtualVolunteering(String virtualVolunteeringTitle, String virtualVolunteeringDescription, String virtualVolunteeringVideoLink) {
        settingsPage.addVirtualVolunteering(virtualVolunteeringTitle, virtualVolunteeringDescription, virtualVolunteeringVideoLink);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Virtual volunteering added successfully."),
                "❌ Virtual volunteering added Message not found or incorrect!"
        );
    }

    @Test(dataProvider = "editVirtualVolunteering", dataProviderClass = SettingsDataProvider.class, priority = 14)
    public void testEditVirtualVolunteering(String virtualVolunteeringTitle, String virtualVolunteeringDescription, String virtualVolunteeringVideoLink) {
        settingsPage.editVirtualVolunteering(virtualVolunteeringTitle, virtualVolunteeringDescription, virtualVolunteeringVideoLink);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Virtual volunteering updated successfully."),
                "❌ Virtual volunteering updated Message not found or incorrect!"
        );
    }

    @Test(dataProvider = "deleteVirtualVolunteering", dataProviderClass = SettingsDataProvider.class, priority = 15)
    public void testDeleteVirtualVolunteering(String virtualVolunteeringTitle, String virtualVolunteeringDescription, String virtualVolunteeringVideoLink) {
        settingsPage.deleteVirtualVolunteering(virtualVolunteeringTitle, virtualVolunteeringDescription, virtualVolunteeringVideoLink);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Virtual volunteering deleted successfully."),
                "❌ Virtual volunteering deleted Message not found or incorrect!"
        );
    }
}
