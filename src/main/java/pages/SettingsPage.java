package pages;

import base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SettingsPage extends BasePage {
    private final By templateMenuItem = By.xpath("//android.widget.TextView[@text='Settings']");
    private final By editProfileIcon = By.xpath("//*[@class = 'android.widget.TextView' and (@text = '→' or . = '→')]");
    private final By saveInfoButton = By.xpath("//*[@class = 'android.widget.Button' and (@text = 'Save Info' or . = 'Save Info')]");
    private final By okButton = By.xpath("//*[@class = 'android.widget.Button' and (@text = 'OK' or . = 'OK') and @resource-id = 'android:id/button2']");
    private final By okLicenseButton = By.xpath("//android.widget.Button[@resource-id='android:id/button3']");

    public SettingsPage(AndroidDriver driver) {
        super(driver);
    }

    public void editProfile(String fullName) throws InterruptedException {
        click(templateMenuItem);
        click(editProfileIcon);
        click(okLicenseButton);
        Thread.sleep(1000);
        click(saveInfoButton);
        click(okButton);

    }


}
