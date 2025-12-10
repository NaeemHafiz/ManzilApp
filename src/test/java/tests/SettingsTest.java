package tests;

import base.BaseTest;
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


    @Test(dataProvider = "addFullName", dataProviderClass = SettingsDataProvider.class, priority = 1)
    public void testEditProfile(String fullName) throws InterruptedException {
        settingsPage.editProfile(fullName);
    }
}
