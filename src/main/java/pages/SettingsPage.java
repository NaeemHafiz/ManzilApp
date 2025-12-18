package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SettingsPage extends BasePage {

    private final By settingsMenuItem =
            AppiumBy.xpath("//android.widget.TextView[@text='Settings']");

    private final By editProfileIcon =
            AppiumBy.xpath("//*[@class='android.widget.TextView' and (@text='→' or .='→')]");

    private final By saveInfoButton =
            AppiumBy.xpath("//android.widget.Button[@text='Save Info']");

    private final By okLicenseButton =
            AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button3']");

    private final By emailTextView =
            AppiumBy.xpath("//android.widget.TextView[@text='anwargilani@gmail.com']");


    private final By changePassword =
            AppiumBy.xpath("//android.widget.TextView[@text='Change Password']");

    private final By oldPasswordField =
            AppiumBy.xpath("//android.widget.EditText[@text='Old Password']");

    private final By newPasswordField =
            AppiumBy.xpath("//android.widget.EditText[@text='New Password']");

    private final By confirmNewPasswordField =
            AppiumBy.xpath("//android.widget.EditText[@text='Confirm Password']");

    private final By changePasswordButton =
            AppiumBy.xpath("//android.widget.Button[@text='Change Password']");


    private final By faqText =
            AppiumBy.xpath("//android.widget.TextView[@text='FAQs']");

    private final By addFaqButtonIcon =
            AppiumBy.xpath("//android.widget.TextView[@text='+']");

    private final By dropdownIcon = AppiumBy.xpath("//crc6486af4e8104107bae.LayoutViewGroupExt[@content-desc='Drop down buttondouble tap to activate']");

    private final By questionField =
            AppiumBy.xpath("//android.widget.EditText[@text='Question']");

    private final By answerField =
            AppiumBy.xpath("//android.widget.EditText[@text='Answer']");

    private final By saveButton =
            AppiumBy.xpath("//android.widget.Button[@text='Save']");

    private final By editButton =
            AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF304\"])[1]");

    private final By updateButton =
            AppiumBy.xpath("//android.widget.Button[@text=\"Update\"]");

    public SettingsPage(AndroidDriver driver) {
        super(driver);
    }


    public void editProfile(String fullName) {
        click(settingsMenuItem);
        click(editProfileIcon);
        click(okLicenseButton);
        waitForVisibility(emailTextView);
        click(saveInfoButton);
    }

    public void changePassword(String oldPassword, String newPassword, String confirmPassword) {
        click(settingsMenuItem);
        click(changePassword);
        type(oldPasswordField, oldPassword);
        type(newPasswordField, newPassword);
        type(confirmNewPasswordField, confirmPassword);
        click(changePasswordButton);
    }

    public void saveFaq(String question, String answer) {
        click(settingsMenuItem);
        click(faqText);
        click(addFaqButtonIcon);
        click(okLicenseButton);
        waitForVisibility(dropdownIcon);
        click(dropdownIcon);
        click(questionField);
        type(questionField, question);
        waitForVisibility(answerField);
        type(answerField, answer);
        click(saveButton);
    }


    public void updateFaq(String answer) {
        click(settingsMenuItem);
        click(faqText);
        click(editButton);
        click(okLicenseButton);
        click(updateButton);
    }

    public boolean isToastDisplayed(String expectedMessage) {
        try {
            WebElement toastMessageEle =
                    driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/message']"));
            return toastMessageEle.getText().equals(expectedMessage);
        } catch (Exception e) {
            return false;
        }
    }
}
