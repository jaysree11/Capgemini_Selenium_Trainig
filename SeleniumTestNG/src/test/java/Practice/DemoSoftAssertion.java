package Practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoSoftAssertion {
	 @Test
	    public void testMethod() {
		 
        String actualValue = "PEC";
        String expectedValue="PEC";
        //Soft Assertion
        SoftAssert sa=new SoftAssert();
        sa.assertEquals(actualValue, expectedValue);
        
        if(actualValue.equals(expectedValue)) {
        	System.out.println("Status:pass");
        }
        else {
        	System.out.println("Status:fail");
        	
        }
        sa.assertAll();
	
	 }
}