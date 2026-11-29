package testRunner;


import com.aventstack.extentreports.service.ExtentService;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = {"features/FormFiller.feature"},

        glue="stepDefinitions",
        plugin= {"pretty","html:reports/myreports.html",
        "rerun:target/rerun.txt",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },


        dryRun=false,
        monochrome=true,
        publish=true
        )



public class TestRunner extends AbstractTestNGCucumberTests {
// @BeforeClass
// public void configureThreadCount(ITestContext context) {
//     // Intercepts TestNG's suite configuration at runtime and sets the limit
//     context.getCurrentXmlTest().getSuite().setDataProviderThreadCount(2);
// }

    @BeforeClass
    public void setupShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                System.out.println("Execution stopped! Flushing partial ExtentReport...");
                // Forces the Extent Service instance to flush to disk
                ExtentService.getInstance().flush();
            } catch (Exception e) {
                System.err.println("Failed to flush Extent Report on shutdown: " + e.getMessage());
            }
        }));
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}