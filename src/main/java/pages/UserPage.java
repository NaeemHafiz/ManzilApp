package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;

public class UserPage extends BasePage {

    private final By usersMenuItem = AppiumBy.xpath("//*[@class='android.widget.TextView' and (@text='Users' or .='Users')]");
    private final By addUserIcon = AppiumBy.xpath("//*[@class='android.widget.TextView' and (@text='+' or .='+')]");
    private final By licenseOkButton = AppiumBy.xpath("//*[@class='android.widget.Button' and (@text='OK' or .='OK') and @resource-id='android:id/button3']");
    private final By fullNameTextField = AppiumBy.xpath("//*[@class='android.widget.EditText' and (@text='Full Name' or .='Full Name')]");
    private final By emailTextField = AppiumBy.xpath("//*[@class='android.widget.EditText' and (@text='Email' or .='Email')]");
    private final By selectRoleIcon = AppiumBy.xpath("//*[@class='crc6486af4e8104107bae.LayoutViewGroupExt']");
    private final By selectRoleButton = AppiumBy.xpath("//*[@class='android.widget.EditText' and (@text='Phone Number' or .='Phone Number')]");
    private final By phoneNumberTextField = AppiumBy.xpath("//*[@class='android.widget.EditText' and (@text='Phone Number' or .='Phone Number')]");
    private final By passwordTextField = AppiumBy.xpath("//*[@class='android.widget.EditText' and (@text='Password' or .='Password')]");
    private final By saveUserButton = AppiumBy.xpath("//*[@class='android.widget.Button' and (@text='Add' or .='Add')]");
    private final By featuresMenuItem = AppiumBy.xpath("//*[@class='android.widget.TextView' and (@text='Features' or .='Features')]");
    private final By successToastOkButton = AppiumBy.xpath("//*[@class = 'android.widget.Button' and (@text = 'OK' or . = 'OK') and @resource-id = 'android:id/button2']");
    private final By editUserIconFirst = AppiumBy.xpath("(//android.widget.TextView[@text=''])[1]");
    private final By deleteUserIconFirst = AppiumBy.xpath("(//android.widget.TextView[@text='\uF014'])[1]");
    private final By editFullNameInput = AppiumBy.xpath("(//android.widget.EditText)[1]");
    private final By editPhoneNumberInput = AppiumBy.xpath("(//android.widget.EditText)[2]");
    private final By saveInfoButton = AppiumBy.xpath("//android.widget.Button[@text='Save Info']");
    private final By confirmYesButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    private final By confirmOkButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button2']");


    // Replace hardcoded email with dynamic parameter
    private By userEmailInList(String email) {
        return By.xpath("//*[@class='android.widget.TextView' and (@text='" + email + "' or .='" + email + "')]");
    }

    public UserPage(AndroidDriver driver) {
        super(driver);
    }

    public void addUser(String fullName, String email, String phoneNumber, String password) {
        click(usersMenuItem);
        click(addUserIcon);
        click(licenseOkButton);
        type(fullNameTextField, fullName);
        type(emailTextField, email);
        click(selectRoleIcon);
        click(selectRoleButton);
        type(phoneNumberTextField, phoneNumber);
        type(passwordTextField, password);
        click(saveUserButton);
        click(successToastOkButton);
        click(featuresMenuItem);
        click(usersMenuItem);

    }

    public void editUser(String fullName, String phoneNumber) {
        click(usersMenuItem);
        click(editUserIconFirst);
        click(licenseOkButton);
        type(editFullNameInput, fullName);
        type(editPhoneNumberInput, phoneNumber);
        click(saveInfoButton);
        click(successToastOkButton);
        pullToRefresh();
    }

    public void deleteUser(String email) {

        click(usersMenuItem);
        click(deleteUserIconFirst);
        click(confirmYesButton);
        click(confirmOkButton);
        pullToRefresh();

    }

    public boolean isUserEmailDisplayed(String email) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(userEmailInList(email)));
            return driver.findElement(userEmailInList(email)).isDisplayed();
        } catch (Exception e) {
            System.out.println("User email not found in the list: " + email);
            return false;
        }
    }

    public void pullToRefresh() {
        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.30);
        int endY = (int) (size.height * 0.80);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }

}
