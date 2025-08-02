package hooks;

import java.io.FileInputStream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;

import core.DriverFactory;
import core.ReportFileUtils;
import core.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

public class CoreHooks extends DriverFactory{

	private WebDriver driver ;
	
	@BeforeSuite 
	public void cleanAllureResultsAndScreenshots() {
        System.out.println("Cleaning Allure results and screenshots before suite starts...");
        // Your custom folder cleaning logic
        ReportFileUtils.cleanDirectory("target/allure-results");
        ReportFileUtils.cleanDirectory("allure-results");
	}
    @Before
    public void beforeScenario() {
        setup();
        driver = DriverFactory.driver;
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            String path = ScreenshotUtil.captureScreenshot(driver, scenario.getName());
            try (FileInputStream is = new FileInputStream(path)) {
                Allure.addAttachment("Screenshot on Failure", is);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        tearDown();
    }

}
