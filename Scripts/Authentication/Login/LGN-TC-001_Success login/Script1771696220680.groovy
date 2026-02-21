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

String username 	= GlobalVariable.username
String password 	= GlobalVariable.password
String baseUrl 		= GlobalVariable.baseUrl

// Start browser
WebUI.openBrowser(baseUrl)

// Login
CustomKeywords.'flows.LoginFlow.login'(username, password)


// verify success login
WebUI.waitForElementPresent(findTestObject('Pages/ProductPages/LblProducts'), 15)
WebUI.waitForElementVisible(findTestObject('Pages/ProductPages/LblProducts'), 15)
WebUI.verifyElementVisible(findTestObject('Pages/ProductPages/LblProducts'))
WebUI.verifyElementText(findTestObject('Pages/ProductPages/LblProducts'), 'Products')

WebUI.waitForElementPresent(findTestObject('Pages/ProductPages/buttonAddToCart'), 15)
WebUI.waitForElementVisible(findTestObject('Pages/ProductPages/buttonAddToCart'), 15)
WebUI.verifyElementVisible(findTestObject('Pages/ProductPages/buttonAddToCart'))

WebUI.waitForElementPresent(findTestObject('Pages/ProductPages/btnShoppingCart'), 15)
WebUI.waitForElementVisible(findTestObject('Pages/ProductPages/btnShoppingCart'), 15)
WebUI.verifyElementVisible(findTestObject('Pages/ProductPages/btnShoppingCart'))

// take screenshot
WebUI.takeScreenshot()

// close web
WebUI.closeBrowser()