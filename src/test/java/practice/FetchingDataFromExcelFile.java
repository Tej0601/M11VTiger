package practice;

import GenericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws Exception {
		ExcelUtility eUtil=new ExcelUtility();
		String value1=eUtil.getSingleDataFromExcelFile("Fish", 2, 2);
		System.out.println(value1);
		String value2=eUtil.getSingleDataFromExcelFile("ANimal", 2, 2);
		System.out.println(value2);
	}
}
