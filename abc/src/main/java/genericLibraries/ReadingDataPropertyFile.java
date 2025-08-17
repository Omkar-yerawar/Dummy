package genericLibraries;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.io.FileInputStream;

public class ReadingDataPropertyFile {
	
	public String getData(String key) throws FileNotFoundException, IOException{
		Properties properties = new Properties();
		properties.load(new FileInputStream(AutoConstant.propertyFilePath));
		return properties.getProperty(key);

}
}
