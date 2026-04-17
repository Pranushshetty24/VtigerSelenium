package com.vtiger.propertiesUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementation implements IRetryAnalyzer {
	int count=1;
	int maxCount=4;

	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		while(count<=maxCount) {
			count++;
			return true;
			
		}
		return false;
	}

	
	
}
