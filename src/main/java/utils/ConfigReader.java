package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader 
{
	private Properties props;
	
	public ConfigReader(String filepath)
	{
		props=new Properties();
		try(FileInputStream fis = new FileInputStream(filepath)) 
		{
			props.load(fis);
		}
		catch(IOException e)
		{
		  throw new RuntimeException("Failed to load config file: "+ filepath,e);
		}
	}

	public String get(String key) {
		String value = props.getProperty(key);
		if(value == null) {
			throw new IllegalArgumentException("Missing Key in config: " + key);
		}
		return value.trim();
	}
	public int getInt(String key) {
		String value = get(key);
		return Integer.parseInt(value);
	}
	
}
