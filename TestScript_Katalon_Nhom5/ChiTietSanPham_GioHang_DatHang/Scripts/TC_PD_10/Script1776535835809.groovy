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

WebUI.setText(findTestObject('Page_ng Nhp/input_Nhp email'), 'admin')

WebUI.click(findTestObject('Page_ng Nhp/input_Nhp mt khu'))

WebUI.setEncryptedText(findTestObject('Page_ng Nhp/input_Nhp mt khu'), 'tzH6RvlfSTg=')

WebUI.click(findTestObject('Page_ng Nhp/button_ng Nhp'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_Sn Phm'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_Qun L Sn Phm - Admin Panel/a_Sa'))

WebUI.setText(findTestObject('Page_Sa Sn Phm - Admin Panel/input_so_luong'), '0')

WebUI.click(findTestObject('Page_Sa Sn Phm - Admin Panel/button_Lu'))

WebUI.click(findTestObject('Page_Qun L Sn Phm - Admin Panel/img_DQ-ZONE'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/a_Laptop'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_PhaiChiu  Tt c Laptop/a_Trang ch'))

WebUI.navigateToUrl('http://localhost:57201/Home/ChiTietSanPham?id=1')

WebUI.click(findTestObject('Page_ASUS TUF Gaming A15/div_Gi gc_ 25,000,000 VN'))

