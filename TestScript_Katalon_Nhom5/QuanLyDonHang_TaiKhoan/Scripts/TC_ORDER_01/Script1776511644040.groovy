import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('TC_Admin_Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Page_Index - Admin Panel/a_n Hng'))

WebUI.waitForPageLoad(10)

WebUI.verifyElementPresent(findTestObject('Page_Qun l n hng - Admin Panel/h2_Qun L n Hng'), 5)

WebUI.verifyTextPresent('MÃ ĐƠN HÀNG', false)

WebUI.verifyTextPresent('TỔNG TIỀN', false)

WebUI.verifyTextPresent('TRẠNG THÁI', false)

