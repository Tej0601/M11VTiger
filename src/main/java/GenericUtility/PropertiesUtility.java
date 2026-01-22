package GenericUtility;

import java.io.FileInputStream;
import java.util.Properties;
import java.io.IOException;


public class PropertiesUtility {
	
	public String getDataFromPropertiesFile(String key) throws IOException{
	FileInputStream fis=new FileInputStream(IPathUtility.propertiesPath);
	Properties prop=new Properties();
	prop.load(fis);
	String value=prop.getProperty(key);
	//System.out.println(value);
	return value;
	
	}

}
