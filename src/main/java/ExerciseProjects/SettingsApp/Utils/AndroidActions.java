package ExerciseProjects.SettingsApp.Utils;

import java.util.Map;
import java.util.NoSuchElementException;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions extends AppiumUtils {
	
	AndroidDriver driver;
	
	public AndroidActions(AndroidDriver driver) {
		
	//	super(driver);
		 this.driver = driver;
		 
	}

	public void LongPressAction(WebElement ele) {
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
    		    "elementId", ((RemoteWebElement) ele).getId(), "duration",2000)); 
	}
	public void SwipeDemo(WebElement ele,String direction) {
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
    			"elementId",((RemoteWebElement)ele).getId(),
    			"direction", direction,
    		    "percent", 0.75
    		));
	}
	public void ScrollDemo(String scrollele) {
		driver.findElement(
    		    AppiumBy.androidUIAutomator(
    		        "new UiScrollable(new UiSelector().scrollable(true))"
    		        + ".scrollIntoView(new UiSelector().text(\"" +scrollele+ "\"))"
    		    )
    		).click(); 
	}

	public void Scrolltoele(WebElement element) {

	    Dimension size = driver.manage().window().getSize();

	    for (int i = 0; i < 10; i++) {

	        try {
	            if (element.isDisplayed()) {
	                element.click();
	                return;
	            }
	        } catch (NoSuchElementException | StaleElementReferenceException e) {
	            // Continue scrolling
	        }

	        boolean canScrollMore = (Boolean) driver.executeScript(
	            "mobile: scrollGesture",
	            Map.of(
	                "left", (int) (size.width * 0.1),
	                "top", (int) (size.height * 0.2),
	                "width", (int) (size.width * 0.8),
	                "height", (int) (size.height * 0.6),
	                "direction", "down",
	                "percent", 0.75
	            )
	        );

	        if (!canScrollMore) {
	            break;
	        }
	    }

	    throw new NoSuchElementException("Element not found after scrolling");
	}
	public void selectRadioButton(String radioText) {
	    WebElement radioBtn = driver.findElement(
	        AppiumBy.androidUIAutomator(
	            "new UiSelector().text(\"" + radioText + "\")"
	        )
	    );

	    if (!Boolean.parseBoolean(radioBtn.getAttribute("checked"))) {
	        radioBtn.click();
	    }
	}
	
	
}
