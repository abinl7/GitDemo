package ExerciseProjects.SettingsAppTests;

import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ExerciseProjects.SettingsApp.Utils.SettingsBaseTest;

public class SettingsAppsTests extends SettingsBaseTest {
	
	
	@BeforeMethod
	public void presetup() {
		
		//Activity activity= new Activity("com.android.settings", "com.android.settings.Settings");

	    ((JavascriptExecutor) driver).executeScript("mobile: startActivity",
	            Map.of(
	                    "intent", "com.android.settings/.Settings ",
	                    "stop", true
	                )
	            );
	}
	
	
	
	@Test
	public void SetHomeScreenWallPaper() throws InterruptedException {
		
		wallpapersettings.SearchKeyWord();
		wallpapersettings.SelectPage("homescreen");
		
		wallpapersettings.SelectWallPaper();
		
		wallpapersettings.setWallpaper();
		Thread.sleep(2000);
		WebElement toastmessage=wallpapersettings.verifyToastMessage();
		
		Assert.assertEquals(toastmessage.getText(), "Wallpaper set successfully");
		
		}
	
	
	@Test
public void SetLockScreenWallPaper() throws InterruptedException {
		
		wallpapersettings.SearchKeyWord();
		wallpapersettings.SelectPage("lockscreen");
		
		wallpapersettings.SelectWallPaper();
		
		wallpapersettings.setWallpaper();
		Thread.sleep(2000);
		WebElement toastmessage=wallpapersettings.verifyToastMessage();
		
		Assert.assertEquals(toastmessage.getText(), "Wallpaper set successfully");
		
		}
	
	
}
