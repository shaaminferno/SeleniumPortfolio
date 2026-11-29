package baseClassFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;



public class BaseClassFactory {

    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    static Properties p;
    static  String env = "appURLTEST";

    public static WebDriver initializeBrowser() throws IOException {

        p = getProperties();
        //browser=p.getProperty("browser");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("force-device-scale-factor=1");
        options.addArguments("high-dpi-support=1");

        switch (env) {
            case "appURLTEST":
                System.out.println("Opening TEST...");
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver(options));
                driver.get().get(p.getProperty("appURLTEST"));
                break;
        }
        p = getProperties();

        driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get().manage().window().maximize();
        return driver.get();
    }

    public static String getEnv() {
        return env;
    }

    public void close_browser() {
        driver.get().quit();
    }

    public static Properties getProperties() throws IOException
    {
        FileReader file=new FileReader(System.getProperty("user.dir")+"/src/test/resources/config.properties");
        p=new Properties();
        p.load(file);
        return p;
    }

    public static String screenshot(String ssnum, String filepath) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File trg = new File(filepath + '/' + ssnum + ".png");
        FileUtils.copyFile(src, trg);
        return filepath + '/' + ssnum + ".png";
    }
}
