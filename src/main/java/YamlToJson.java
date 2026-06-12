import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;

public class YamlToJson
{
    public static void main(String[] args) {

        File file= new File("src/main/resources/config.yaml");

        if (!file.exists() || !file.isFile() || file.length() == 0) {
            throw new IllegalArgumentException("Invalid YAML file");
        }
try {
    FileInputStream fis = new FileInputStream("src/main/resources/config.yaml");
    FileWriter writer = new FileWriter("src/main/resources/output.json");
    Yaml yaml = new Yaml();
    ObjectMapper mapper = new ObjectMapper();
    Object data = yaml.load(fis);
    String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);

    writer.write(json);
    writer.close();
    fis.close();
} catch (Exception e) {
    throw new RuntimeException(e);
}



    }
}
