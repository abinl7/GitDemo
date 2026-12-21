package ExerciseProjects.SettingsApp.Utils;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import ExerciseProjects.SettingsApp.Resources.Android.WallPaperSettings;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class SettingsBaseTest extends AppiumUtils {
	
	protected AppiumDriverLocalService service ;
	public WallPaperSettings wallpapersettings;
	protected AndroidDriver driver;
	
	@BeforeClass
    public void launchInstalledApp() throws Exception {
		
		Properties prop=new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\ExerciseProjects\\SettingsApp\\Resources\\data.properties");
        prop.load(fis);
        String ipAddress= prop.getProperty("ipAddress");
        String port= prop.getProperty("port");
        String device=prop.getProperty("AndroidDevice");
        
        service = StartAppium(ipAddress,Integer.parseInt(port));        
        UiAutomator2Options options= new UiAutomator2Options();
        options.setDeviceName(device);
        options.setAutomationName("UiAutomator2");

        options.setAppPackage("com.android.settings");
        options.setAppActivity(".Settings");
        driver = new AndroidDriver(service.getUrl(),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wallpapersettings =new WallPaperSettings(driver);

        }
	
	@AfterClass
	public void tearDown() {

		driver.quit();
		service.stop();
		System.out.println("control reach here");
	}
}
