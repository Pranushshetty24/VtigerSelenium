package com.vtiger.propertiesUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class PropertiesUtility {
	/** 
	 * This is a generic method to fetch data from Properties file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
	public String getDataFromProperties(String key)throws IOException{
		
		FileInputStream fis = new FileInputStream(IpathUtility.propertiesPath);
		Properties prop = new Properties();
		prop.load(fis);
		String value=prop.getProperty(key);
		return value;
	}
	
	
	
	public void writedatatopropeties(String key,String value,String comment) throws IOException {
		FileInputStream fis =new FileInputStream(IpathUtility.propertiesPath);
		Properties prop = new Properties();
		prop.load(fis);
		prop.setProperty(key,value);
		FileOutputStream fos = new FileOutputStream(IpathUtility.propertiesPath);
		prop.store(fos, comment);
		
	}
	public List<String> getMultipleDataFromExcel(String sheetname,int startRowIndex, int startCellIndex) throws EncryptedDocumentException, IOException{
		FileInputStream fis = new FileInputStream(IpathUtility.propertiesPath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		DataFormatter df = new DataFormatter();
		List<String> a1 = new ArrayList<String>();
	    for(int i = startRowIndex;i<=sh.getLastRowNum();i++) {
	    	Row r = sh.getRow(i);
	    	for(int j = startCellIndex;j<r.getLastCellNum();j++) {
	    		Cell c = r.getCell(j);
	    		String value = df.formatCellValue(c);
	    		a1.add(value);
	    	}
	    }
	    return a1;
	}
	
}




