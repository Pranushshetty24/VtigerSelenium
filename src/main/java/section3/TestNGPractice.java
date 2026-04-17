package section3;


import org.testng.annotations.Test;
import org.testng.annotations.Ignore;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.Assert;

@Test
@Listeners(com.vtiger.propertiesUtility.ListenersImplementation.class)
public class TestNGPractice {
	
	public void nischithWakes() {
		//Assert.fail();
		System.out.println("Good orning Nischith");
	}
	
	public void nischithEats(){
		System.out.println("Eats Mysure Pak");
	}
	
	public void nischithMakesReels() {
		System.out.println("FAAAAAHHHH");
	}
	
	
	public void nischithSleeps() {
		System.out.println("Good night nischith");
	}
	
//	@Ignore
	public void nischithChats() {
		System.out.println("I love you sai Pallivi");
	}
}