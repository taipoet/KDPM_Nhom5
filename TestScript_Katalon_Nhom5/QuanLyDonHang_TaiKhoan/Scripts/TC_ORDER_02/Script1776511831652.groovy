import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('TC_Admin_Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Page_Index - Admin Panel/a_n Hng'))

WebUI.waitForPageLoad(10)

String maDonHang = 'DQZ-2025-10-28-170021'

WebUI.waitForElementVisible(findTestObject('Page_Qun l n hng - Admin Panel/a_Chi tit'), 5)

WebUI.click(findTestObject('Page_Qun l n hng - Admin Panel/a_Chi tit'))

WebUI.waitForPageLoad(5)

WebUI.verifyTextPresent(maDonHang, false)

WebUI.verifyTextPresent('Chi tiết đơn hàng:', false)

