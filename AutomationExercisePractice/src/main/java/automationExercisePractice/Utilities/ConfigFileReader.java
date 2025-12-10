package automationExercisePractice.Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigFileReader {
	
	Properties pro;
	
	public ConfigFileReader(){
		String path = System.getProperty("user.dir") + "\\resources\\config.properties";
		try {
			FileInputStream fis = new FileInputStream(path);  
			pro = new Properties();
			pro.load(fis);   								  
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} 
	}
	
	public String getProperty(String propertyName) {
		String value = pro.getProperty(propertyName);
		if(value==null) {
			System.err.println("Value acquired of " + propertyName + "is null");
			throw new RuntimeException(propertyName + "value not specified in config.properties file");
		}
		return value;
		
	}

}
