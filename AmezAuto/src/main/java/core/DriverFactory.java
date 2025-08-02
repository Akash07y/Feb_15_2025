package core;

import config.ConfigReader;
import config.EnvironmentConfig;
//import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    public static WebDriver driver;
    public static EnvironmentConfig envConfig;

    public void setup() {
    	envConfig = ConfigReader.getActiveEnvironment();
       // WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(envConfig.getBaseUrl());
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
}
