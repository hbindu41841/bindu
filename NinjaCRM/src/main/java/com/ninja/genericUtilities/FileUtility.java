package com.ninja.genericUtilities;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.bidi.module.Browser;

public class FileUtility {
	
	public String getDataFromProperties(String key) throws IOException
	{
		FileInputStream Fis = new FileInputStream("./src\\test\\resources\\commondata.properties");
		Properties prop = new Properties();
		prop.load(Fis);
		String value= prop.getProperty(key);
		return value;
		
	}
	
	public String getDataFromJson(String key) throws IOException, ParseException
	{
		JSONParser jsonparse = new JSONParser();
		FileReader reader = new FileReader("./src\\test\\resources\\commondata1.properties");
		Object javaobj = jsonparse.parse(reader);
		JSONObject obj = (JSONObject)javaobj;
		String value = obj.get(key).toString();
		return value;
		
	}
	
}