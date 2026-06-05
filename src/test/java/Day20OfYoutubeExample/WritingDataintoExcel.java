package Day20OfYoutubeExample;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritingDataintoExcel {
    public static void main(String[]args) throws IOException {
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\write.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet1=workbook.createSheet("Data1");
        XSSFRow row=sheet1.createRow(0);
        row.createCell(0).setCellValue("Name");
        row.createCell(1).setCellValue("ID");
        row.createCell(2).setCellValue("PhoneNumber");

        XSSFRow row2= sheet1.createRow(1);
        row2.createCell(0).setCellValue("Jayavarman");
        row2.createCell(1).setCellValue("1");
        row2.createCell(2).setCellValue("6380760216");

        XSSFRow row3=sheet1.createRow(2);
        row3.createCell(0).setCellValue("Jeeva");
        row3.createCell(1).setCellValue("2");
        row3.createCell(2).setCellValue("1234567890");
        workbook.write(file);
        workbook.close();
        file.close();
        System.out.println("File is created");
    }
}
