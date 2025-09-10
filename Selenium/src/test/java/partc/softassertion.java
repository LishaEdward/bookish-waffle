package partc;

import org.testng.asserts.SoftAssert;

public class softassertion {
	

		
		public void m1()
		{
			System.out.println("Step1");
			System.out.println("step2");
			SoftAssert soft = new SoftAssert();
			soft.assertEquals(false, false);
			System.out.println("step3");
			System.out.println("step4");
			
			soft.assertAll();//if not provide this , it doesnot valid all the statements
		}
	}

