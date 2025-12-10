package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws MalformedURLException {
        UiAutomator2Options caps = createCapabilities();
        AndroidDriver driver;

        try {
            URL appiumServerUrl = new URI("http://127.0.0.1:4723").toURL();
            driver = new AndroidDriver(appiumServerUrl, caps);
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return;
        }

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Wait for the sign-in TextView to be visible
            WebElement signInButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//android.widget.TextView[@text='Already have an account? Sign In here!']")
                    )
            );

            // Get element bounds
            int left = signInButton.getLocation().getX();
            int top = signInButton.getLocation().getY();
            int width = signInButton.getSize().getWidth();
            int height = signInButton.getSize().getHeight();

            // Calculate approximate coordinates for the "Sign In here!" part
            int tapX = left + (int) (width * 0.75);  // 75% from left (adjust if needed)
            int tapY = top + height / 2;            // vertical center

            System.out.println("Tapping at: " + tapX + ", " + tapY);

            // -------------------------------
            // Tap using W3C Actions (not deprecated TouchAction)
            // -------------------------------
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);

            // Move finger to coordinates
            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapX, tapY));
            // Press down
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            // Release
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            // Perform the tap
            driver.perform(Arrays.asList(tap));

            Thread.sleep(3000); // wait to see result

            WebElement emailField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[@class = 'android.widget.EditText' and (@text = 'Email' or . = 'Email')]")
                    )
            );

            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[@class = 'android.widget.EditText' and (@text = 'Password' or . = 'Password')]")
                    )
            );
            WebElement signInBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[@class = 'android.widget.Button' and (@text = 'Sign In' or . = 'Sign In')]")
                    )
            );
            emailField.sendKeys("anwargilani@gmail.com");
            passwordField.sendKeys("Manzil@123");
            signInBtn.click();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();  // Close the session properly
        }
    }

    // Method to create capabilities
    public static UiAutomator2Options createCapabilities() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setApp("C:\\Users\\ERISS\\Downloads\\app.apk");
        options.setDeviceName("emulator-5554");
        options.setAppPackage("com.eriss.ManzilApp");
        options.setAppActivity("crc644737993bdbb3044d.MainActivity");
        options.setFullReset(true);
        options.setNoReset(false);

        return options;
    }
}
