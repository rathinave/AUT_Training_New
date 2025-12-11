package Utilites;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_File {
	

	
	public static List<Map<String,String>> read_data(String f,String s) throws IOException
	{
		 String filename = f;
		 String sheetname = s;
		FileInputStream file = new FileInputStream(filename);
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sh = wb.getSheet(sheetname);
		
		XSSFRow row = sh.getRow(1);
//		XSSFCell cell = row.getCell()
		
		
		ArrayList<Map<String,String>> list = null;
		return list;
	}

}
