package screens

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class DashboardLoginScreen {
	@Keyword
	def inputUsername(String username) {
		WebUI.waitForElementVisible(findTestObject('Object Repository/Pages/DashboardLoginPages/inputUserName'), 15)
		WebUI.verifyElementVisible(findTestObject('Object Repository/Pages/DashboardLoginPages/inputUserName'))
		WebUI.setText(findTestObject('Pages/DashboardLoginPages/inputUserName'), username)
	}

	@Keyword
	def inputPassword(String password) {
		WebUI.waitForElementVisible(findTestObject('Pages/DashboardLoginPages/inputPassword'), 15)
		WebUI.verifyElementVisible(findTestObject('Pages/DashboardLoginPages/inputPassword'))
		WebUI.setText(findTestObject('Pages/DashboardLoginPages/inputPassword'), password)
	}

	@Keyword
	def clickLogin() {
		WebUI.waitForElementVisible(findTestObject('Pages/DashboardLoginPages/btnLogin'), 15)
		WebUI.verifyElementVisible(findTestObject('Pages/DashboardLoginPages/btnLogin'))
		WebUI.click(findTestObject('Pages/DashboardLoginPages/btnLogin'))
	}
}
