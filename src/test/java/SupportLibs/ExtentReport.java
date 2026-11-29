package SupportLibs;

import baseClassFactory.BaseClassFactory;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import stepDefinitions.Hooks;

import java.io.File;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ExtentReport {

    LocalDateTime localDate = LocalDateTime.now(); // fixed: LocalDateTime
    DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy_hh-mm-ss a");
    String formatedDate = dtFormatter.format(localDate);

    String dateFolder= Hooks.getFormatedDateFolder();
    String filePath;
    String instanceName;
    String featureName=Hooks.getFeatureName();
    String scr;
    String ssfilepath;
    //ExtentHtmlReporter reporter=new ExtentHtmlReporter("./target/myRentokil_AutomatationReport.html");
    com.aventstack.extentreports.ExtentReports extent=new com.aventstack.extentreports.ExtentReports();
    File file ;

    //ExtentReports extentReports = new ExtentReports();
    ExtentSparkReporter sparkReporter;
    //extentReports.attachReporter(sparkReporter);

    public void testSuiteStart(String scenario2) throws Exception {
        try {
            String username = "Shaam Karthik";
            String environment = "Stagging";
            String loginID="shaam.karthik.n@rentokil-initial.com";
            String Application="CCMOneView";

            Scanner sc=new Scanner(scenario2);
            scr=sc.next();
            filePath= "D:/Automation Report from IntelliJ"+"/"+featureName+" "+dateFolder;
            instanceName= scr+"_AutomationReport"+"_"+formatedDate;
            file= new File(filePath+"/"+instanceName+"/"+"00_Report"+".html");
            ssfilepath=filePath+"/"+instanceName+"/Screenshots";
            sparkReporter= new ExtentSparkReporter(file);
            extent.attachReporter(sparkReporter);

            //String Scenario="Validate the page load time for React myRentokil pages ";
            extent.createTest(scenario2);
            extent.setSystemInfo("Host Name :", InetAddress.getLocalHost().getHostName());
            extent.setSystemInfo("Application :", Application);
            extent.setSystemInfo("Environment", environment);
            extent.setSystemInfo("UserID :", loginID);
            extent.setSystemInfo("User is:", username);

            sc.close();
            extent.flush();
        }catch(Exception e) {
            e.printStackTrace();
        }
    }

    public String getSsfilepath() {
        return ssfilepath;
    }


    public void testCasePass(String testdescription,String info,String pass, String pageLoadTime) {
        try {

            extent.attachReporter(sparkReporter);
            com.aventstack.extentreports.ExtentTest logger = extent.createTest(testdescription);
            logger.log(Status.INFO,info);
            logger.log(Status.PASS,pass);
            logger.log(Status.INFO,pageLoadTime);
            String path = BaseClassFactory.screenshot(testdescription, filePath+"/"+instanceName);
            logger.addScreenCaptureFromPath(path);

            extent.flush();

        }catch(Exception e) {
            e.printStackTrace();
        }

    }

    public void testCasePass(String testdescription,String info,String pass, String pageLoadTime , String screenshotname) {
        try {

            extent.attachReporter(sparkReporter);
            com.aventstack.extentreports.ExtentTest logger = extent.createTest(testdescription);
            logger.log(Status.INFO,info);
            logger.log(Status.PASS,pass);
            logger.log(Status.INFO,pageLoadTime);
            String path = BaseClassFactory.screenshot(screenshotname, filePath+"/"+instanceName);
            logger.addScreenCaptureFromPath(path);

            extent.flush();

        }catch(Exception e) {
            e.printStackTrace();
        }

    }

    public void testCaseFail(String testdescription,String fail ) {
        try {

            com.aventstack.extentreports.ExtentTest logger2 = extent.createTest(testdescription);
            logger2.log(Status.FAIL,fail);


            extent.flush(); }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}
