package RevisionSecondTIme20;


import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadingDataInExcel {
    public static void main(String[]args) throws IOException {
        FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\OrangeHRM.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook(file);
        XSSFSheet sheet1=workbook.getSheet("Summary");
        int rows1=sheet1.getLastRowNum();
        int columns1=sheet1.getRow(0).getLastCellNum();
        System.out.println(rows1);
        System.out.println(columns1);

        XSSFSheet sheet2=workbook.getSheet("Test cases");
        int testCaseRows=sheet2.getLastRowNum();
        int testCaseColumns=sheet2.getRow(0).getLastCellNum();
        System.out.println(testCaseRows);
        System.out.println(testCaseColumns);

        XSSFSheet sheet3=workbook.getSheet("ReusableMethods");
        int automationRows=sheet3.getLastRowNum();
        int automationnColumns=sheet3.getRow(0).getLastCellNum();
        System.out.println(automationRows);
        System.out.println(automationnColumns);

        for(int i=0;i<=automationRows;i++){
            XSSFRow row=sheet3.getRow(i);
            for(int j=0;j<automationnColumns;j++){
                XSSFCell column=row.getCell(j);
                System.out.println(column.toString()+" ");
            }
            System.out.println();
        }
        workbook.close();
        file.close();
    }
}
