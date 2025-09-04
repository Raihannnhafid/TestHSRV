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

WebUI.openBrowser('')

WebUI.navigateToUrl('http://103.180.125.62:3880/#/')

WebUI.click(findTestObject('Sign Up Page/Button Sign Up Element'))

WebUI.setText(findTestObject('Sign Up Page/Nama Lengkap Element'), '')

WebUI.setText(findTestObject('Sign Up Page/Tempat Lahir Element'), '')

WebUI.setText(findTestObject('Sign Up Page/Nomor KTP Element'), '')

WebUI.setText(findTestObject('Sign Up Page/Alamat Email Element'), '')

WebUI.setText(findTestObject('Sign Up Page/Alamat Sesuai KTP Element'), '')

WebUI.setText(findTestObject('Sign Up Page/Alamat Domisili Element'), '')

WebUI.setText(findTestObject('Sign Up Page/Nomor HP Aktif Element'), '')

TestObject tanggalLahir = findTestObject('Sign Up Page/Tanggal Lahir Element')

WebUI.executeJavaScript('arguments[0].value=\'\'; arguments[0].dispatchEvent(new Event(\'change\'))', Arrays.asList(WebUI.findWebElement(
            tanggalLahir)))

TestObject tanggalMulaiJoin = findTestObject('Sign Up Page/Tanggal Mulai Join Element')

WebUI.executeJavaScript('arguments[0].value=\'\'; arguments[0].dispatchEvent(new Event(\'change\'))', Arrays.asList(WebUI.findWebElement(
            tanggalMulaiJoin)))

WebUI.takeScreenshot()

WebUI.delay(2)

WebUI.closeBrowser(FailureHandling.STOP_ON_FAILURE)

