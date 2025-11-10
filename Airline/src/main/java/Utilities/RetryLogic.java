package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer {

	@Override
	public boolean retry(ITestResult result) {
     int initcount =0;
    int  retrycount =2;
    
    if(initcount<retrycount)
    {
    	initcount++;
    	return true;
    }
		return false;
	}

}
