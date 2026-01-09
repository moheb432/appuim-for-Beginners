import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;
import io.appium.java_client.android.*;

import java.net.MalformedURLException;
import java.net.URL;

public class helloappium {
    @Test
    public void openapk() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("appium:deviceName", "adb-AB3SVB4A30009661-EdWIdJ._adb-tls-connect._tcp");
        caps.setCapability("appium:platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:platformVersion", "15.0");
        caps.setCapability("appium:appPackage", "com.expandtesting.practice");
        caps.setCapability("appium:appActivity", ".MainActivity");  // replace if your main activity is different
        //caps.setCapability("browserName", "Chrome");
        AndroidDriver driver = new AndroidDriver(
                new URL("http://192.168.1.10:4723"), caps
        );

            }

}
