package Practice;

import org.testng.annotations.Test;

public class TestPractice {
	
	@Test
	public void TestMethod1() {
		System.out.println("---Executing TestMethod1---");
		
	}
	@Test
	
	public void TestMethod2() {
		System.out.println("---Executing TestMethod2---");
		
	}

	@Test
	public void Login() {
		System.out.println("----Executing----");
	}
	
	@Test(dependsOnMethods="Login")
	public void logout() {
		System.out.println("--executing method2--");
	}

}