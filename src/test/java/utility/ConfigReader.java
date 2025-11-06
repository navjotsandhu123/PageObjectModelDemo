package utility;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	static Properties property = new Properties();
	
	public static void readconfig() throws IOException {
		
		FileReader file = new FileReader("C:\\Users\\navjo\\eclipse-workspace\\POMRevision\\src\\test\\resources\\configdata.properties");
		property.load(file);
		
	}

	public static String getPropertyValue(String Key) {
		return property.getProperty(Key);
		
	}
}
