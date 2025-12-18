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


    @Test(dataProvider = "addFullName", dataProviderClass = SettingsDataProvider.class, priority = 1,enabled = false)
    public void testEditProfile(String fullName) throws InterruptedException {
        settingsPage.editProfile(fullName);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Profile saved successfully!"),
                "❌ Toast message not found or incorrect!"
        );

    }
    @Test(dataProvider = "changePassword", dataProviderClass = SettingsDataProvider.class, priority = 2,enabled = false)
    public void testChangePassword(String oldPassword,String newPassword,String confirmNewPassword)  {
        settingsPage.changePassword(oldPassword,newPassword,confirmNewPassword);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("Password changed successfully."),
                "❌ Toast message not found or incorrect!"
        );

    }
    @Test(dataProvider = "saveFaq", dataProviderClass = SettingsDataProvider.class, priority = 3)
    public void testSaveFaq(String question,String answer)  {
        settingsPage.saveFaq(question,answer);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("FAQ added successfully."),
                "❌ Toast message not found or incorrect!"
        );

    }
    @Test(dataProvider = "updateFaq", dataProviderClass = SettingsDataProvider.class, priority = 4)
    public void testUpdateFaq(String answer) {
        settingsPage.updateFaq(answer);
        Assert.assertTrue(
                settingsPage.isToastDisplayed("FAQ updated successfully."),
                "❌ Toast message not found or incorrect!"
        );
    }


}
