package Advance;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/Data/commondata.properties");
		
		Properties prop = new Properties();
		
		prop.load(fis);
		
		String BROWSER = prop.getProperty("Browser");
		
		System.out.println(BROWSER);
	}

}
