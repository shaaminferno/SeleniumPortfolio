package stepDefinitions;

import SupportLibs.ExtentReport;
import SupportLibs.WebdriverUtils;
import baseClassFactory.BaseClassFactory;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FilenameUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import javax.net.ssl.*;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {
    public BaseClassFactory baseFact;
    public WebDriver driver;
    public static String formatedDateFolder;
    public static String featureName;
    public Scenario scenario;
    public static ExtentReport extentReport;
    public static WebdriverUtils webdriverutils;
    public String country;
    public static String env;
    public static int ssnum;
    public static String sspath;

    @BeforeAll
    public static void setup() throws IOException {
        try {
            // Create a trust manager that does not validate certificate chains
            TrustManager[] trustAllCerts = new TrustManager[] {
                    new X509TrustManager() {
                        public X509Certificate[] getAcceptedIssuers() { return null; }
                        public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                        public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                    }
            };

            // Install the all-trusting trust manager
            SSLContext sc = SSLContext.getInstance("SSL");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

            // Create all-trusting host name verifier
            HttpsURLConnection.setDefaultHostnameVerifier((String hostname, SSLSession session) -> true);

        } catch (Exception e) {
            // Handle exception
        }
        LocalDateTime localDate = LocalDateTime.now(); // fixed: LocalDateTime
        DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy_hh-mm-ss a");
        formatedDateFolder = dtFormatter.format(localDate);
    }

    @Before
    public void extentReportSetup(Scenario scenario) throws Exception {
        this.scenario = scenario;
        driver=BaseClassFactory.initializeBrowser();

        featureName= FilenameUtils.getBaseName(scenario.getUri().toString());
        webdriverutils=new WebdriverUtils(driver);
        extentReport = new ExtentReport();
        extentReport.testSuiteStart(scenario.getName());
        env=BaseClassFactory.getEnv();
        System.out.println(featureName);
        sspath=extentReport.getSsfilepath();


    }

    @AfterStep
    public void takeScreenshot(Scenario scenario) {
        TakesScreenshot ts=(TakesScreenshot) driver;
        byte[] screenshot=ts.getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", "Screenshot");
    }

    public static String getSspath() { return sspath; }

    public static int getSsnum() { return ssnum; }

    public static String getFormatedDateFolder() { return formatedDateFolder; }

    public static String getFeatureName() { return featureName; }

    public static ExtentReport getExtentReport() { return extentReport; }

    public static WebdriverUtils getWebdriverutils() { return webdriverutils; }
    public static String getEnv() { return env; }

    public void setCountry(String country) { this.country = country; }
}
