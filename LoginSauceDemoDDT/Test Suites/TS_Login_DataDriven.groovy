import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

def testData = findTestData("login_data")

for (int i = 1; i <= testData.getRowNumbers(); i++) {
	String username = testData.getValue("username", i)
	String password = testData.getValue("password", i)
	
	println("=== Running iteration ${i}/${testData.getRowNumbers()} ===")
	println("username: ${username}")
	println("password: ${password}")
	
	WebUI.callTestCase(findTestCase("Test Cases/TC_Login_SauceDemo"),
		['username': username, 'password': password],
		FailureHandling.STOP.ON.FAILURE)
	
	println("=== Iteration ${i} completed ===")
}