package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;

public class TemplatePage extends BasePage {

    private final By templateMenuItem = AppiumBy.xpath("//android.widget.TextView[@text='Templates']");
    private final By addTemplateIcon = AppiumBy.xpath("//android.widget.TextView[@text='+']");
    private final By templateField = AppiumBy.xpath("//android.widget.EditText[@text='Enter Template name']");
    private final By saveTemplateButton = AppiumBy.xpath("//android.widget.Button[@text='Save']");
    private final By featuresMenuItem = AppiumBy.xpath("//*[@class='android.widget.TextView' and (@text='Features' or .='Features')]");

    private final By copyTemplateButton = AppiumBy.xpath("(//android.widget.TextView[@text='\uF0C5'])[1]");
    private final By copyTemplatePopupField = AppiumBy.xpath("//android.widget.EditText[@text='New template name']");
    private final By copyTemplateOKButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    private final By successTemplateOKButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button2']");

    private final By editTemplateIcon = AppiumBy.xpath("(//android.widget.TextView[@text='\uF304'])[1]");
    private final By editTemplateField = AppiumBy.xpath("(//android.widget.EditText)[1]");
    private final By updateTemplateBtn = AppiumBy.xpath("//android.widget.Button[@text='Update']");

    // Dynamic delete icon for top-most template
    private final By deleteIcon = AppiumBy.xpath("(//android.widget.TextView[@text='\uF014'])[1]");

    // Delete Template confirmation
    private final By deleteOKButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button2']");
    private final By deleteYesButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button1']");

    // Add Template Items
    private final By addButton = AppiumBy.xpath("//android.widget.TextView[@text='+']");
    private final By templateItemNameField = AppiumBy.xpath("//android.widget.EditText[@text='Enter Item Name']");
    private final By templateSaveButton = AppiumBy.xpath("//android.widget.Button[@text='Save']");
    private final By template0kButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button2']");

    // Add Item Indicators (637,751)
    private final By addIndicatorButton = AppiumBy.xpath("//android.widget.TextView[@text='+']");
    private final By keyIndicatorNameField = AppiumBy.xpath("//android.widget.EditText[@text='Enter Key Indicator name']");
    private final By keyIndicatorSaveBtn = AppiumBy.xpath("//android.widget.Button[@text='Save']");
    private final By keyIndicatorSuccess = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button2']");

    // Add Attribute Button
    private final By addAttributeButton = AppiumBy.xpath("//android.widget.TextView[@text='+']");
    private final By okAttributeLicenseButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button3']");
    private final By attributeNameField = AppiumBy.xpath("//*[@text='Enter attribute name' or .='Enter attribute name']");
    private final By attributeDropdown1 = AppiumBy.xpath("(//*[@content-desc='Drop down buttondouble tap to activate'])[1]");
    private final By attributeDropdownOption = AppiumBy.xpath("//*[@text='Link To Items Atrribute' or .='Link To Items Atrribute']");
    private final By minValueField = AppiumBy.xpath("//*[@text='Min value / length' or .='Min value / length']");
    private final By maxValueField = AppiumBy.xpath("//*[@text='Max value / length' or .='Max value / length']");
    private final By secondDropdown = AppiumBy.xpath("(//*[@content-desc='Drop down buttondouble tap to activate'])[2]");
    private final By attributeViewGroup = AppiumBy.xpath("(//*[@class='android.view.ViewGroup'])[17]");
    private final By addAttributeText = AppiumBy.xpath("//android.widget.TextView[@text='Add Attribute']");

    private final By saveButton = AppiumBy.xpath("//*[@class='android.widget.Button' and (@text='Save' or .='Save')]");
    private final By okButton = AppiumBy.xpath("//*[@resource-id='android:id/button2']");
    private final By requiredSwitch0 = AppiumBy.xpath("(//android.widget.Switch)[1]");
    private final By analyticsIndicatorSwitch1 = AppiumBy.xpath("(//android.widget.Switch)[2]");
    private final By performanceIndicatorSwitch2 = AppiumBy.xpath("(//android.widget.Switch)[3]");
    private final By baseAttributeSwitch3 = AppiumBy.xpath("(//android.widget.Switch)[4]");

    // Dynamic Locator
    private By getSingleItemTextView(String dynamicText) {
        return By.xpath("//android.widget.TextView[contains(@text, '" + dynamicText + "')]");
    }

    public TemplatePage(AndroidDriver driver) {
        super(driver);
    }

    public void addTemplate(String templateName) {
        click(templateMenuItem);
        click(addTemplateIcon);
        type(templateField, templateName);
        click(saveTemplateButton);
        click(featuresMenuItem);
        click(templateMenuItem);
    }

    public void editTemplate(String templateName) {
        click(templateMenuItem);
        click(editTemplateIcon);
        type(editTemplateField, templateName);
        click(updateTemplateBtn);
        click(featuresMenuItem);
        click(templateMenuItem);
    }

    public void copyTemplate(String templateName) {
        click(templateMenuItem);
        click(copyTemplateButton);
        type(copyTemplatePopupField, templateName);
        click(copyTemplateOKButton);
        click(successTemplateOKButton);
    }

    public void deleteTemplate() {
        click(templateMenuItem);
        click(deleteIcon);
        click(deleteYesButton);
        click(deleteOKButton);
    }

    // Template Item Screen
    public void addTemplateItem(String itemName, String TemplateName) {
        click(templateMenuItem);
        click(getSingleItemTextView(TemplateName));
        click(addButton);
        type(templateItemNameField, itemName);
        click(templateSaveButton);
        click(template0kButton);
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    public void addIndicatorItem(String keyIndicator, String templateName, String itemName) {
        click(templateMenuItem);
        click(getSingleItemTextView(templateName));
        click(getSingleItemTextView(itemName));
        click(addIndicatorButton);
        type(keyIndicatorNameField, keyIndicator);
        click(keyIndicatorSaveBtn);
        click(keyIndicatorSuccess);
    }

    public void addIndicatorItemAttribute(String keyIndicatorAttribute, String minValue, String maxValue, String keyIndicator, String templateName, String itemName) {
        click(templateMenuItem);
        click(getSingleItemTextView(templateName));
        click(getSingleItemTextView(itemName));
        click(getSingleItemTextView(keyIndicator));
        click(addAttributeButton);
        click(okAttributeLicenseButton);
        type(attributeNameField, keyIndicatorAttribute);
        click(attributeDropdown1);
        click(attributeDropdownOption);
        type(minValueField, minValue);
        type(maxValueField, maxValue);
        click(secondDropdown);
        click(attributeViewGroup);
        click(addAttributeText);
        click(requiredSwitch0);
        click(analyticsIndicatorSwitch1);
        click(performanceIndicatorSwitch2);
        click(baseAttributeSwitch3);
        click(saveButton);
        click(okButton);
    }

    // Dynamic locator search
    public boolean isElementDisplayed(String partialText) {
        String xpath = "//android.widget.TextView[contains(@text, '" + partialText + "')]";
        return isElementDisplayed(By.xpath(xpath));
    }


    public boolean isTemplateDeleted(String templateName) {
        String xpath = "//android.widget.TextView[contains(@text,'" + templateName + "')]";

        return driver.findElements(By.xpath(xpath)).isEmpty();  // true means main

    }
    public void printHello(){
        System.out.println("Hello!"+"main button");
        System.out.println("Hello!"+"feature button");





    }

}
