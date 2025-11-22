package Utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class UtilityClass {

	    public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) {
	        String cellData = "";
	        try (FileInputStream fis = new FileInputStream(filePath);
	             Workbook wb = WorkbookFactory.create(fis)) {
	            Sheet sheet = wb.getSheet(sheetName);
	            cellData = sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return cellData;
	    }
	}


