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

WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_Ngi Dng'))

WebUI.click(findTestObject('Page_Qun l ngi dng - Admin Panel/a_Thm ngi dng'))

WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_H v tn_ho_ten'), 'buigiaquyen')

WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_a ch Email_email'), '2@gmail.com')

WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_Mt khu_mat_khau'), 'Giaquyen@1011')

WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_S in thoi_so_dien_thoai'), '0866510657')

WebUI.selectOptionByValue(findTestObject('Page_Thm ngi dng mi - Admin Panel/select_Chn chc vQun tr vinNgi dng'), 'admin', 
    false)

WebUI.click(findTestObject('Page_Thm ngi dng mi - Admin Panel/button_To ti khon'))

WebUI.verifyElementPresent(findTestObject('Page_Thm ngi dng mi - Admin Panel/span_Email ny  c s dng bi mt ti khon khc'), 
    5)

WebUI.verifyElementText(findTestObject('Page_Thm ngi dng mi - Admin Panel/span_Email ny  c s dng bi mt ti khon khc'), 'Email này đã được sử dụng bởi một tài khoản khác!')

