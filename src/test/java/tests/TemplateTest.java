package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.TemplatePage;
import testdata.TemplateDataProvider;

import java.io.File;

public class TemplateTest extends BaseTest {

    TemplatePage templatePage;
    LoginPage loginPage;

    @BeforeSuite
    public void beforeSuite() {
        cleanAllureResults();
    }

    @BeforeMethod
    public void beforeTest() throws Exception {
        setUp();
        loginPage = new LoginPage(driver);
        loginPage.loginDefaultUser(DEFAULT_EMAIL, DEFAULT_PASSWORD);
        templatePage = new TemplatePage(driver);
    }

    // --------------------------
    // 1. ADD TEMPLATE
    // --------------------------
    @Test(dataProvider = "addTemplate", dataProviderClass = TemplateDataProvider.class, priority = 1)
    public void testAddTemplate(String templateName) {

        templatePage.addTemplate(templateName);

        Assert.assertTrue(templatePage.isElementDisplayed(templateName),
                "Template NOT found after ADD: " + templateName);
    }

    @Test(dataProvider = "addTemplateItem", dataProviderClass = TemplateDataProvider.class, priority = 2)
    public void testAddTemplateItem(String templateItemName, String templateName) {
        templatePage.addTemplateItem(templateItemName, templateName);
        Assert.assertTrue(templatePage.isElementDisplayed(templateItemName),
                "Template Item NOT found after ADD: " + templateItemName);
    }

    @Test(dataProvider = "addKeyIndicator", dataProviderClass = TemplateDataProvider.class, priority = 3)
    public void testAddKeyIndicator(String keyIndicator, String templateName, String itemName) {

        templatePage.addIndicatorItem(keyIndicator, templateName, itemName);

        Assert.assertTrue(templatePage.isElementDisplayed(keyIndicator),
                "Template should be visible before delete");

    }

    @Test(dataProvider = "addKeyIndicatorAttribute", dataProviderClass = TemplateDataProvider.class, priority = 4)
    public void testAddKeyIndicatorAttribute(String keyIndicatorAttribute, String minValue, String maxValue, String keyIndicator, String templateName, String itemName) throws InterruptedException {

        templatePage.addIndicatorItemAttribute(keyIndicatorAttribute, minValue, maxValue, keyIndicator, templateName, itemName);

        Assert.assertTrue(templatePage.isElementDisplayed(keyIndicatorAttribute),
                "Attribute should be visible after add");

    }


    // --------------------------
    // 2. EDIT TEMPLATE
    // --------------------------
    @Test(dataProvider = "editTemplate", dataProviderClass = TemplateDataProvider.class, priority = 5)
    public void testEditTemplate(String updatedName) {

        templatePage.editTemplate(updatedName);

        Assert.assertTrue(templatePage.isElementDisplayed(updatedName),
                "Template NOT found after EDIT: " + updatedName);
    }

    // --------------------------
    // 3. COPY TEMPLATE
    // --------------------------
    @Test(dataProvider = "copyTemplateData", dataProviderClass = TemplateDataProvider.class, priority = 6)
    public void testCopyTemplate(String copiedName) throws InterruptedException {

        templatePage.copyTemplate(copiedName);
        Thread.sleep(3000);
        Assert.assertTrue(templatePage.isElementDisplayed(copiedName),
                "Template NOT found after COPY: " + copiedName);
    }

    // --------------------------
    // 4. DELETE TEMPLATE
    // --------------------------
    @Test(dataProvider = "deleteTemplateData", dataProviderClass = TemplateDataProvider.class, priority = 7)
    public void testDeleteTemplate(String nameToDelete) {

        templatePage.deleteTemplate();

        Assert.assertTrue(templatePage.isTemplateDeleted(nameToDelete),
                "Template should be deleted but it is still visible!");
    }

    public static void cleanAllureResults() {
        File allureResults = new File("target/allure-results");
        if (allureResults.exists()) {
            for (File file : allureResults.listFiles()) {
                file.delete();
            }
        }
    }


}
