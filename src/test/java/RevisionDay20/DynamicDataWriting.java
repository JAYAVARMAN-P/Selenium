package RevisionDay20;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class DynamicDataWriting {
    public static void main(String[]args) throws IOException {
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\dynamic.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("DynamicData");
        XSSFRow row=sheet.createRow(3);
        XSSFCell cell=row.createCell(4);
        cell.setCellValue("Welcome to my yard");
        workbook.write(file);
        workbook.close();
        file.close();
        System.out.println("Closed");

    }
}
