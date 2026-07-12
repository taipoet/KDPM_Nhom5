import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

WebUI.callTestCase(findTestCase('TC_Admin_Login'), [:], FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_n Hng'))
WebUI.waitForPageLoad(5)

String xpathDongCuoiCung = "(//table//tbody//tr)[last()]"

TestObject cellTongTien = new TestObject('cellTongTien').addProperty('xpath', ConditionType.EQUALS, xpathDongCuoiCung + "/td[4]")

String textTongTien = WebUI.getText(cellTongTien).trim()


// Khớp với các định dạng: "22,900,000 VNĐ", "22.900.000đ", "500,000 đ"
String moneyRegex = "^\\d{1,3}([.,]\\d{3})*\\s?(VNĐ|VND|₫|đ|Đ|VND|vnd)\$"

// 6. Thực hiện kiểm tra so khớp
if (textTongTien.matches(moneyRegex)) {
    println ">>> [PASSED] TC_ORDER_07: Định dạng tiền tệ hiển thị hoàn toàn chính xác: " + textTongTien
} else {
    WebUI.verifyMatch(textTongTien, "ĐỊNH DẠNG TIỀN TỆ PHẢI CHỨA DẤU PHÂN CÁCH VÀ ĐƠN VỊ Đ/VNĐ", false, FailureHandling.CONTINUE_ON_FAILURE)
    println ">>> [BUG FOUND] TC_ORDER_07: Sai định dạng tiền tệ tệ! Thực tế hiển thị: " + textTongTien
}