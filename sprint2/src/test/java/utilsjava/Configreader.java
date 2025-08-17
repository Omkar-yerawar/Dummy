package utilsjava;

import java.io.FileInputStream;

import java.util.Properties;

public class Configreader {
	
Properties properties; 
	

	public Configreader()  {
		
		try {
			FileInputStream fis = new FileInputStream("src\\test\\resources\\application.properties");
			
			properties = new Properties();
			
			properties.load(fis);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	public String getProperty(String key) {
		
		return properties.getProperty(key);
		
	}

}
