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

WebUI.navigateToUrl('http://localhost:57201/Admin/SanPham')

WebUI.setText(findTestObject('Page_ng Nhp/input_Nhp email'), '1')

WebUI.setEncryptedText(findTestObject('Page_ng Nhp/input_Nhp mt khu'), 'HeCM15nHKBI=')

WebUI.click(findTestObject('Page_ng Nhp/button_ng Nhp'))

WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_Sn Phm'))

WebUI.click(findTestObject('Page_Qun L Sn Phm - Admin Panel/a_To Sn Phm'))

WebUI.setText(findTestObject('Page_To Sn Phm - Admin Panel/input_V d_ Asus'), 'ASUS ROG Strix (Test Lần 2)')

WebUI.selectOptionByValue(findTestObject('Page_To Sn Phm - Admin Panel/select_danh_muc_id'), '1', false)

WebUI.selectOptionByValue(findTestObject('Page_To Sn Phm - Admin Panel/select_thuong_hieu_id'), '1', false)

WebUI.setText(findTestObject('Page_To Sn Phm - Admin Panel/input_Gi gc'), '30000000')

WebUI.setText(findTestObject('input_Gia_Khuyen_Mai'), '28500000')

WebUI.setText(findTestObject('Page_To Sn Phm - Admin Panel/input_Nhp s lng'), '10')

WebUI.setText(findTestObject('Page_To Sn Phm - Admin Panel/input_Nhp m t hoc thng s k thut'), 'Laptop cấu hình cao')

WebUI.uploadFile(findTestObject('Page_To Sn Phm - Admin Panel/input_hinh_anh'), 'D:\\KDPM\\TestImages\\rog.jpg')

WebUI.click(findTestObject('Page_To Sn Phm - Admin Panel/button_To sn phm'))

WebUI.delay(3)

WebUI.setText(findTestObject('input_Nhap_Ten_SP'), 'ASUS ROG Strix (Test Lần 2)')

WebUI.click(findTestObject('input_Loc'))

WebUI.delay(2)

WebUI.verifyTextPresent('ASUS ROG Strix (Test Lần 2)', false)

WebUI.verifyTextPresent('Đang Sale', false)

