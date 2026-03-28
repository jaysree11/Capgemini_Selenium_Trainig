package com.orangehrm.seleniumuiframework.generic_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
		Workbook wb;
		Sheet sheet;
		//Load Excel File
		public void loadExcelFile(String filePath, String sheetName) throws EncryptedDocumentException, IOException
		{
			FileInputStream fis=new FileInputStream(filePath);
			wb=WorkbookFactory.create(fis);
			sheet=wb.getSheet(sheetName);
			
		}
		//Read
		public String getDataFromSingleCell(int rowNo,int cellNo) throws EncryptedDocumentException, IOException 
		{
			
			Cell cell=sheet.getRow(rowNo).getCell(cellNo);
			if(cell.getCellType()==CellType.STRING) {
					 return cell.getStringCellValue();
			}
			else if(cell.getCellType()==CellType.NUMERIC)
			{
				double val=cell.getNumericCellValue();
				return String.valueOf((int)val);
			}
			return "";
		}
		
		//Write data
		public void writeDataInTheCell( String filePath,int rowNo,int cellNo,String data) throws EncryptedDocumentException, IOException
		{
			
			//Sheet sheet=wb.getSheet(sheetName);
			Row row=sheet.getRow(rowNo);
			if(row==null)
			{
				row=sheet.createRow(rowNo);
			}
			Cell cell=row.getCell(cellNo);
			if(cell==null)
			{
				cell=row.createCell(cellNo);
			}
			cell.setCellValue(data);
			FileOutputStream fos=new FileOutputStream(filePath);
			wb.write(fos);
			fos.close();
		}
		//Get entire data using Data Provider
		public Object[][] getDataFromTheExcelSheet() throws EncryptedDocumentException, IOException
		{
			int rowNo=sheet.getLastRowNum();
			int columnNo=sheet.getRow(0).getLastCellNum();
			Object[][] data=new Object[rowNo][columnNo];
			for(int i=1;i<=rowNo;i++)
			{
				for(int j=0;j<data.length;j++)
				{
					data[i-1][j]=getDataFromSingleCell(i,j);
				}
			}
			return data;
		}
}