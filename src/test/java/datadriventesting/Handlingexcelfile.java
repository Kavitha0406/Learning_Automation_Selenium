package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Handlingexcelfile {
	Workbook book;
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("./test/resources/VtigerProject.xlsx");
	Workbook book = WorkbookFactory.create(fis);
	String data1 = book.getSheet("").getRow(0).getCell(0).getStringCellValue();
	double data2 = book.getSheet("").getRow(0).getCell(0).getNumericCellValue();
	
	}
}
 