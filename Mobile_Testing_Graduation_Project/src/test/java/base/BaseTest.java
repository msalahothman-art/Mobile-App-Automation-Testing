package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.BeforeClass;
import pages.HomePage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    public AndroidDriver driver;
    public HomePage homePage;
    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options =new UiAutomator2Options();
        //Getting all specs for the app and automator & URL for server that we have in appium inspector
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Pixel 9 API 35 2");
        //App Path
        options.setApp("C:\\Users\\dell\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
        //Add wait for the app to allow inspector see the Splash screen
        options.setAppWaitActivity("*");
        //To transfer the URL in string to URL we will use this method and Throw exception added above(throws MalformedURLException)
        driver = new AndroidDriver(new URL("http://127.0.0.1:4725"), options);
        //Add implicit wait to allow Loading as in Mobile it takes some time for loading
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        homePage = new HomePage(driver);

    }
}
