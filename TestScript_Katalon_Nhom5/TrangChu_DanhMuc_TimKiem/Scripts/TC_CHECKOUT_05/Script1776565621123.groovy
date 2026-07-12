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

WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_n Hng'))

WebUI.click(findTestObject('Page_Index - Admin Panel/img_DQ-ZONE'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/a_Laptop'))

WebUI.click(findTestObject('Page_PhaiChiu  Tt c Laptop/img_MSI GF63 Thin'))

WebUI.click(findTestObject('Page_MSI GF63 Thin/button_THM VO GI'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_MSI GF63 Thin/a_Ph kin'))

WebUI.click(findTestObject('Page_PhaiChiu  Tt c ph kin/img_Acer Predator Galea 311 Headset'))

WebUI.click(findTestObject('Page_Acer Predator Galea 311 Headset/button_THM VO GI'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_Acer Predator Galea 311 Headset/i_bi bi-cart3 fs-4'))

WebUI.click(findTestObject('Page_/a_Thanh Ton'))

WebUI.selectOptionByValue(findTestObject('Page_/select_province-select'), 'Tỉnh Tuyên Quang', false)

WebUI.selectOptionByValue(findTestObject('Page_/select_district-select'), 'Huyện Na Hang', false)

WebUI.selectOptionByValue(findTestObject('Page_/select_ward-select'), 'Xã Yên Hoa', false)

WebUI.setText(findTestObject('Page_/input_Nhp s nh, tn ng, thn xm'), '412948 heirhier')

WebUI.click(findTestObject('Page_/button_Xc Nhn Thanh Ton'))

WebUI.click(findTestObject('Page_/p_M n Hng_ DQZ-2026-04-19-092552'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_/a_Admin'))

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/span_navbar-toggler-icon'))

WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_n Hng'))

WebUI.click(findTestObject('Page_Index - Admin Panel/td_1002'))

WebUI.click(findTestObject('Page_Index - Admin Panel/td_DQZ-2026-04-19-092552'))

WebUI.click(findTestObject('Page_Index - Admin Panel/td_1002'))

WebUI.click(findTestObject('Page_Index - Admin Panel/td_21,190,000'))

WebUI.click(findTestObject('Page_Index - Admin Panel/td_Cha xc nhn'))

WebUI.click(findTestObject('Page_Index - Admin Panel/a_Chi tit'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/h3_Chi tit n hng_ DQZ-2026-04-19-092552'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/h5_Thng tin khch hng'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/span_Bi Gia Quyn'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/span_412948 heirhier, X Yn Hoa, Huyn Na Hang,'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/strong_DQZ-2026-04-19-092552'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/span_Cha xc nhn'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/span_21,190,000'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/div_Thng tin n hng'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/td_MSI GF63 Thin'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/td_Acer Predator Galea 311 Headset'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/td_20,000,000'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/td_1,190,000'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/td_20,000,000_1'))

WebUI.click(findTestObject('Page_Chi tit n hng - Admin Panel/td_1,190,000_1'))

