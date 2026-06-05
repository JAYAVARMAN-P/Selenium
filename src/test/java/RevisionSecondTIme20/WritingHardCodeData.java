package RevisionSecondTIme20;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritingHardCodeData {
    public static void main(String[]args) throws IOException {
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\writingg.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("sheet1");
        XSSFRow row1=sheet.createRow(0);
        row1.createCell(0).setCellValue("EmployeeId");
        row1.createCell(1).setCellValue("Name");
        row1.createCell(2).setCellValue("DOB");

        XSSFRow row2=sheet.createRow(1);
        row2.createCell(0).setCellValue("23456");
        row2.createCell(1).setCellValue("Jayavarman P");
        row2.createCell(2).setCellValue("21/05/2005");

        XSSFRow row3=sheet.createRow(2);
        row3.createCell(0).setCellValue("876554");
        row3.createCell(1).setCellValue("Naman");
        row3.createCell(2).setCellValue("09/12/2022");
        workbook.close();
        file.close();
    }
}
