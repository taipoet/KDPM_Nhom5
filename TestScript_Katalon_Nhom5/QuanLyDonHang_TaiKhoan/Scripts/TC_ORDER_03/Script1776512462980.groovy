import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.callTestCase(findTestCase('tc-muahang'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Page_PhaiChiu  Laptop  Ph kin/a_Admin'))

WebUI.click(findTestObject('Object Repository/Page_Index - Admin Panel/a_n Hng'))

TestObject btnXacNhanCuoi = new TestObject('btnXacNhanCuoi').addProperty('xpath', ConditionType.EQUALS, '(//*[contains(., \'Xác nhận\') or contains(., \'Xác Nhận\')])[last()]')

TestObject cellMaDon = new TestObject('cellMaDon').addProperty('xpath', ConditionType.EQUALS, '(//*[contains(., \'Xác nhận\') or contains(., \'Xác Nhận\')])[last()]/ancestor::tr/td[1]')

String maDonHang = WebUI.getText(cellMaDon)

println('Đang xử lý đơn hàng có mã: ' + maDonHang)

WebUI.scrollToElement(btnXacNhanCuoi, 5)

WebUI.click(btnXacNhanCuoi)

WebUI.waitForAlert(5)

WebUI.acceptAlert()

WebUI.delay(3)

TestObject cellCuoi = new TestObject('cellCuoi').addProperty('xpath', ConditionType.EQUALS, ('//tr[contains(., \'' + maDonHang) + '\')]/td[5]')

WebUI.waitForElementVisible(cellCuoi, 5)

String statusCuoi = WebUI.getText(cellCuoi)
WebUI.verifyMatch(statusCuoi, 'Đã xác nhận', false)
