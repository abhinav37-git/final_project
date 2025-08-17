# Simple JPetStore Automation Project

This is a beginner-friendly Selenium WebDriver automation project for the JPetStore application.

## Project Structure

### Page Objects (Without PageFactory)
- **EnterStorePage.java** - Handles clicking "Enter the Store" link
- **HomePage.java** - Handles sign in, search, and sign out functionality
- **SignInPage.java** - Handles login with username and password
- **SearchResultPage.java** - Handles clicking on first product from search results
- **ProductPage.java** - Handles adding product to cart
- **CartPage.java** - Handles proceeding to checkout
- **CheckoutPage.java** - Handles checkout process and order confirmation

### Test Classes
- **SimpleExcelReader.java** - Reads login data from Excel file
- **SimplePetStoreTest.java** - Main test class with complete shopping flow

## Test Flow
1. Open JPetStore website
2. Enter the store
3. Sign in using Excel data
4. Search for "Fish"
5. Click on first product from search results
6. Add product to cart
7. Proceed to checkout
8. Complete checkout process
9. Return to main menu
10. Sign out

## How to Run
1. Make sure you have Chrome and Edge browsers installed
2. Ensure `src/test/resources/testdata.xlsx` has login data in "LoginData" sheet
3. Run: `mvn clean test`

## Key Features
- **No PageFactory** - Uses simple `driver.findElement()` for better understanding
- **Excel Data Reading** - Reads login credentials from Excel file
- **Parallel Testing** - Runs tests on Chrome and Edge simultaneously
- **Simple Structure** - Easy to understand for beginners
- **Clear Comments** - Each step is explained with comments

## Files to Check
- `src/test/resources/testdata.xlsx` - Contains login data
- `testng.xml` - Test suite configuration
- `pom.xml` - Maven dependencies
