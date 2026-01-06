package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getStringExcelData(String sheetname, int rowIndex, int colIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources//tichi.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rowIndex).getCell(colIndex).getStringCellValue();
		return data;
		
	}
	public boolean ReadBooleanExcelData(String sheetname, int rowIndex, int colIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("");
		Workbook wb = WorkbookFactory.create(fis);
		boolean data = wb.getSheet(sheetname).getRow(rowIndex).getCell(colIndex).getBooleanCellValue();
		return data;
		
	}
	
	public double ReadNumberExcelData(String sheetname, int rowIndex, int colIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("");
		Workbook wb = WorkbookFactory.create(fis);
		double data = wb.getSheet(sheetname).getRow(rowIndex).getCell(colIndex).getNumericCellValue();
		return data;
		
	}
	
	public LocalDateTime getDateandTimeFromExcel(String sheetname, int rowIndex, int colIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("");
		Workbook wb = WorkbookFactory.create(fis);
		LocalDateTime dateTime = wb.getSheet(sheetname).getRow(rowIndex).getCell(colIndex).getLocalDateTimeCellValue();
		return dateTime;
		
	}

}


