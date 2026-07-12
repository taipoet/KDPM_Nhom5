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
import com.kms.katalon.core.testobject.ConditionType as ConditionType


WebUI.callTestCase(findTestCase('TC_Admin_Login'), [:], FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_n Hng'))
WebUI.waitForPageLoad(5)

String xpathDongCuoiCung = "(//table//tbody//tr)[last()]"

TestObject cellMaDonCuoi = new TestObject('cellMaDonCuoi').addProperty('xpath', ConditionType.EQUALS, xpathDongCuoiCung + "/td[2]")
String maDonHangCuoi = WebUI.getText(cellMaDonCuoi)


String xpathNutXoaDongCuoi = xpathDongCuoiCung + "/td[last()]//*[contains(@class, 'delete') or contains(@class, 'trash') or contains(@class, 'remove') or contains(text(), 'Xóa')]"

TestObject btnXoaDongCuoi = new TestObject('btnXoaDongCuoi').addProperty('xpath', ConditionType.EQUALS, xpathNutXoaDongCuoi)

WebUI.waitForElementVisible(btnXoaDongCuoi, 5)
WebUI.click(btnXoaDongCuoi)

WebUI.acceptAlert()
WebUI.waitForPageLoad(5)

WebUI.click(findTestObject('Page_Xa n hng - Admin Panel/button_Xc nhn xa'))
WebUI.waitForPageLoad(5)

WebUI.verifyTextNotPresent(maDonHangCuoi, false)

