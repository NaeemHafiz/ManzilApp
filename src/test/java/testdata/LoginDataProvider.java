package testdata;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginCredentials")
    public static Object[][] getLoginData() {
        return new Object[][]{
                {"anwargilani@gmail.com", "Manzil@123"},       // valid credentials
//                {"user1@bank.com", "wrongpass"},              // invalid password
//                {"invalid@bank.com", "abcdef"},               // invalid email and password
//                {"user1@bank.com", "Manzil@123"},             // correct password, wrong email
//                {"", ""},                                     // both email and password empty
//                {"", "123456"},                               // empty email
//                {"user2@bank.com", ""},                       // empty password
//                {"user2bank.com", "abcdef"},                  // email missing '@'
//                {"user2@bankcom", "abcdef"},                  // email missing domain dot
//                {"user2@bank.com", "123"},                    // password too short
//                {"user2@bank.com", "veryverylongpassword1234567890"}, // password too long
//                {"   ", "   "},                               // email and password are spaces
//                {"user@bank.com ", "abc123"},                 // email has trailing space
//                {"USER@BANK.COM", "Manzil@123"},             // email case sensitivity
//                {"anwargilani@gmail.com", "manzil@123"}      // password case sensitivity
        };
    }
}
