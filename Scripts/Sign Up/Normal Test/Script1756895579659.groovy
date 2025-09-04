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

// Buka browser & navigasi
WebUI.openBrowser('')

WebUI.navigateToUrl('http://103.180.125.62:3880/#/')

// Klik tombol Sign Up
WebUI.click(findTestObject('Sign Up Page/Button Sign Up Element'))

// Isi form teks
WebUI.setText(findTestObject('Sign Up Page/Nama Lengkap Element'), 'Budi')

WebUI.setText(findTestObject('Sign Up Page/Tempat Lahir Element'), 'Jakarta')

WebUI.setText(findTestObject('Sign Up Page/Nomor KTP Element'), '021824612048')

WebUI.setText(findTestObject('Sign Up Page/Alamat Email Element'), 'budiganteng@gmail.com')

WebUI.setText(findTestObject('Sign Up Page/Alamat Sesuai KTP Element'), 'Jl. Sudirman Jakarta')

WebUI.setText(findTestObject('Sign Up Page/Alamat Domisili Element'), 'Bogor Kota')

WebUI.setText(findTestObject('Sign Up Page/Nomor HP Aktif Element'), '082133488632')

// Isi tanggal lahir (input type="date")
TestObject tanggalLahir = findTestObject('Sign Up Page/Tanggal Lahir Element')

WebUI.executeJavaScript('arguments[0].value=\'2002-08-15\'; arguments[0].dispatchEvent(new Event(\'change\'))', Arrays.asList(
        WebUI.findWebElement(tanggalLahir)))

// Isi tanggal mulai join (input type="date")
TestObject tanggalMulaiJoin = findTestObject('Sign Up Page/Tanggal Mulai Join Element')

WebUI.executeJavaScript('arguments[0].value=\'2025-09-15\'; arguments[0].dispatchEvent(new Event(\'change\'))', Arrays.asList(
        WebUI.findWebElement(tanggalMulaiJoin)))

// Upload file KTP
TestObject uploadKTP = findTestObject('Sign Up Page/Upload Foto KTP Element')

String filePathKTP = 'C:\\Users\\User\\Pictures\\ktp_test.jpg'

WebUI.uploadFile(uploadKTP, filePathKTP)

// Upload file Selfie
TestObject uploadSelfie = findTestObject('Sign Up Page/Upload Foto Selfie Element')

String filePathSelfie = 'C:\\Users\\User\\Pictures\\selfie_test.jpg'

WebUI.uploadFile(uploadSelfie, filePathSelfie)

WebUI.takeScreenshot()

WebUI.delay(2)

// verifikasi kalau sudah terisi semua
//WebUI.click(findTestObject('Sign Up Page/Button Submit Element'))
// Tutup browser
WebUI.closeBrowser()

