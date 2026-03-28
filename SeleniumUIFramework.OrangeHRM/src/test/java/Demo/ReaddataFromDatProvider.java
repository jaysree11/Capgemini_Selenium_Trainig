package Demo;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReaddataFromDatProvider {
	@DataProvider
	Object[][]getdata(){
		return new Object[][] {
			{"Browser","chrome","1"},
			{"username","password","2"},
			{"Admin","admin123","3"},

			
		};
	}
	
	
	@DataProvider
	Object[][]getInfo(){
		return new Object[][] {
			{"Browser","firefox","1"},
			{"username","user","2"},
			{"password","user123","3"},
		};
	}
	
	
	@Test(dataProvider ="SampleData")
	public void readingFromDataProvider(String key,String value,String data) {
		System.out.println("My key is: "+key+"========>>>> My Value is: "+value+"----->>My data is:"+data);
	}
}
