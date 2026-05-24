package hca.SeleniumUIAutomation;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadPropertiesUtility {

    String filePath;

    // Constructor
    public ReadPropertiesUtility(String filePath) {

        this.filePath = filePath;
    }

    // Method to read data from properties file
    public String getData(String userKey) throws IOException {

        FileInputStream myfile = new FileInputStream(filePath);

        Properties prop = new Properties();

        prop.load(myfile);

        return prop.getProperty(userKey);
    }
}