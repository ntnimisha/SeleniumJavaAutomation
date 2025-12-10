package automationExercisePractice.Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataReader {

	public static ArrayList<String> getTestData(String testCaseId) {
		ArrayList<String> dataList = new ArrayList<String>();
		
		FileInputStream fis=null;
		XSSFWorkbook wb=null;
		

		try {
			fis = new FileInputStream(
					System.getProperty("user.dir") + "\\resources\\AutomationExerciseTestData.xlsx");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		try {
			wb = new XSSFWorkbook(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		XSSFSheet sh = wb.getSheet("TestData");
		Iterator<Row> rows = sh.iterator();
		int tcRowNum = 0;
		
		while(rows.hasNext()) {
			Cell value = rows.next().getCell(0);
			if(value.getStringCellValue().equals(testCaseId)) {
				tcRowNum = value.getRowIndex();
			}	
		}
		
		Iterator<Cell> cells = sh.getRow(tcRowNum).cellIterator();
		while(cells.hasNext()) {
			String data = cells.next().getStringCellValue();
			dataList.add(data);
		}
		
		System.out.println("Test Data of tc: "+testCaseId+dataList);
		return dataList;
	}
	
	public HashMap<String,String> getDataMap(String testCaseId) {
		ArrayList<String> dataList = getTestData(testCaseId);
		boolean check = (dataList.get(0).equals(dataList)?true:false);
		HashMap<String,String> dataMap = new HashMap<String,String>();
		for(int i=1;i<dataList.size();i++) {
			dataMap.put(dataList.get(i).split("=")[0], dataList.get(i).split("=")[1]);
		}
		
		return dataMap;
		
	}
}
