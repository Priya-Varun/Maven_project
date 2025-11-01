package com.epharma.testscript;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PharmacyModule 
{
	@Test
	public void orderMedicines()
	{
		Reporter.log("Medicine has been ordered",true);
	}

}
