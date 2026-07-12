import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('TC_Admin_Login'), [:], FailureHandling.STOP_ON_FAILURE)

TestData dataExcel = findTestData('Data Files/Data_Validation_TaiKhoan')

for (int row = 1; row <= dataExcel.getRowNumbers(); row++) {
    
    String ten = dataExcel.getValue('hoTen', row)
    String mail = dataExcel.getValue('email', row)
    String pass = dataExcel.getValue('password', row)
    String phone = dataExcel.getValue('sdt', row)
    String chucVu = dataExcel.getValue('vaiTro', row)


    WebUI.click(findTestObject('Page_Admin Dashboard - Admin Panel/a_Ngi Dng'))
    WebUI.waitForPageLoad(5)

    WebUI.click(findTestObject('Page_Qun l ngi dng - Admin Panel/a_Thm ngi dng'))

    WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_H v tn_ho_ten'), ten)
    WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_a ch Email_email'), mail)
    WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_Mt khu_mat_khau'), pass)
    WebUI.setText(findTestObject('Page_Thm ngi dng mi - Admin Panel/input_S in thoi_so_dien_thoai'), phone)
    
    if (chucVu != null && chucVu.trim() != "") {
        WebUI.selectOptionByValue(findTestObject('Page_Thm ngi dng mi - Admin Panel/select_Chn chc vQun tr vinNgi dng'), chucVu, false)
    } else {
        WebUI.selectOptionByIndex(findTestObject('Page_Thm ngi dng mi - Admin Panel/select_Chn chc vQun tr vinNgi dng'), 0)
    }

    WebUI.click(findTestObject('Page_Thm ngi dng mi - Admin Panel/button_To ti khon'))

    WebUI.delay(1)
}