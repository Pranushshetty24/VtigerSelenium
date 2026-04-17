package section3;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hardassertion {
	
	@Test
	public void strictLevelComparison() {
		String expectedName ="Ramu";
		String actualName="Ramu";
		System.out.println("Hard Assertion Starts");
		Assert.assertEquals(actualName, expectedName);
		Assert.assertEquals(actualName.equals(expectedName),true);
		System.out.println("HArd Assertion mid");
		Assert.assertFalse(actualName.equals(expectedName));	
		Assert.assertTrue(actualName.equals(expectedName));	
		System.out.println("Hard assertion ends");
		
	}

}
