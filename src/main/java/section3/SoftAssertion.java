package section3;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {

	@Test
	public void softAssertion() {
		String exceptedfood ="Briyani";
		String actualFood = "Chicken Briyani";
		System.out.println("Soft Assertion starts");
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualFood, exceptedfood);
		s.assertTrue(actualFood.contains(exceptedfood));
		System.out.println("Soft Asserstion ends");
		s.assertAll();		
	}
}