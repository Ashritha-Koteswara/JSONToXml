
import com.fasterxml.jackson.databind.ObjectMapper;
import org.yaml.snakeyaml.Yaml;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;

public class YamlToJson
{
    public static void main(String[] args) {

        File file= new File("src/main/resources/clipshare_gcp.yml");

        if (!file.exists() || !file.isFile() || file.length() == 0) {
            throw new IllegalArgumentException("Invalid YAML file");
        }
try {
    FileInputStream fis = new FileInputStream("src/main/resources/clipshare_gcp.yml");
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
