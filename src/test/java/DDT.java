import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class DDT {
	public static void main(String[] args) throws Throwable  {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("Browser");
		System.out.println(BROWSER);
		String URL = prop.getProperty("Url");
		System.out.println(URL);
		String USERNAME = prop.getProperty("Username");
		System.out.println(USERNAME);
		String PASSWORD = prop.getProperty("Password");
		System.out.println(PASSWORD);
		
	}

}