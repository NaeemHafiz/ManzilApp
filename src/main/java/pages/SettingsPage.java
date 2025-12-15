package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SettingsPage extends BasePage {
    private final By templateMenuItem = AppiumBy.xpath("//android.widget.TextView[@text='Settings']");
    private final By editProfileIcon = AppiumBy.xpath("//*[@class = 'android.widget.TextView' and (@text = '→' or . = '→')]");
    private final By saveInfoButton = AppiumBy.xpath("//*[@class = 'android.widget.Button' and (@text = 'Save Info' or . = 'Save Info')]");
    private final By okButton = AppiumBy.xpath("//*[@class = 'android.widget.Button' and (@text = 'OK' or . = 'OK') and @resource-id = 'android:id/button2']");
    private final By okLicenseButton = AppiumBy.xpath("//android.widget.Button[@resource-id='android:id/button3']");


    public SettingsPage(AndroidDriver driver) {
        super(driver);
    }

    public void editProfile(String fullName) throws InterruptedException {
        click(templateMenuItem);
        click(editProfileIcon);
        click(okLicenseButton);
        click(saveInfoButton);
    }

    public boolean isToastDisplayed(String expectedMessage) {
        try {
            WebElement toastMessageEle =
                    driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/message']"));

            String actualMessage = toastMessageEle.getText();
            return actualMessage.equals(expectedMessage);

        } catch (Exception e) {
            return false;
        }
    }


}
