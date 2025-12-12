package testdata;

import org.testng.annotations.DataProvider;

public class TemplateDataProvider {

    public static String addedTemplate;
    public static String editedTemplate;
    public static String copiedTemplate;
    public static String addedTemplateItem;
    public static String addedKeyIndicator;
    public static String addedKeyIndicatorAttribute;

    // --------------------------
    // ADD TEMPLATE
    // --------------------------
    @DataProvider(name = "addTemplate")
    public Object[][] getAddTemplateData() {
        addedTemplate = generateRandomTemplate();
        return new Object[][]{
                {addedTemplate}
        };
    }

    // --------------------------
    // ADD KeyIndicator
    // --------------------------
    @DataProvider(name = "addKeyIndicator")
    public Object[][] getAddKeyIndicatorData() {
        addedKeyIndicator = generateRandomKeyIndicator();
        return new Object[][]{
                {addedKeyIndicator, addedTemplate, addedTemplateItem}
        };
    }

    // --------------------------
    // ADD Key Indicator Attribute
    // --------------------------
    @DataProvider(name = "addKeyIndicatorAttribute")
    public Object[][] getAddKeyIndicatorAttributeData() {
        addedKeyIndicatorAttribute = generateRandomKeyIndicatorAttribute();
        return new Object[][]{
                {addedKeyIndicatorAttribute, "12", "13", addedKeyIndicator, addedTemplate, addedTemplateItem}
        };
    }

    @DataProvider(name = "addTemplateItem")
    public Object[][] getAddTemplateItemData() {
        addedTemplateItem = generateRandomTemplateItem();
        return new Object[][]{
                {addedTemplateItem, addedTemplate}
        };
    }

    // --------------------------
    // EDIT TEMPLATE
    // --------------------------
    @DataProvider(name = "editTemplate")
    public Object[][] getEditTemplateData() {

        // IMPORTANT: editedTemplate depends on addedTemplate
        editedTemplate = addedTemplate + " Edited";

        return new Object[][]{
                {editedTemplate}
        };
    }

    // --------------------------
    // COPY TEMPLATE
    // --------------------------
    @DataProvider(name = "copyTemplateData")
    public Object[][] getCopyTemplateData() {

        // copiedTemplate depends on editedTemplate
        copiedTemplate = editedTemplate + "Copy";

        return new Object[][]{
                {copiedTemplate}
        };
    }

    // --------------------------
    // DELETE LAST TEMPLATE
    // --------------------------
    @DataProvider(name = "deleteTemplateData")
    public Object[][] getDeleteTemplateData() {
        return new Object[][]{
                {copiedTemplate}   // delete the last created template
        };
    }

    // --------------------------
    // GENERATORS
    // --------------------------
    public static String generateRandomTemplate() {
        return getRandomString() + " Template";
    }

    private static String getRandomString() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            int index = (int) (Math.random() * chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }

    public static String generateRandomTemplateItem() {
        return getRandomString() + " Template Item";
    }

    public static String generateRandomKeyIndicator() {
        return getRandomString() + " KeyIndicator";
    }

    public static String generateRandomKeyIndicatorAttribute() {
        return getRandomString() + " KeyIndicatorAttribute";
    }

}
