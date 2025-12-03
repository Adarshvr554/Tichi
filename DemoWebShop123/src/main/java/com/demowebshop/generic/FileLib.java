package com.demowebshop.generic;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileLib {
	public String ReadPropertyData(String key) throws IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String data = prop.getProperty(key);
		return data;
	}
	public String ReadExcelData(String sheetname, int rowIndex, int colIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources//demoWebShop_Register.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rowIndex).getCell(colIndex).getStringCellValue();
		return data;
		
		
		
	}
	public void WriteExcelData(String sheetname, int rowIndex, int ColIndex, String value) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./data/demowebshop.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetname).getRow(rowIndex).createCell(ColIndex).setCellValue(value);
		FileOutputStream fos = new FileOutputStream("./data/demowebshop.xlsx");
		wb.write(fos);
		
		
	}

	}



