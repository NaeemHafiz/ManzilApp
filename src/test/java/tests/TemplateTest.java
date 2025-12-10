package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.TemplatePage;
import testdata.TemplateDataProvider;

public class TemplateTest extends BaseTest {

    TemplatePage templatePage;
    LoginPage loginPage;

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

        Assert.assertTrue(templatePage.isTemplateDisplayed(templateName),
                "Template NOT found after ADD: " + templateName);
    }

    @Test(dataProvider = "addTemplateItem", dataProviderClass = TemplateDataProvider.class, priority = 2)
    public void testAddTemplateItem(String templateItemName) throws InterruptedException {
        templatePage.addTemplateItem(templateItemName);
//        Assert.assertTrue(templatePage.isTemplateDisplayed(templateItemName),
//                "Template Item NOT found after ADD: " + templateItemName);
    }

    @Test(dataProvider = "addKeyIndicator", dataProviderClass = TemplateDataProvider.class, priority = 3)
    public void testAddKeyIndicator(String keyIndicator) {

        templatePage.addIndicatorItem(keyIndicator);

//        Assert.assertTrue(templatePage.isDeletedTemplateDisplayed(nameToDelete),
//                "Template should be visible before delete");

    }


    // --------------------------
    // 2. EDIT TEMPLATE
    // --------------------------
    @Test(dataProvider = "editTemplate", dataProviderClass = TemplateDataProvider.class, priority = 2, enabled = false)
    public void testEditTemplate(String updatedName) {

        templatePage.editTemplate(updatedName);

        Assert.assertTrue(templatePage.isTemplateDisplayed(updatedName),
                "Template NOT found after EDIT: " + updatedName);
    }

    // --------------------------
    // 3. COPY TEMPLATE
    // --------------------------
    @Test(dataProvider = "copyTemplateData", dataProviderClass = TemplateDataProvider.class, priority = 3, enabled = false)
    public void testCopyTemplate(String copiedName) throws InterruptedException {

        templatePage.copyTemplate(copiedName);
        Thread.sleep(3000);
        Assert.assertTrue(templatePage.isTemplateDisplayed(copiedName),
                "Template NOT found after COPY: " + copiedName);
    }

    // --------------------------
    // 4. DELETE TEMPLATE
    // --------------------------
    @Test(dataProvider = "deleteTemplateData", dataProviderClass = TemplateDataProvider.class, priority = 4, enabled = false)
    public void testDeleteTemplate(String nameToDelete) {

        templatePage.deleteTemplate();

        Assert.assertTrue(templatePage.isDeletedTemplateDisplayed(nameToDelete),
                "Template should be visible before delete");

    }

}
