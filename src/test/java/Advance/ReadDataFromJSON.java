package Advance;

import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReadDataFromJSON {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		FileReader fir = new FileReader("./src/test/resources/Data/commondata.json");
		JSONParser parse = new JSONParser();
		Object obj = parse.parse(fir);
		JSONObject jobj = (JSONObject) obj; // Down casting
		String value = jobj.get("Browser").toString();
		System.out.println(value);
		
	}
}
