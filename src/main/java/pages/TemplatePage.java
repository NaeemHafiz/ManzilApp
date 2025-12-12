package pages;

import base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;

public class TemplatePage extends BasePage {

    private final By templateMenuItem = By.xpath("//android.widget.TextView[@text='Templates']");
    private final By addTemplateIcon = By.xpath("//android.widget.TextView[@text='+']");
    private final By templateField = By.xpath("//android.widget.EditText[@text='Enter Template name']");
    private final By saveTemplateButton = By.xpath("//android.widget.Button[@text='Save']");
    private final By featuresMenuItem = By.xpath("//*[@class='android.widget.TextView' and (@text='Features' or .='Features')]");

    private final By copyTemplateButton = By.xpath("(//android.widget.TextView[@text='\uF0C5'])[1]");
    private final By copyTemplatePopupField = By.xpath("//android.widget.EditText[@text='New template name']");
    private final By copyTemplateOKButton = By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    private final By successTemplateOKButton = By.xpath("//android.widget.Button[@resource-id='android:id/button2']");

    private final By editTemplateIcon = By.xpath("(//android.widget.TextView[@text='\uF304'])[1]");
    private final By editTemplateField = By.xpath("(//android.widget.EditText)[1]");
    private final By updateTemplateBtn = By.xpath("//android.widget.Button[@text='Update']");

    // Dynamic delete icon for top-most template
    private final By deleteIcon = By.xpath("(//android.widget.TextView[@text='\uF014'])[1]");

    // Delete Template confirmation
    private final By deleteOKButton = By.xpath("//android.widget.Button[@resource-id='android:id/button2']");
    private final By deleteYesButton = By.xpath("//android.widget.Button[@resource-id='android:id/button1']");

    // Add Template Items
    private final By addButton = By.xpath("//android.widget.TextView[@text='+']");
    private final By templateItemNameField = By.xpath("//android.widget.EditText[@text='Enter Item Name']");
    private final By templateSaveButton = By.xpath("//android.widget.Button[@text='Save']");
    private final By template0kButton = By.xpath("//android.widget.Button[@resource-id='android:id/button2']");

    // Add Item Indicators (637,751)
    private final By addIndicatorButton = By.xpath("//android.widget.TextView[@text='+']");
    private final By keyIndicatorNameField = By.xpath("//android.widget.EditText[@text='Enter Key Indicator name']");
    private final By keyIndicatorSaveBtn = By.xpath("//android.widget.Button[@text='Save']");
    private final By keyIndicatorSuccess = By.xpath("//android.widget.Button[@resource-id='android:id/button2']");

    // Add Attribute Button
    private final By addAttributeButton = By.xpath("//android.widget.TextView[@text='+']");
    private final By okAttributeLicenseButton = By.xpath("//android.widget.Button[@resource-id='android:id/button3']");
    private final By attributeNameField = By.xpath("//*[@text='Enter attribute name' or .='Enter attribute name']");
    private final By attributeDropdown1 = By.xpath("(//*[@content-desc='Drop down buttondouble tap to activate'])[1]");
    private final By attributeDropdownOption = By.xpath("//*[@text='Link To Items Atrribute' or .='Link To Items Atrribute']");
    private final By minValueField = By.xpath("//*[@text='Min value / length' or .='Min value / length']");
    private final By maxValueField = By.xpath("//*[@text='Max value / length' or .='Max value / length']");
    private final By secondDropdown = By.xpath("(//*[@content-desc='Drop down buttondouble tap to activate'])[2]");
    private final By attributeViewGroup = By.xpath("(//*[@class='android.view.ViewGroup'])[17]");

    private final By saveButton = By.xpath("//*[@class='android.widget.Button' and (@text='Save' or .='Save')]");
    private final By okButton = By.xpath("//*[@resource-id='android:id/button2']");
    private final By requiredSwitch0 = By.xpath("(//android.widget.Switch)[1]");
    private final By analyticsIndicatorSwitch1 = By.xpath("(//android.widget.Switch)[2]");
    private final By performanceIndicatorSwitch2 = By.xpath("(//android.widget.Switch)[3]");
    private final By baseAttributeSwitch3 = By.xpath("(//android.widget.Switch)[4]");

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
        tapAtCoordinates(824, 229);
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
        return driver.findElements(By.xpath(xpath)).isEmpty();  // true means deleted
    }



}
