package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	

	    private Properties properties;

	    public ConfigReader() {
	        properties = new Properties();
	        try (InputStream input = getClass()
	                .getClassLoader()
	                .getResourceAsStream("config.properties")) {

	            properties.load(input);

	        } catch (Exception e) {
	            throw new RuntimeException("Failed to load config.properties");
	        }
	    }

	    public String getBrowser() {
	        return properties.getProperty("browser");
	    }

	    public String getUrl() {
	        return properties.getProperty("url");
	    }
	}



