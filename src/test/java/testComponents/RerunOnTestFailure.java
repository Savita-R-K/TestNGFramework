package testComponents;

import org.openqa.selenium.StaleElementReferenceException;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RerunOnTestFailure implements IRetryAnalyzer {

    //giving retry method in the @test of invalidProduct method which is going to fAIL-> place order test
    int count = 0;
    int maxTry = 1;

    @Override
    public boolean retry(ITestResult result) {
        //Exception based retry
//        Throwable exception = result.getThrowable();
//        if (exception instanceof StaleElementReferenceException && count<maxTry){
        if (count < maxTry) {
            count++;
            System.out.println("Retrying: " + result.getName() + " | Attempt: " + count);
            return true;
        }
        return false;
    }
}
