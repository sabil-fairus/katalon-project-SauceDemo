import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String username = ((username != null) ? username : "standard_user")
String password = ((password != null) ? password : "secret_sauce")

println("=== TEST START ===")
println("Username: " + username)
println("Password: " + password)

'Buka website SauceDemo'
WebUI.openBrowser('') 
WebUI.navigateToUrl('https://www.saucedemo.com/')

'Debug: Cek halaman login'
println("URL sebelum login: " + WebUI.getUrl()) 
println("Title: " + WebUI.getWindowTitle()) 

'Input username'
WebUI.setText(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_user-name'), username)
println("✓ Username diinput")

'Input password'
WebUI.setText(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_password'), password)
println("✓ Password diinput")

'Klik tombol login'
WebUI.click(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_login-button'))
println("✓ Tombol login diklik")

'Tunggu dan cek hasil'
WebUI.delay(3)

'Debug: Cek status setelah login'
String currentUrl = WebUI.getUrl() 
String pageTitle = WebUI.getWindowTitle() 
println("URL setelah login: " + currentUrl)
println("Title setelah login: " + pageTitle)

'Cek apakah login berhasil atau gagal'
if (currentUrl.contains('inventory.html')) {
	println("✓ LOGIN BERHASIL - Masuk ke inventory page")
	WebUI.verifyTextPresent('Products', false) 
	println("✓ " + username + " logged in successfully")
} else if (WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Swag Labs/h3_Epic sadface Sorry, this user has been locked out'), 5, FailureHandling.OPTIONAL)) {
	println("✓ locked_out_user failed as expected")
} else if (WebUI.verifyTextPresent('Epic sadface', false, FailureHandling.OPTIONAL)) {
	String errorText = WebUI.getText(findTestObject('Object Repository/Page_Swag Labs/h3_DataTest')) // ← WebUI
	println("✗ Login gagal: " + errorText)
} else {
	println("✗ Login gagal - tetap di halaman login")
	println("Mungkin object tombol login salah")
}

'Tutup browser'
WebUI.closeBrowser()
println("=== TEST END ===")