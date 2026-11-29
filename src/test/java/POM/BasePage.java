package POM;

import SupportLibs.ExtentReport;
import SupportLibs.WebdriverUtils;
import baseClassFactory.BaseClassFactory;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import stepDefinitions.Hooks;

import java.io.IOException;

public class BasePage {
    public WebDriver driver;
    public ExtentReport extentReport=Hooks.getExtentReport();
    public WebdriverUtils webdriverutils = Hooks.getWebdriverutils();
    public String country;
    public String workFlowType;

    public String env= Hooks.getEnv();
    public int ssnumber=Hooks.getSsnum();
    public String ssfilesave=Hooks.getSspath();

    public BasePage(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver, this);

    }

    public void takeScreenShot(int snum,String description) throws IOException, IOException {
        if(snum<10) {
            BaseClassFactory.screenshot("0"+snum+"-"+description, ssfilesave);
        }else {
            BaseClassFactory.screenshot(snum+"-"+description, ssfilesave);
        }
    }
    public void checkAndLog(WebElement element, String elementName, String expectedText) {
        String actualText = element.getText().trim();
        String logMsg = String.format("Checking [%s] - Expected: '%s', Actual: '%s'", elementName, expectedText, actualText);

        if (!actualText.equals(expectedText)) {
            ExtentCucumberAdapter.addTestStepLog("❌ " + logMsg);
            throw new AssertionError("Translation mismatch for " + elementName);
        } else {
            ExtentCucumberAdapter.addTestStepLog("✅ " + logMsg);
        }
    }
}
