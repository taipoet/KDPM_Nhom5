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

WebUI.click(findTestObject('Page_Qun L Sn Phm - Admin Panel/td_MSI GF63 Thin'))

WebUI.click(findTestObject('Page_Qun L Sn Phm - Admin Panel/td_15'))

WebUI.doubleClick(findTestObject('Page_Qun L Sn Phm - Admin Panel/td_15'))

WebUI.click(findTestObject('Page_Qun L Sn Phm - Admin Panel/td_15'))

WebUI.click(findTestObject('Page_Qun L Sn Phm - Admin Panel/img_DQ-ZONE'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_/a_Laptop'))

WebUI.click(findTestObject('Page_PhaiChiu  Tt c Laptop/img_MSI GF63 Thin_1'))

WebUI.click(findTestObject('Page_MSI GF63 Thin/button_THM VO GI'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_MSI GF63 Thin/i_bi bi-cart3 fs-4'))

WebUI.click(findTestObject('Page_/a__2'))

WebUI.doubleClick(findTestObject('Page_/a__2'))

WebUI.click(findTestObject('Page_/a__2'))

WebUI.click(findTestObject('Page_/a_Thanh Ton'))

WebUI.selectOptionByValue(findTestObject('Page_/select_province-select'), 'Tỉnh Hà Giang', false)

WebUI.selectOptionByValue(findTestObject('Page_/select_district-select'), 'Huyện Đồng Văn', false)

WebUI.click(findTestObject('Page_/label_a ch Chi tit (S nh, ng.)_'))

WebUI.selectOptionByValue(findTestObject('Page_/select_ward-select'), 'Thị trấn Đồng Văn', false)

WebUI.setText(findTestObject('Page_/input_Nhp s nh, tn ng, thn xm'), '513 hwriohgw')

WebUI.click(findTestObject('Page_/button_Xc Nhn Thanh Ton'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_/a_Admin'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_Sn Phm'))

