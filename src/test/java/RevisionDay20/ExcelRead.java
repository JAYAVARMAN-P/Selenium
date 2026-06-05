package RevisionDay20;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

public class ExcelRead {
    public static void main(String[]args) throws IOException {
        FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\AdminExcelUploadUpdated.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook(file);
        XSSFSheet sheet=workbook.getSheet("Sheet1");
        int rows=sheet.getLastRowNum();
        int columns=sheet.getRow(0).getLastCellNum();
        for(int r=0;r<=rows;r++){
            XSSFRow row=sheet.getRow(r);
            for(int c=0;c<columns;c++){
                XSSFCell column=row.getCell(c);
                System.out.print(column.toString()+" ");
            }
            System.out.println();
        }
        workbook.close();
        file.close();
    }
}
