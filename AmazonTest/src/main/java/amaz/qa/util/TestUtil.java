package amaz.qa.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import amz.qa.base.AmzTestBase;

public class TestUtil extends AmzTestBase {
	public TestUtil() throws FileNotFoundException {
		super();
		// TODO Auto-generated constructor stub
	}


	public static long PAGE_LOAD_TIMEOUT = 6000;
	public static long IMPLICIT_WAIT = 6000;
	
	 static Workbook wb;
	 static Sheet sheet;
	
	public static String TESTDATA_SHEET_PATH = "C:\\Users\\kesha\\eclipse-workspace\\AmazonTest\\src\\main\\java\\testData\\amazonShopping.xlsx";
   

	   public static Object[][] getTestData(String sheetName){
		
		   FileInputStream fis= null;
		try {
			fis = new FileInputStream(TESTDATA_SHEET_PATH);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
			
			 try {
				wb = new XSSFWorkbook(fis);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 sheet = wb.getSheet(sheetName);
			Object[][] data = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
			
			
			data[0][0]= sheet.getRow(1).getCell(0).getStringCellValue();
			System.out.println(data);
			
		
		return data;
		
		
	}
}

