package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import baseClass.BaseClass;
import utils.RetryAnalyzer;

public class LoginTest extends BaseClass{
	
	
	@Test (priority=1, groups= {"smoke","reg"}, description="login", dataProvider="dp", invocationCount=4, retryAnalyzer=RetryAnalyzer.class, alwaysRun=false, enabled=false, timeOut=3000, expectedExceptions=IOException.class, )
	public void t001() {
		
	}

}
