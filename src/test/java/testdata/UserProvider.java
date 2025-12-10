package testdata;

import org.testng.annotations.DataProvider;

import java.util.UUID;

public class UserProvider {

    public static String lastAddedEmail;


    @DataProvider(name = "addUserData")
    public static Object[][] getUserData() {
        lastAddedEmail = generateRandomEmail();
        return new Object[][]{
                {"Test User", lastAddedEmail, "03136111286", "qwerty123"},       // valid Data
//                {"", "", "", ""},
//                {"", "test@mail.com", "03131234567", "qwerty123"},
//                {"Test User", "alimirzagt1mail.com", "03131234567", "qwerty123"},
//                {"Test User", "alimirzagt1@", "03131234567", "qwerty123"},
//                {"Test User", "alimi rzagt1@mail.com", "03131234567", "qwerty123"},
//                {"Test User", "test@mail.com", "03131", "qwerty123"},
//                {"Test User", "test@mail.com", "03abc112286", "qwerty123"},
//                {"Test User", "test@mail.com", "0313-611-1286", "qwerty123"},
//                {"Test User", "test@mail.com", "03131234567", "123"},
//                {"Test User", "test@mail.com", "03131234567", "qwerty"},
//                {"Test User", "test@mail.com", "03131234567", "12345678"},
//                {"<script>", "test@mail.com", "03131234567", "qwerty123"},
//                {"Test User", "test@mail.com", "03131234567", "' OR 1=1 --"},
//                {"ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMNOPQRSTUVWXYZ", "test@mail.com", "03131234567", "qwerty123"},
//                {"Test User", "alimirzagt1@yahoo.com", "03136111286", "qwerty123"}

        };
    }

    @DataProvider(name = "editUserData")
    public static Object[][] getEditUserData() {
        return new Object[][]{
                {"Test User", "03136111286"}   // only name + phone
        };
    }

    public static String generateRandomEmail() {
        String randomString = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        return randomString + "@example.com";
    }
}
