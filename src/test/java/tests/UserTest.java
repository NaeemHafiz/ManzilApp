package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.UserPage;
import testdata.UserProvider;

public class UserTest extends BaseTest {

    UserPage userPage;
    LoginPage loginPage;

    @BeforeMethod
    public void beforeTest() throws Exception {

        setUp();
        loginPage = new LoginPage(driver);
        loginPage.loginDefaultUser(DEFAULT_EMAIL, DEFAULT_PASSWORD); // Login before every test
        userPage = new UserPage(driver);
    }

    @Test(dataProvider = "addUserData", dataProviderClass = UserProvider.class, priority = 1)
    public void testAddUser(String fullName, String email, String phonNumber, String password) {
        userPage.addUser(fullName, email, phonNumber, password);
        // Assert user email is displayed in the list
        Assert.assertTrue(userPage.isUserEmailDisplayed(email),
                "Newly added user email is NOT displayed in the list: " + email);
    }

    @Test(dataProvider = "editUserData", dataProviderClass = UserProvider.class, priority = 2)
    public void testEditUser(String fullName, String phonNumber) {

        String existingEmail = UserProvider.lastAddedEmail; // stored after addUser
        userPage.editUser(fullName, phonNumber);
        // Assert user email is displayed in the list
        Assert.assertTrue(userPage.isUserEmailDisplayed(existingEmail),
                "User email is NOT displayed after editing: " + existingEmail);
    }

    @Test(priority = 3)
    public void testDeleteUser() {

        String emailToDelete = UserProvider.lastAddedEmail;
        userPage.deleteUser(emailToDelete);
        Assert.assertFalse(userPage.isUserEmailDisplayed(emailToDelete),
                "User still exists after delete: " + emailToDelete);
    }

    @AfterMethod
    public void afterTest() {
        tearDown();
    }
}
