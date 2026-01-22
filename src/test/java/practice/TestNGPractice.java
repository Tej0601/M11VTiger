package practice;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(GenericUtility.ListenersImplementation.class)
public class TestNGPractice {
	
	@Test(priority=-1,enabled = true)
	public void createUser() {
		System.out.println("User Created");
	}
	
	@Test(priority=1,invocationCount = 4)
	public void modifyUser() {
		System.out.println("User Modified");
	}
	
	
	@Test(priority=2,dependsOnMethods={"createUser","modifyUser"})
	public void deleteUser() {
		System.out.println("User Deleted");
	}

}
