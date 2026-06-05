package RevisionDay20;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class DynamicExcel {
    public static void main(String[]args) throws IOException {
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\dynm.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("Sheet1");
        Scanner in=new Scanner(System.in);
        int totalRows=in.nextInt();
        int totalColumns=in.nextInt();
        for(int i=0;i<=totalRows;i++){
            XSSFRow row=sheet.createRow(i);
            for(int j=0;j<totalColumns;j++){
                XSSFCell column=row.createCell(j);
                column.setCellValue(in.next());
            }
        }
        workbook.write(file);
        workbook.close();
        file.close();
        System.out.println("File is created");
    }
}
