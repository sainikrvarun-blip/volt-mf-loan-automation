package com.volt.automation.pages;

import static com.volt.automation.contants.EligibilityPageConstants.CHECK_ELIGIBILITY_FOR_FREE_TEXT;
import static com.volt.automation.contants.EligibilityPageConstants.EDIT_DETAILS_TEXT;
import static com.volt.automation.contants.EligibilityPageConstants.ENTER_MOBILE_NUMBER_TEXT;
import static com.volt.automation.contants.EligibilityPageConstants.ENTER_PAN_NUMBER_TEXT;
import static com.volt.automation.contants.EligibilityPageConstants.NO_INVESTMENT_FOUND_TEXT;
import static com.volt.automation.contants.EligibilityPageConstants.RY_WITH_ANOTHER_MOBILE_PAN_TEXT;

import com.volt.automation.base.BasePage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class EligibilityPage extends BasePage {

  protected static final Logger logger = LoggerFactory.getLogger(EligibilityPage.class);

  @FindBy(xpath = "//div[@class='input_errorContainer__G1jv6']//input[@placeholder='Enter mobile number']")
  private WebElement enterMobileNumber;

  @FindBy(xpath = "//div[@class='input_errorContainer__G1jv6']//input[@placeholder='Enter PAN']")
  private WebElement enterPan;

  @FindBy(xpath = "//div//button[@type='button' and @class='ant-btn css-k94ck0 ant-btn-primary ant-btn-color-primary ant-btn-variant-solid']")
  private WebElement checkEligibility;

  @FindBy(xpath = "//div[@class='button_buttonContainerPrimary__ij4d0']//span[text()='Edit details']")
  private WebElement  editDetails;

  @FindBy(xpath = "//div[@id='marketingIframe']//div[@class='mfcNoPortfolio_label1__vMwtt']")
  private WebElement noInvestmentFound;

  @FindBy(xpath = "//div[@id='marketingIframe']//div[@class='mfcNoPortfolio_label2__Yr9xG']")
  private WebElement tryWithAnotherMobileOrPan;


  public void enterMobileAndPan(String mobile, String pan){
    logger.info("==> Entering mobile and PAN");
    waitForVisible(enterMobileNumber).sendKeys(mobile);
    waitForVisible(enterPan).sendKeys(pan);
  }

  public void clickCheckEligibility(){
    logger.info("==> Clicking Check Eligibility button");
    waitForClickable(checkEligibility).click();
  }

  public void checkAndClickEditDetails(){
    logger.info("==> Checking edit details button");
    waitForClickable(editDetails).click();
  }

  public void checkIsEligibilityButtonDisabled(){
    logger.info("==> Checking check eligibility button disabled");
    checkEligibility = driver.findElement(By.xpath("//div//button[@type='button' and @class='ant-btn css-k94ck0 ant-btn-primary ant-btn-color-primary ant-btn-variant-solid']"));
    Assert.assertFalse(checkEligibility.isEnabled(), "Check eligibility button is enabled");
  }

  public void waitForEligibilityResultScreen(long timeInSec, long pollTimeInSec) {
    waitForElement(editDetails, timeInSec, pollTimeInSec);
  }

  public void validateEligibilityForPanWithNoInvestment(){
    logger.info("==> Validating eligibility for pan with no investment");
    List<WebElement> allElements = Arrays.asList(noInvestmentFound, tryWithAnotherMobileOrPan, editDetails);
    Map<WebElement, String> elementTextMap = new HashMap<>();
    elementTextMap.put(noInvestmentFound, NO_INVESTMENT_FOUND_TEXT);
    elementTextMap.put(tryWithAnotherMobileOrPan, RY_WITH_ANOTHER_MOBILE_PAN_TEXT);
    elementTextMap.put(editDetails, EDIT_DETAILS_TEXT);
    List<WebElement> displayedElements = getVisibleElements(allElements);
    validateVisibleElementsText(displayedElements, elementTextMap);

    Assert.assertEquals(allElements.size(), displayedElements.size(), "All elements are not displayed");
  }

  public void validateEditDetailScreen(){
    logger.info("==> Validating eligibility for pan with no investment");
    refreshElements();
    List<WebElement> allElements = Arrays.asList(enterMobileNumber, enterPan, checkEligibility);
    Map<WebElement, String> elementTextMap = new HashMap<>();
    elementTextMap.put(enterMobileNumber, ENTER_MOBILE_NUMBER_TEXT);
    elementTextMap.put(enterPan, ENTER_PAN_NUMBER_TEXT);
    elementTextMap.put(checkEligibility, CHECK_ELIGIBILITY_FOR_FREE_TEXT);
    List<WebElement> displayedElements = getVisibleElements(allElements);
    validateVisibleElementsText(displayedElements, elementTextMap);

    Assert.assertEquals(allElements.size(), displayedElements.size(), "All elements are not displayed");
  }


  /**
   * Check which elements are visible, log their status, and return the list of visible elements.
   *
   * @param elements List of WebElements to check
   * @return List of visible WebElements
   */
  public List<WebElement> getVisibleElements(List<WebElement> elements) {
    return elements.stream()
        .filter(e -> {
          boolean visible = false;
          try {
            visible = e.isDisplayed();
            if (visible) {
              logger.info("Element is visible: {}", e);
            } else {
              logger.warn("Element is NOT visible: {}", e);
            }
          } catch (Exception ex) {
            logger.error("Error checking visibility of element: {}", e, ex);
          }
          return visible;
        })
        .collect(Collectors.toList());
  }

  /**
   * Validate text of visible elements using streams and expected text map.
   *
   * @param visibleElements List of visible WebElements
   * @param expectedTexts   Map of WebElement -> expected text
   */
  public void validateVisibleElementsText(List<WebElement> visibleElements, Map<WebElement, String> expectedTexts) {
    visibleElements.stream()
        .filter(expectedTexts::containsKey) // Only validate elements that exist in the map
        .forEach(element -> {
          String expectedText = expectedTexts.get(element);
          // Determine actual text: either element text or placeholder if input field
          String actualText;
          String tagName = element.getTagName();
          if ("input".equalsIgnoreCase(tagName) || "textarea".equalsIgnoreCase(tagName)) {
            actualText = element.getAttribute("placeholder");
          } else {
            actualText = element.getText();
          }
          if (!expectedText.equals(actualText)) {
            logger.error("Text mismatch for element {}. Expected: '{}', Actual: '{}'",
                element, expectedText, actualText);
            throw new AssertionError("Text mismatch for element. Expected: '" + expectedText
                + "', Actual: '" + actualText + "'");
          } else {
            logger.info("Text matches expected for element {}: '{}'", element, expectedText);
          }
        });
  }



}
