package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    protected static AndroidDriver driver;
    protected static AppiumDriverLocalService service;

    // Default login credentials
    protected static final String DEFAULT_EMAIL = "anwargilani@gmail.com";
    protected static final String DEFAULT_PASSWORD = "Manzil@123";

    public void setUp() throws Exception {
        startAppiumServer();

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");

        // Only needed the first time (keeps the installed app for next runs)
        options.setApp(System.getProperty("user.dir") + "/src/main/resources/app.apk");

        options.setDeviceName("emulator-5554");
        options.setAppPackage("com.eriss.ManzilApp");
        options.setAppActivity("crc644737993bdbb3044d.MainActivity");

        // Clean data every run but do NOT reinstall
        options.setNoReset(false);
        options.setFullReset(false);

        // Stability improvements
        options.setCapability("newCommandTimeout", 500);
        options.setCapability("autoGrantPermissions", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void startAppiumServer() {
        if (service == null || !service.isRunning()) {
            service = new AppiumServiceBuilder()
                    .withIPAddress("127.0.0.1")
                    .usingPort(4723)
                    .build();
            service.start();
            System.out.println("Appium Server Started at: " + service.getUrl());
        }
    }

    public void stopAppiumServer() {
        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("Appium Server Stopped");
        }
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        stopAppiumServer();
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
