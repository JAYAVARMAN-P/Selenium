package RevisionSecondTIme20;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class EnteringDataDynamic {

    public static void main(String[] args) throws IOException {
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelUploadTestData\\createDynamic.xlsx");
        XSSFWorkbook workbook =new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("sheet1");
        Scanner in=new Scanner(System.in);
        int rows=in.nextInt();
        System.out.println("Enter total number of rows "+rows);
        int columns=in.nextInt();
        System.out.println("Enter total number of columns "+columns);
        for(int i=0;i<=rows;i++){
            XSSFRow row=sheet.createRow(i);
            for(int j=0;j<columns;j++){
                XSSFCell cell=row.createCell(j);
                cell.setCellValue(in.next());
            }
        }
        workbook.write(file);
        workbook.close();
        file.close();
    }
}
