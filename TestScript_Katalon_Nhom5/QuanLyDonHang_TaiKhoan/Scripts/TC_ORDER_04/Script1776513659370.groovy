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

WebUI.click(findTestObject('Object Repository/Page_Index - Admin Panel/a_n Hng'))

TestObject btnXacNhanCuoi = new TestObject('btnXacNhanCuoi').addProperty('xpath', ConditionType.EQUALS, '(//*[contains(., \'Xác nhận\') or contains(., \'Xác Nhận\')])[last()]')

WebUI.scrollToElement(btnXacNhanCuoi, 5)

WebUI.click(btnXacNhanCuoi)

WebUI.waitForAlert(5)

WebUI.acceptAlert()

TestObject cellMaDon = new TestObject('cellMaDon').addProperty('xpath', ConditionType.EQUALS, '(//*[contains(., \'Xác nhận\') or contains(., \'Xác Nhận\')])[last()]/ancestor::tr/td[1]')

String maDonHang = WebUI.getText(cellMaDon)

TestObject cellCuoi = new TestObject('cellCuoi').addProperty('xpath', ConditionType.EQUALS, ('//tr[contains(., \'' + maDonHang) + '\')]/td[5]')

WebUI.waitForElementVisible(cellCuoi, 5)

String statusCuoi = WebUI.getText(cellCuoi)
WebUI.verifyMatch(statusCuoi, 'Đã xác nhận', false)

WebUI.comment("Trạng thái không bị thay đổi sau khi xác nhận lại!")
