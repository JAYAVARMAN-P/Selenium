package Day20OfYoutubeExample;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelExampleDemo {
    public static void main(String[]args) throws IOException {
        FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\OrangeHRM.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook(file);
        XSSFSheet sheet1=workbook.getSheet("Summary");
        int rows=sheet1.getLastRowNum();
        int columns=sheet1.getRow(0).getLastCellNum();
        System.out.println("Number of rows "+rows);
        System.out.println("Number of columns "+columns);
        XSSFSheet sheet2=workbook.getSheet("Test cases");
        int rows2=sheet2.getLastRowNum();
        int columns2=sheet2.getRow(0).getLastCellNum();
        System.out.println("Number of rows in testcases "+rows2);
        System.out.println("Number of columns in testcases "+columns2);
        XSSFSheet sheet3=workbook.getSheet("Automation plan");
        int automationRow=sheet3.getLastRowNum();
        int automationColumn=sheet3.getRow(0).getLastCellNum();
        System.out.println("Number of rows in automation "+automationRow);
        System.out.println("Number of columns in automation "+automationColumn);
        for(int i=0;i<=automationRow;i++){
            XSSFRow row=sheet3.getRow(i);
            for(int j=0;j<automationColumn;j++){
                XSSFCell cell=row.getCell(j);
                System.out.print(cell.toString()+" ");
            }
            System.out.println();
        }
        workbook.close();
        file.close();
    }
}
