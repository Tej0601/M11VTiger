package practice;

import java.io.IOException;

import GenericUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {
		
		PropertiesUtility pU = new PropertiesUtility();
		String value = pU.getDataFromPropertiesFile("Url");
		System.out.println(value);
	}
}
