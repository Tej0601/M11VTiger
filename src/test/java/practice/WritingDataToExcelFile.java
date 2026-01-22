package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis=new FileInputStream("C:\\Users\\Tejesh A\\OneDrive\\Documents\\ExcelData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Birds");
		Row r=sh.createRow(5);
		Cell cell=r.createCell(3);
		cell.setCellValue("Kingfisher");
	FileOutputStream fos=new FileOutputStream("C:\\Users\\Tejesh A\\OneDrive\\Documents\\ExcelData.xlsx");
	wb.write(fos);

	}

}
