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

WebUI.click(findTestObject('Page_Sn phm Test2/a_Laptop'))

WebUI.navigateToUrl('http://localhost:57201/Home/ChiTietSanPham/6340')

WebUI.click(findTestObject('Page_Object reference not set to an instanc_8809cf/table_NullReferenceException_ Object reference'))

WebUI.click(findTestObject('Page_Object reference not set to an instanc_8809cf/pre_Line 2'))

WebUI.click(findTestObject('Page_Object reference not set to an instanc_8809cf/body_Server Error in _ Application'))

WebUI.click(findTestObject('Page_Object reference not set to an instanc_8809cf/span_Server Error in _ Application'))

WebUI.click(findTestObject('Page_Object reference not set to an instanc_8809cf/h1_Server Error in _ Application'))

