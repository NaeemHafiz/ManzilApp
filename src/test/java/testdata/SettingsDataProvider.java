package testdata;

import org.testng.annotations.DataProvider;

import static base.BasePage.getRandomString;
import static testdata.TemplateDataProvider.generateRandomTemplate;

public class SettingsDataProvider {
    public static String addedFullName;
    public static String addedQuestion;
    public static String addedAnswer;
    public static String editedAnswer;
    public static String addedSuccessStoryTitle;
    public static String addedSuccessStoryDescription;
    public static String editedCategoryTitle;
    public static String addEventScheduleTitle;
    public static String addEventScheduleDescription;
    public static String updateEventScheduleTitle;
    public static String addVirtualVolunteeringTitle;
    public static String addVirtualVolunteeringDescription;
    public static String addCategoryName;


    // --------------------------
    //
    // --------------------------
    @DataProvider(name = "addFullName")
    public Object[][] getAddTemplateData() {
        addedFullName = generateRandomTemplate();
        return new Object[][]{
                {addedFullName}
        };
    }

    @DataProvider(name = "changePassword")
    public Object[][] getChangePasswordData() {

        return new Object[][]{
                {"Manzil@123", "Manzil@123", "Manzil@123"}
        };
    }

    @DataProvider(name = "saveFaq")
    public Object[][] getSaveFaqData() {
        addedQuestion = generateRandomQuestion();
        addedAnswer = generateRandomAnswer();

        return new Object[][]{
                {addedQuestion, addedAnswer}
        };
    }

    // --------------------------
    // EDIT FAQ
    // --------------------------
    @DataProvider(name = "updateFaq")
    public Object[][] getUpdateFaqData() {

        editedAnswer = addedAnswer + " Edited";

        return new Object[][]{
                {editedAnswer}
        };
    }

    // --------------------------
    // DELETE FAQ
    // --------------------------
    @DataProvider(name = "deleteFaq")
    public Object[][] getDeleteFaqData() {

        return new Object[][]{
                {editedAnswer}
        };
    }

    // --------------------------
    // Success Story
    // --------------------------
    @DataProvider(name = "addSuccessStory")
    public Object[][] getSuccessStoryData() {
        addedSuccessStoryTitle = generateRandomTitle();
        addedSuccessStoryDescription = generateRandomDescription();

        return new Object[][]{
                {addedSuccessStoryTitle, addedSuccessStoryDescription}
        };
    }

    // --------------------------
    // updateSuccessStory
    // --------------------------
    @DataProvider(name = "updateSuccessStory")
    public Object[][] getUpdateSuccessStoryData() {

        editedCategoryTitle = addedSuccessStoryTitle + " Edited";

        return new Object[][]{
                {editedCategoryTitle}
        };
    }

    // --------------------------
    // DELETE Success Story
    // --------------------------
    @DataProvider(name = "deleteSuccessStory")
    public Object[][] getDeleteSuccessStoryData() {

        return new Object[][]{
                {editedCategoryTitle}
        };
    }

    @DataProvider(name = "addEventSchedule")
    public Object[][] getEventScheduleData() {
        addEventScheduleTitle = generateRandomEventTitle();
        addEventScheduleDescription = generateRandomEventDescription();

        return new Object[][]{
                {addEventScheduleTitle, "http://192.168.1.0:600/", addEventScheduleDescription}
        };
    }

    // --------------------------
    // EDIT FAQ
    // --------------------------
    @DataProvider(name = "updateEventSchedule")
    public Object[][] getUpdateEventScheduleData() {

        updateEventScheduleTitle = addEventScheduleTitle + " Edited";

        return new Object[][]{
                {addEventScheduleTitle, updateEventScheduleTitle}
        };
    }

    // --------------------------
    // DELETE Success Story
    // --------------------------
    @DataProvider(name = "deleteEventSchedule")
    public Object[][] getDeleteEventScheduleData() {

        return new Object[][]{
                {addEventScheduleTitle}
        };
    }

    @DataProvider(name = "addVirtualVolunteering")
    public Object[][] getAddVirtualVolunteeringData() {
        addVirtualVolunteeringTitle = generateRandomVirtualVolunteeringTitle();
        addVirtualVolunteeringDescription = generateRandomVirtualVolunteeringDescription();

        return new Object[][]{
                {addVirtualVolunteeringTitle, addVirtualVolunteeringDescription, "http://192.168.1.0:600/"}
        };
    }

    @DataProvider(name = "editVirtualVolunteering")
    public Object[][] getEditVirtualVolunteeringData() {
        addVirtualVolunteeringTitle = generateRandomVirtualVolunteeringTitle();
        addVirtualVolunteeringDescription = generateRandomVirtualVolunteeringDescription();

        return new Object[][]{
                {addVirtualVolunteeringTitle, addVirtualVolunteeringDescription, "http://192.168.1.0:600/"}
        };
    }

    @DataProvider(name = "deleteVirtualVolunteering")
    public Object[][] getDeleteVirtualVolunteeringData() {
        addVirtualVolunteeringTitle = generateRandomVirtualVolunteeringTitle();
        addVirtualVolunteeringDescription = generateRandomVirtualVolunteeringDescription();

        return new Object[][]{
                {addVirtualVolunteeringTitle, addVirtualVolunteeringDescription, "http://192.168.1.0:600/"}
        };
    }

    @DataProvider(name = "addCategory")
    public Object[][] getAddCategoryData() {
        addCategoryName = generateRandomCategoryName();

        return new Object[][]{
                {addCategoryName}
        };
    }

    @DataProvider(name = "editCategory")
    public Object[][] getEditCategoryData() {
        addCategoryName = generateRandomCategoryName();

        return new Object[][]{
                {addCategoryName}
        };
    }

    @DataProvider(name = "deleteCategory")
    public Object[][] getDeleteCategoryData() {
        addCategoryName = generateRandomCategoryName();

        return new Object[][]{
                {addCategoryName}
        };
    }

    public static String generateRandomQuestion() {
        return getRandomString() + " Faq Question";
    }

    public static String generateRandomAnswer() {
        return getRandomString() + " Faq Answer";
    }

    public static String generateRandomTitle() {
        return getRandomString() + " Category Title";
    }

    public static String generateRandomVirtualVolunteeringTitle() {
        return getRandomString() + " Virtual Volunteering Title";
    }

    public static String generateRandomVirtualVolunteeringDescription() {
        return getRandomString() + " Virtual Volunteering Description";
    }

    public static String generateRandomDescription() {
        return getRandomString() + " Category Description";
    }

    public static String generateRandomEventTitle() {
        return getRandomString() + " event Title";
    }

    public static String generateRandomEventDescription() {
        return getRandomString() + " event Description";
    }

    public static String generateRandomCategoryName() {
        return getRandomString() + " Category Name";
    }

}
