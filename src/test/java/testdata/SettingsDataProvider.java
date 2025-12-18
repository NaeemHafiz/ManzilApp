package testdata;

import org.testng.annotations.DataProvider;

import static base.BasePage.getRandomString;
import static testdata.TemplateDataProvider.generateRandomTemplate;

public class SettingsDataProvider {
    public static String addedFullName;
    public static String addedQuestion;
    public static String addedAnswer;
    public static String editedAnswer;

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
    // EDIT TEMPLATE
    // --------------------------
    @DataProvider(name = "updateFaq")
    public Object[][] getUpdateFaqData() {

        editedAnswer = addedAnswer + " Edited";

        return new Object[][]{
                { editedAnswer }
        };
    }


    public static String generateRandomQuestion() {
        return getRandomString() + " Faq Question";
    }

    public static String generateRandomAnswer() {
        return getRandomString() + " Faq Answer";
    }

}
