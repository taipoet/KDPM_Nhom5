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

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:57201/')

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/a_ng nhp'))

WebUI.setText(findTestObject('Page_ng Nhp/input_Nhp email'), '2')

WebUI.click(findTestObject('Page_ng Nhp/input_Nhp mt khu'))

WebUI.setEncryptedText(findTestObject('Page_ng Nhp/input_Nhp mt khu'), 'YC0926CP/9Y=')

WebUI.click(findTestObject('Page_ng Nhp/button_ng Nhp'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/a_Laptop'))

WebUI.click(findTestObject('Page_PhaiChiu  Tt c Laptop/img_Dell G15 5530'))

WebUI.click(findTestObject('Page_Dell G15 5530/button_THM VO GI'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_Dell G15 5530/a_Laptop'))

WebUI.click(findTestObject('Page_PhaiChiu  Tt c Laptop/img_HP Omen 16'))

WebUI.click(findTestObject('Page_HP Omen 16/button_THM VO GI'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_HP Omen 16/a_Ph kin'))

WebUI.click(findTestObject('Page_PhaiChiu  Tt c ph kin/img_Lenovo Legion M600 Wireless Gaming Mouse'))

WebUI.click(findTestObject('Page_Lenovo Legion M600 Wireless Gaming Mouse/button_THM VO GI'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_Lenovo Legion M600 Wireless Gaming Mouse/i_bi bi-cart3 fs-4'))

WebUI.click(findTestObject('Page_/a_Tip tc mua sm'))

