package tests;

import base.BaseTest;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import testdata.LoginDataProvider;

@Listeners({AllureTestNg.class})
public class LoginTest extends BaseTest {

    LoginPage loginPage;

    @BeforeMethod
    public void beforeTest() throws Exception {
        setUp();
        loginPage = new LoginPage(driver);
    }

    @Test(dataProvider = "loginCredentials", dataProviderClass = LoginDataProvider.class)
    public void testLogin(String email, String password) {
        loginPage.loginDefaultUser(email, password);
        Assert.assertTrue(loginPage.isDashboardVisible(), "Login failed for: " + email);
    }

    @AfterMethod
    public void afterTest() {
        tearDown();
    }
}
