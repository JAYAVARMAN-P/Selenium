package RevisionDay20;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import java.io.FileOutputStream;
import java.io.IOException;

public class DynamicExcelWriting {
    public static void main(String[]args) throws IOException {
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\written.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("Sheet1");
        XSSFRow row1=sheet.createRow(0);
        row1.createCell(0).setCellValue("Name");
        row1.createCell(1).setCellValue("Address");
        row1.createCell(2).setCellValue("PhoneNo");

        XSSFRow row2=sheet.createRow(1);
        row2.createCell(0).setCellValue("Jayavarman");
        row2.createCell(1).setCellValue("Perambalur");
        row2.createCell(2).setCellValue("6380760216");

        XSSFRow row3=sheet.createRow(2);
        row3.createCell(0).setCellValue("Dhaya");
        row3.createCell(1).setCellValue("Dharmapuri");
        row3.createCell(2).setCellValue("0987654321");

        workbook.write(file);
        workbook.close();
        file.close();
        System.out.println("File is created");
    }
}
