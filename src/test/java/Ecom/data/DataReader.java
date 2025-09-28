package Ecom.data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class DataReader {
    public List<HashMap<String, String>> getJsonDataToMap() throws IOException {

        //Read json to Map

        String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir") + "src\\est\\java\\Ecom\\data\\PurchaseOrder.json"), StandardCharsets.UTF_8);

        //String to hashmap
        ObjectMapper mapper = new ObjectMapper();

        // Read JSON into a List of Maps
        List<HashMap<String, String>> data = mapper.readValue(
                jsonContent,
                new TypeReference<List<HashMap<String, String>>>() {}
        );

        return data;

    }
}
