package pages;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private final By alreadyHaveAccountText = AppiumBy.xpath("//android.widget.TextView[@text='Already have an account? Sign In here!']");
    private final By emailField = AppiumBy.xpath("//*[@class='android.widget.EditText' and (@text='Email' or .='Email')]");
    private final By passwordField = AppiumBy.xpath("//*[@class='android.widget.EditText' and (@text='Password' or .='Password')]");
    private final By loginButton = AppiumBy.xpath("//*[@class='android.widget.Button' and (@text='Sign In' or .='Sign In')]");
    private final By dashboardElement = AppiumBy.xpath("//*[@class='android.widget.TextView' and (@text='Dashboard' or .='Dashboard')]");

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public void clickSignInHere() {
        WebElement signInElement = waitForVisibility(alreadyHaveAccountText);
        int left = signInElement.getLocation().getX();
        int top = signInElement.getLocation().getY();
        int width = signInElement.getSize().getWidth();
        int height = signInElement.getSize().getHeight();

        int tapX = left + (int) (width * 0.75);
        int tapY = top + (height / 2);
        tapAtCoordinates(tapX, tapY);
    }

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void tapLogin() {
        click(loginButton);
    }

    public boolean isDashboardVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardElement));
            return driver.findElement(dashboardElement).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Login using default credentials
     */
    public void loginDefaultUser(String email, String password) {
        clickSignInHere();
        enterEmail(email);
        enterPassword(password);
        tapLogin();
    }
}
