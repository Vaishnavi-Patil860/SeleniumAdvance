package FileUtility;


	import java.io.FileInputStream;
	import java.io.IOException;
	import java.util.Properties;

	public class ReadData {
		
		
			public static String readSingleProperty(String key) throws IOException {

			    Properties prop = new Properties();
			    FileInputStream fis = new FileInputStream(
			            "./src/test/resources/Configuration.properties"
			    );
			    prop.load(fis);

			    return prop.getProperty(key);
			}
			
			public static String[] readMultipleProperties(String... keys) throws IOException {

			    Properties prop = new Properties();
			    FileInputStream fis = new FileInputStream(
			            "./src/test/resources/Configuration.properties"
			    );
			    prop.load(fis);

			    String[] values = new String[keys.length];

			    for (int i = 0; i < keys.length; i++) {
			        values[i] = prop.getProperty(keys[i]);
			    }

			    return values;
			}


		}


