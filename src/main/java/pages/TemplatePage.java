package pages;

import base.BasePage;
import io.appium.java_client.android.AndroidDriver;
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
    public void addTemplateItem(String itemName) throws InterruptedException {
        click(templateMenuItem);
        Thread.sleep(10000);
        tapAtCoordinates(573, 641);
        click(addButton);
        type(templateItemNameField, itemName);
        click(templateSaveButton);
        click(template0kButton);

    }
    public void addIndicatorItem(String keyIndicator){
        tapAtCoordinates(637,751);
        click(addIndicatorButton);
        type(keyIndicatorNameField,keyIndicator);
        click(keyIndicatorSaveBtn);
        click(keyIndicatorSuccess);
    }

    // Dynamic locator search
    public boolean isTemplateDisplayed(String partialText) {
        String xpath = "//android.widget.TextView[contains(@text, '" + partialText + "')]";
        return isElementDisplayed(By.xpath(xpath));
    }


    public boolean isDeletedTemplateDisplayed(String templateName) {
        String xpath = "//android.widget.TextView[contains(@text,'" + templateName + "')]";
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }


}
