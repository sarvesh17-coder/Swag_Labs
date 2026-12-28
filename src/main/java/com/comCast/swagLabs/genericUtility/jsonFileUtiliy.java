package com.comCast.swagLabs.genericUtility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class jsonFileUtiliy {
	public String readDataFromJson(String key) throws Throwable {
		FileReader fir = new FileReader(IPathConstant.jsonpath);
		JSONParser par = new JSONParser();
		Object obj = par.parse(fir);
		JSONObject jobj = (JSONObject) obj; // Down casting
		String value = jobj.get(key).toString();
		return value;
	}
}
