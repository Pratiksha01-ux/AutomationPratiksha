package Listeners;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listenerss implements ITestListener {
	
	@Override
	public void onTestStart(ITestResult result)
	{
		System.out.println("**Test Started :"+result.getName());
		
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("**Test success:" + result.getName());
	}
	
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		System.out.println("**Test Failure:"+result.getName());
	}
}
