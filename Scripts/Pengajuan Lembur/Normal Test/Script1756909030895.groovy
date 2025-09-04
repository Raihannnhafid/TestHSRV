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

WebUI.callTestCase(findTestCase('PreTest Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pengajuan Lembur Page/Navigate To Cuti dan Lembur'))

WebUI.click(findTestObject('Pengajuan Lembur Page/Klik Pengajuan Lembur'))

WebUI.click(findTestObject('Pengajuan Lembur Page/Tambah Pengajuan Lembur'))

TestObject jenisLembur = findTestObject('Pengajuan Lembur Page/Pilih Jenis Lembur')
WebUI.selectOptionByValue(jenisLembur, 'Hari Kerja', false)

TestObject tanggalLembur = findTestObject('Pengajuan Lembur Page/Input Tanggal Lembur Element')
WebUI.executeJavaScript(
	"arguments[0].value='2025-09-2'; arguments[0].dispatchEvent(new Event('change'))",
	Arrays.asList(WebUI.findWebElement(tanggalLembur))
)

WebUI.click(findTestObject('Pengajuan Lembur Page/Input Jam Mulai'))

TestObject waktu = new TestObject('time_6pm')
waktu.addProperty("xpath", ConditionType.EQUALS, "//li[contains(@class,'react-datepicker__time-list-item') and text()='6:00 PM']")

WebUI.click(waktu)

//TestObject jamSelesai = findTestObject('Pengajuan Lembur Page/Input Jam Selesai')
//WebUI.selectOptionByValue(jenisSelesai, '9:15 PM', false)
//
//TestObject NamaPIC = findTestObject('Pengajuan Lembur Page/Select Nama PIC')
//WebUI.selectOptionByValue(NamaPIC, 'Admin', false)
//
//WebUI.setText(findTestObject('Pengajuan Lembur Page/Keterangan Lembur'), 'Test')








