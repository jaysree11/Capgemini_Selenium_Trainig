package Demo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Practice {
	@Test
	public void readData() throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/OrangeHRM_Common_Data/commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		//read
		String URL=prop.getProperty("url");//returns string as argument 
		//System.out.println(URL);
		String Browser =prop.getProperty("browser");
		String validUserName =prop.getProperty("username");
		String validPassword= prop.getProperty("password");
		
		System.out.println("The default browser for testing is:" +URL);
		System.out.println("The URL of the application for testing is :" +Browser);
		System.out.println("The Valid username for the application is:" +validUserName);
		System.out.println("The Valid username for the application is:" +validPassword);
		
		//write
		FileOutputStream fos=new FileOutputStream("./src/test/resources/OrangeHRM_Common_Data/write.properties");
		prop.setProperty("CandidateName","Thomas");
		prop.store(fos,null);
		fos.close();
		
	}

}