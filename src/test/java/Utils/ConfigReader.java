package Utils;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader 
{
	String path = ".//src//test/resources/config.properties";
	
	Properties prop = new Properties();
	
	public int getIntProperty(String key) throws IOException
	{
		FileReader file = new FileReader(path);
		prop.load(file);
		int intProperty = Integer.parseInt(prop.getProperty(key));
		return intProperty;
	}
	
	public String getStringProperty(String key) throws IOException
	{
		FileReader file = new FileReader(path);
		prop.load(file);
		String stringProperty = prop.getProperty(key);
		return stringProperty;
	}
	
}
