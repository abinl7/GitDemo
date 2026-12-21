package ExerciseProjects.SettingsApp.Utils;

import java.io.File;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumUtils {
	AppiumDriverLocalService service;
	
    public AppiumDriverLocalService StartAppium(String IpAddress,int port) {

             service = new AppiumServiceBuilder()
            .withAppiumJS(new File("C:\\Users\\abin.s\\node_modules\\appium\\build\\lib\\main.js"))
            .withIPAddress(IpAddress)
            .usingPort(port)
            .build();

            service.start();
            System.out.println("Appium Started");
            return service;
    

}
}
