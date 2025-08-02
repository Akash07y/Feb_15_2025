package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src\\test\\resources\\features", // Folder path of feature file
        glue = {"stepDef", "hooks"},  // With Step Defination and Hooks => Folder Name of Setp defination classes and Hooks classes
        plugin = { "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },
        monochrome = true
)

// Without TestNG
public class TestRunner extends AbstractTestNGCucumberTests{

}
