package Utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//DataProvider
	
	@DataProvider(name = "LoginData")
	public String [][] getData() throws IOException {
		String path = ".\\testData\\Opencart_LoginData.xlsx"; //taking xl file from testData
		
		ExcelUtility excel = new ExcelUtility(path);//creatuing an object of ExcelUtility class and passing path to it
		
		int rownum = excel.getRowCount("Sheet1");
		int colcount = excel.getCellCount("Sheet1", 1);
		
		String logindata[][] = new String[rownum][colcount]; //create a 2D array to store data from excel sheet
		
		for(int i=1; i<=rownum; i++) {        // 1       //read data from excel sheet and store it in 2D array
			for(int j=0; j<colcount; j++) {
				logindata[i-1][j] = excel.getCellData("Sheet1", i, j);//0   i is rows j is column
			}
		}
		return logindata;
	}

}
