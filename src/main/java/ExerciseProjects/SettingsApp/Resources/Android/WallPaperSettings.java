package ExerciseProjects.SettingsApp.Resources.Android;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.util.Assert;

import ExerciseProjects.SettingsApp.Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class WallPaperSettings extends AndroidActions {
	
	
	
	AndroidDriver driver;

    public WallPaperSettings(AndroidDriver driver) {
    	super(driver);
        this.driver = driver;

        PageFactory.initElements(
            new AppiumFieldDecorator(driver),
            this
        );
    }
	
	@AndroidFindBy (id="com.android.settings:id/search_bar_title")
	private WebElement  searchFiled;
	
	@AndroidFindBy (id ="com.google.android.settings.intelligence:id/open_search_view_edit_text")
	private WebElement searchbox;
	
	@AndroidFindBy (xpath = "//android.widget.TextView[@resource-id='android:id/title' and @text='Wallpaper & style']")
	private WebElement wallpaperandstyle;
	
	@AndroidFindBy (id="com.google.android.apps.wallpaper:id/button_set")
	private WebElement confirmbutton;
	
	@AndroidFindBy (id="com.google.android.apps.wallpaper:id/button_set_wallpaper")
	private WebElement setButton;
	
	@AndroidFindBy (id="com.google.android.apps.wallpaper:id/tab_secondary")
	private WebElement homescreen;
	
	@AndroidFindBy (id="com.google.android.apps.wallpaper:id/tab_primary")
	private WebElement lockscreen;
	
	@AndroidFindBy (id="com.google.android.apps.wallpaper:id/more_wallpapers")
	private WebElement morewallpaper;
	
	@AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id='com.google.android.apps.wallpaper:id/image'])[6]")
	private WebElement wallpaperImageCategory;
	
	@AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id='com.google.android.apps.wallpaper:id/thumbnail'])[21]")
	private WebElement wallpaperThumbnail;
	
	
	public void SearchKeyWord() {
		
	//	System.out.println("control reach here");
		searchFiled.click();
		searchbox.sendKeys("wallpaper");
		wallpaperandstyle.click();
		
	}
	public void SelectPage(String page) {
		
		if(page.equals("homescreen")) {
			
			homescreen.click();
			morewallpaper.click();
			
			
		}else {
			lockscreen.click();
			morewallpaper.click();
		}
		
		
	}
	public void SelectWallPaper() {
		wallpaperImageCategory.click();
		System.out.println(wallpaperThumbnail);
		Scrolltoele(wallpaperThumbnail);
	}
    public void setWallpaper() {
    	setButton.click();
    	confirmbutton.click();
    	
    }
    public WebElement verifyToastMessage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement toast = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//android.widget.Toast")
            )
        );
        return toast;
    }
    
}
