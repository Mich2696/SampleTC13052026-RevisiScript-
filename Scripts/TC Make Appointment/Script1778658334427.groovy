import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.webui.common.WebUiCommonHelper as Helper
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebElement
import com.kms.katalon.core.webui.driver.DriverFactory
 org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By
import org.openqa.selenium.WebElement

String userNameValue = 'John Doe'
String passwordValue = 'ThisIsNotAPassword'

WebUI.openBrowser('')

WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/profile.php#login')

WebUI.maximizeWindow()

TestObject usernameField = new TestObject('usernameField')
usernameField.addProperty('id', ConditionType.EQUALS, 'txt-username')
WebUI.waitForElementVisible(usernameField, 10)
WebUI.setText(usernameField, userNameValue)

TestObject passwordField = new TestObject('passwordField')
passwordField.addProperty('id', ConditionType.EQUALS, 'txt-password')
WebUI.waitForElementVisible(passwordField, 10)
WebUI.setText(passwordField, passwordValue)

TestObject login = new TestObject ('login')
login.addProperty('tag', ConditionType.EQUALS, 'button')
login.addProperty('id', ConditionType.EQUALS, 'btn-login')
WebUI.verifyElementPresent(login, 10)
WebUI.click(login)

TestObject clickfasility = new TestObject ('clickfasility')
clickfasility.addProperty('tag', ConditionType.EQUALS, 'select')
clickfasility.addProperty('id', ConditionType.EQUALS, 'combo_facility')
WebUI.click(clickfasility)

TestObject selectfasilty = new TestObject ('selectfasilty')
selectfasilty.addProperty('tag', ConditionType.EQUALS, 'option')
selectfasilty.addProperty('value', ConditionType.EQUALS, 'Hongkong CURA Healthcare Center')
WebUI.click(selectfasilty)

TestObject clickcheckboxhospital = new TestObject('clickcheckboxhospital')
clickcheckboxhospital.addProperty('tag', ConditionType.EQUALS, 'input')
clickcheckboxhospital.addProperty('id', ConditionType.EQUALS, 'chk_hospotal_readmission')
WebUI.click(clickcheckboxhospital)

WebUI.executeJavaScript("document.getElementById('txt_visit_date').value='13/05/2026'", null)

WebUI.executeJavaScript("document.getElementById('txt_comment').value='Testingautomation'", null)

TestObject bookAppointment = new TestObject('bookAppointment')
bookAppointment.addProperty('id', ConditionType.EQUALS, 'btn-book-appointment')
WebUI.waitForElementClickable(bookAppointment, 10)
WebUI.click(bookAppointment)

////WebUI.closeBrowser()



