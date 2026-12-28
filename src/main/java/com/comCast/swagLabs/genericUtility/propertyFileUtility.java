package com.comCast.swagLabs.genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class propertyFileUtility {
	public String readDataFromPropertyfile(String Key) throws Throwable {
		FileInputStream fis = new FileInputStream(IPathConstant.propertypath);
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(Key);
		return value;
	}

}
