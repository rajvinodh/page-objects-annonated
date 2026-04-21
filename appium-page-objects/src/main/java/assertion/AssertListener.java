package assertion;

import base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

@Slf4j
public class AssertListener implements IInvokedMethodListener {

    @Override
    public void beforeInvocation(IInvokedMethod iInvokedMethod, ITestResult iTestResult) {
        if(iInvokedMethod.getTestMethod().isTest()) {
           UISoftAssert.setNewInstance();
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod iInvokedMethod, ITestResult iTestResult) {
        if(iInvokedMethod.getTestMethod().isTest()) {
            try {
                log.info("Assert all is called for {} test", iInvokedMethod.getTestMethod().getMethodName());
                UISoftAssert.getInstance().assertAll();
            } catch (AssertionError assertionError){
                if (iTestResult.isSuccess()) {
                    iTestResult.setStatus(ITestResult.FAILURE);
                    iTestResult.setThrowable(assertionError);

                    new BaseTest().terminateApp();
                    log.error("[CONFIG OK] [afterMethod] {} — {}", iTestResult.getName(),
                            iTestResult.getThrowable().getMessage());
                    throw assertionError;
                } else {
                    log.error("Assert failure also occurred, see Test Body log for more info.");
                }
            }
        }
    }
}
