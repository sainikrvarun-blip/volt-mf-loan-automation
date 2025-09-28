package com.volt.automation.tests.uiTests;

import static com.volt.automation.contants.EligibilityPageConstants.FUNCTIONAL_TEST_FILE_PATH;
import static com.volt.automation.utils.CsvReaderUtil.readCsvForTestMethod;

import com.volt.automation.base.BaseFrontEndTest;
import com.volt.automation.pages.EligibilityPage;
import java.lang.reflect.Method;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FunctionalTests extends BaseFrontEndTest {

  @BeforeMethod
  public void logTestStart(Method method) {
    logStep("=== Starting test: {} ===", method.getName());
  }

  @Test(dataProvider = "functionalTestDataProvider")
  public void testSubmitEligibilityValidPanAndMobile(String pan, String mobileNo){
    EligibilityPage eligibilityPage = new EligibilityPage();
    eligibilityPage.enterMobileAndPan(mobileNo, pan);
    eligibilityPage.clickCheckEligibility();
    eligibilityPage.waitForEligibilityResultScreen(10, 500);
    eligibilityPage.validateEligibilityForPanWithNoInvestment();
  }

  @Test(dataProvider = "functionalTestDataProvider")
  public void testSubmitEligibilityTrimmedPanAndMobile(String pan, String mobileNo){
    EligibilityPage eligibilityPage = new EligibilityPage();
    eligibilityPage.enterMobileAndPan(mobileNo, pan);
    eligibilityPage.clickCheckEligibility();
    eligibilityPage.waitForEligibilityResultScreen(10, 500);
    eligibilityPage.validateEligibilityForPanWithNoInvestment();
  }

  @Test(dataProvider = "functionalTestDataProvider")
  public void testSubmitButtonDisabledDuringProcessing(String pan, String mobileNo){
    EligibilityPage eligibilityPage = new EligibilityPage();
    eligibilityPage.enterMobileAndPan(mobileNo, pan);
    eligibilityPage.clickCheckEligibility();
    eligibilityPage.checkIsEligibilityButtonDisabled();
  }

  @Test(dataProvider = "functionalTestDataProvider")
  public void testEditDetailFunctionality(String pan, String mobileNo){
    EligibilityPage eligibilityPage = new EligibilityPage();
    eligibilityPage.enterMobileAndPan(mobileNo, pan);
    eligibilityPage.clickCheckEligibility();
    eligibilityPage.waitForEligibilityResultScreen(10, 500);
    eligibilityPage.validateEligibilityForPanWithNoInvestment();
    eligibilityPage.checkAndClickEditDetails();
    waitFor(3000);
    eligibilityPage.validateEditDetailScreen();
  }




  @DataProvider(name = "functionalTestDataProvider")
  public static Object[][] csvDataProvider(Method testMethod) throws Exception {
    String testMethodName = testMethod.getName();
    return readCsvForTestMethod(FUNCTIONAL_TEST_FILE_PATH, testMethodName);
  }

}
