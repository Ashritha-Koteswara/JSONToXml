import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class JsonToXml {

    public static void main(String[] args) {

        File file = new File("src/main/resources/output.json");
        if(!file.exists()|| !file.isFile()|| file.length()==0)
        throw new IllegalArgumentException("Invalid JSON File ");

        ObjectMapper mapper = new ObjectMapper();
        try {
            FileWriter writer = new FileWriter(new File("src/main/resources/output.xml"));

            JsonNode data = mapper.readTree(file);
            XmlMapper xmlMapper = new XmlMapper();
            String stringXml = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);
          writer.write(stringXml);
         writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
