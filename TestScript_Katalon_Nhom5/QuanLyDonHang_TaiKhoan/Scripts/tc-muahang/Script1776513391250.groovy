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

WebUI.callTestCase(findTestCase('TC_Admin_Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/img_DQ-ZONE'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/button_Mua ngay'))

WebUI.selectOptionByValue(findTestObject('Page_/select_province-select'), 'Thành phố Hà Nội', false)

WebUI.selectOptionByValue(findTestObject('Page_/select_district-select'), 'Quận Ba Đình', false)

WebUI.selectOptionByValue(findTestObject('Page_/select_ward-select'), 'Phường Phúc Xá', false)

WebUI.setText(findTestObject('Page_/input_Nhp s nh, tn ng, thn xm'), '140 Lê Trọng Tấn')

WebUI.click(findTestObject('Page_/button_Xc Nhn Thanh Ton'))

