package ApsrtcAutomation;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadPropertiesUtility {

	String root;

	String filePath;

	FileInputStream myfile;

	Properties prop;

	public ReadPropertiesUtility(String filePath) {

		this.filePath = filePath;
	}

	public String getData1(String userKey) throws IOException {

		FileInputStream myfile = new FileInputStream(
				root + "\\TestData\\SauceDemoData.properties");

		Properties prop = new Properties();

		prop.load(myfile);

		return prop.getProperty(userKey);
	}

	public String getData(String userKey) {

		try {

			myfile = new FileInputStream(filePath);

			prop = new Properties();

			prop.load(myfile);

		} catch (IOException e) {

			e.printStackTrace();

			System.out.println("Exception :" + e);
		}

		return prop.getProperty(userKey);
	}
}