package SupportLibs;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelData {

    String expectedVal;
    int column;

    public String Data(int rownum,int colnum, String sheet) throws IOException {

        FileInputStream file=new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/sample.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet1=workbook.getSheet(sheet);
        XSSFRow row=sheet1.getRow(rownum);
        int col = colnum;
        expectedVal = row.getCell(col).toString();
        workbook.close();

        return expectedVal;
    }

    public int getColSize(String sheet) throws IOException {
        FileInputStream file=new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/sample.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet1=workbook.getSheet(sheet);
        workbook.close();
        return sheet1.getPhysicalNumberOfRows();
    }

    public int setColumn(String language) {
        switch (language) {
            case "English":
                return 3;
            case "Danish":
                return 4;
            case "Spanish":
                return 5;
            case "Belgian - French":
                return 6;
            case "French":
                return 7;
            case "Dutch":
                return 8;
            case "Italian":
                return 9;
            case "Belgian - Dutch":
                return 10;
            case "Portuguese":
                return 11;
            case "Swedish":
                return 12;
        }
        return 0;
    }
}
