package practice;

import GenericUtility.ExcelUtility;

public class FetchingMultipleDataFromExcelFile {

	public static void main(String[] args) throws Exception {
		ExcelUtility eU=new ExcelUtility();
		System.out.println(eU.getMultipleDataFromExcel("Birds", 2, 0));
		
	}
}
