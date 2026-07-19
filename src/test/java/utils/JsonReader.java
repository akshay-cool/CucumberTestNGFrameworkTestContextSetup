package utils;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonReader {

	public JSONObject getJsonData(String testCaseName) throws Exception {

        JSONParser parser = new JSONParser();

        FileReader reader = new FileReader(
                System.getProperty("user.dir")
                + "/src/test/resources/testData.json");

        JSONObject jsonObject =
                (JSONObject) parser.parse(reader);

        return (JSONObject) jsonObject.get(testCaseName);
    }

}
