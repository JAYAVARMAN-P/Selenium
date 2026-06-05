package Day20OfYoutubeExample;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class WritingDynamicData {
    public static void main(String[]args) throws IOException {
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\dynamicwroteData.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("DynamicData");
        XSSFRow row=sheet.createRow(3);
        XSSFCell column=row.createCell(4);
        column.setCellValue("Hello");
        workbook.write(file);
        workbook.close();
        file.close();
        System.out.println("File is created");
    }
}
