package POM;

import SupportLibs.ExcelData;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.IOException;

public class FormFillingPage extends  BasePage{

    public FormFillingPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='name']")
    WebElement nameField;

    public void nameFill() throws IOException {
        ExcelData exceldata = new ExcelData();
        String tempName = exceldata.Data(0,0,"Sheet1");
        nameField.clear();
        nameField.sendKeys(tempName);
    }
}
