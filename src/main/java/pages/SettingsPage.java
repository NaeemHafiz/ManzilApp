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

    private final By updateButton = AppiumBy.xpath("//android.widget.Button[@text=\"Update\"]");
    private final By deleteButton = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF014\"])[1]");
    private final By confirmYesButton = AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");
    private final By successStoriesText = AppiumBy.xpath("//android.widget.TextView[@text=\"Success Stories\"]");
    private final By addSuccessStoryButton = AppiumBy.xpath("//android.widget.TextView[@text=\"+\"]");
    private final By selectProjectDropdown = AppiumBy.xpath("//crc6486af4e8104107bae.LayoutViewGroupExt[@content-desc=\"Drop down buttondouble tap to activate\"]");
    private final By selectProjectDropdownValue = AppiumBy.xpath("//android.widget.EditText[@text=\"Title\"]");
    private final By inputTextFieldTitle = AppiumBy.xpath("//android.widget.EditText[@text=\"Title\"]");
    private final By inputTextFieldDescription = AppiumBy.xpath("//android.widget.EditText[@text=\"Description\"]");
    private final By saveCategoryButton = AppiumBy.xpath("//android.widget.Button[@text=\"Save\"]");
    private final By editSuccessStoryButton = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF304\"])[1]");
    private final By successStoryUpdateButton = AppiumBy.xpath("//android.widget.Button[@text=\"Update\"]");
    private final By successStoryDeleteButton = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF014\"])[1]");

    // Terms and Conditions
    private final By termsAndConditionsText = AppiumBy.xpath("//android.widget.TextView[@text=\"Terms and Conditions\"]");
    //Event Scheduling
    private final By eventSchedulingText = AppiumBy.xpath("//android.widget.TextView[@text=\"Event Scheduling\"]");
    private final By addEventSchedulingIcon = AppiumBy.xpath("//android.widget.TextView[@text=\"+\"]");
    private final By subscriberDropdownIcon = AppiumBy.xpath("//crc6486af4e8104107bae.LayoutViewGroupExt[@content-desc=\"Drop down buttondouble tap to activate\"]");
    private final By textClick = AppiumBy.xpath("//android.widget.TextView[@text=\"Add Event Scheduling\"]");
    private final By subscriberDropdownValue = AppiumBy.xpath("//android.widget.EditText[@text='Title']");
    private final By eventScheduleTitleInputField = AppiumBy.xpath("//android.widget.EditText[@text='Title']");
    private final By eventScheduleMapLinkInputField = AppiumBy.xpath("//android.widget.EditText[@text=\"map link, meeting link...\"]");
    private final By eventScheduleDescriptionInputField = AppiumBy.xpath("//android.widget.EditText[@text=\"Description\"]");
    private final By eventScheduleSaveBtn = AppiumBy.xpath("//android.widget.Button[@text=\"Save\"]");
    private final By editEventScheduleIcon = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF304\"])[1]");
    private final By deleteEventScheduleIcon = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF014\"])[1]");
    private final By eventScheduleUpdateBtn = AppiumBy.xpath("//android.widget.Button[@text=\"Update\"]");

    // Virtual Volunteering
    private final By virtualVolunteeringText = AppiumBy.xpath("//android.widget.TextView[@text=\"Virtual Volunteering\"]");
    private final By addVirtualVolunteeringIcon = AppiumBy.xpath("//android.widget.TextView[@text=\"+\"]");
    private final By virtualVolunteeringTitleInputTextField = AppiumBy.xpath("//android.widget.EditText[@text=\"Title\"]");
    private final By virtualVolunteeringDescriptionInputTextField = AppiumBy.xpath("//android.widget.EditText[@text=\"Description\"]");
    private final By virtualVolunteeringVideoLinkInputTextField = AppiumBy.xpath("//android.widget.EditText[@text=\"Paste video or page link here...\"]");
    private final By virtualVolunteeringSaveBtn = AppiumBy.xpath("//android.widget.Button[@text=\"Save\"]");
    private final By virtualVolunteeringEditBtn = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF304\"])[1]");
    private final By virtualVolunteeringDeleteBtn = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF014\"])[1]");

    // Categories
    private final By categoriesText = AppiumBy.xpath("//android.widget.TextView[@text=\"Categories\"]");
    private final By addCategoryIcon = AppiumBy.xpath("//android.widget.TextView[@text=\"+\"]");
    private final By categoryNameInputField = AppiumBy.xpath("//android.widget.EditText[@text=\"Category Name\"]");
    private final By categorySaveBtn = AppiumBy.xpath("//android.widget.Button[@text=\"Save\"]");
    private final By editCategoryIcon = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF304\"])[1]");
    private final By deleteCategoryIcon = AppiumBy.xpath("(//android.widget.TextView[@text=\"\uF014\"])[1]");
    private final By categoryUpdateBtn = AppiumBy.xpath("//android.widget.Button[@text=\"Update\"]");

    // Twitter ImageView
    private final By twitterImageView = AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.ImageView");
    private final By facebookImageView = AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ImageView");
    private final By instagramImageView = AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[3]/android.view.ViewGroup");
    private final By youtubeImageView = AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.ImageView");
    private final By googleChromeText = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.android.chrome:id/title\"]");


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

    public void deleteFaq(String answer) {
        click(settingsMenuItem);
        click(faqText);
        click(deleteButton);
        click(confirmYesButton);
    }

    public void addSuccessStory(String categoryTitle, String categoryDescription) {
        click(settingsMenuItem);
        click(successStoriesText);
        click(addSuccessStoryButton);
        click(okLicenseButton);
        click(selectProjectDropdown);
        click(selectProjectDropdownValue);
        type(inputTextFieldTitle, categoryTitle);
        type(inputTextFieldDescription, categoryDescription);
        click(saveCategoryButton);
    }

    public void updateSuccessStory(String categoryTitle) {
        click(settingsMenuItem);
        click(successStoriesText);
        click(editSuccessStoryButton);
        click(okLicenseButton);
        click(successStoryUpdateButton);
    }

    public void deleteSuccessStory(String categoryTitle) {
        click(settingsMenuItem);
        click(successStoriesText);
        click(successStoryDeleteButton);
        click(confirmYesButton);
    }

    public void viewTermsAndConditions() {
        click(settingsMenuItem);
        click(termsAndConditionsText);
    }

    public void addEventSchedule(String eventScheduleTitle, String eventScheduleMapLink, String eventScheduleDescription) {
        click(settingsMenuItem);
        click(eventSchedulingText);
        click(addEventSchedulingIcon);
        click(okLicenseButton);
        click(subscriberDropdownIcon);
        click(subscriberDropdownValue);
        click(textClick);
        type(eventScheduleTitleInputField, eventScheduleTitle);
        type(eventScheduleMapLinkInputField, eventScheduleMapLink);
        type(eventScheduleDescriptionInputField, eventScheduleDescription);
        click(eventScheduleSaveBtn);
    }

    public void updateEventSchedule(String eventScheduleTitle, String updatedEventTitle) {
        click(settingsMenuItem);
        click(eventSchedulingText);
        click(editEventScheduleIcon);
        click(okLicenseButton);
        click(eventScheduleUpdateBtn);
    }

    public void deleteEventSchedule(String eventScheduleTitle) {
        click(settingsMenuItem);
        click(eventSchedulingText);
        click(deleteEventScheduleIcon);
        click(confirmYesButton);
    }

    public void addVirtualVolunteering(String virtualVolunteeringTitle, String virtualVolunteeringDescription, String virtualVolunteeringVideoLink) {
        click(settingsMenuItem);
        click(virtualVolunteeringText);
        click(addVirtualVolunteeringIcon);
        type(virtualVolunteeringTitleInputTextField, virtualVolunteeringTitle);
        type(virtualVolunteeringDescriptionInputTextField, virtualVolunteeringDescription);
        type(virtualVolunteeringVideoLinkInputTextField, virtualVolunteeringVideoLink);
        click(virtualVolunteeringSaveBtn);
    }

    public void editVirtualVolunteering(String virtualVolunteeringTitle, String virtualVolunteeringDescription, String virtualVolunteeringVideoLink) {
        click(settingsMenuItem);
        click(virtualVolunteeringText);
        click(virtualVolunteeringEditBtn);
        click(virtualVolunteeringSaveBtn);
    }

    public void deleteVirtualVolunteering(String virtualVolunteeringTitle, String virtualVolunteeringDescription, String virtualVolunteeringVideoLink) {
        click(settingsMenuItem);
        click(virtualVolunteeringText);
        click(virtualVolunteeringDeleteBtn);
        click(confirmYesButton);
    }

    public void addCategory(String categoryName) {
        click(settingsMenuItem);
        click(categoriesText);
        click(addCategoryIcon);
        type(categoryNameInputField, categoryName);
        click(categorySaveBtn);
    }

    public void editCategory(String categoryName) {
        click(settingsMenuItem);
        click(categoriesText);
        click(editCategoryIcon);
        click(categoryUpdateBtn);
    }

    public void deleteCategory(String categoryName) {
        click(settingsMenuItem);
        click(categoriesText);
        click(deleteCategoryIcon);
        click(confirmYesButton);
    }

    public void openTwitterApp() {
        click(settingsMenuItem);
        click(twitterImageView);
    }

    public void openFacebookApp() {
        click(settingsMenuItem);
        click(facebookImageView);
    }

    public void openInstagramApp() {
        click(settingsMenuItem);
        click(instagramImageView);
    }

    public void openYoutubeApp() {
        click(settingsMenuItem);
        click(youtubeImageView);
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

    public boolean isTextDisplayed(String expectedMessage) {
        try {
            WebElement toastMessageEle =
                    driver.findElement(By.xpath("//android.widget.TextView[@text=\"Sample Terms and Conditions Template\"]"));
            return toastMessageEle.getText().equals(expectedMessage);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isGoogleTextDisplayed(String expectedMessage) {
        try {
            WebElement toastMessageEle =
                    driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.android.chrome:id/title\"]"));
            return toastMessageEle.getText().equals(expectedMessage);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isYoutubeTextDisplayed(String expectedMessage) {
        try {
            WebElement toastMessageEle =
                    driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.android.permissioncontroller:id/permission_message\"]"));
            return toastMessageEle.getText().equals(expectedMessage);
        } catch (Exception e) {
            return false;
        }
    }


}
