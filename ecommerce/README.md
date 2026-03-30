# Selenium POM Automation Framework – E-commerce Website

## Project Description
This project is a Selenium Automation Framework developed using:
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Data Driven Testing (Excel)
- Apache POI
- TestNG Listeners
- Screenshots on Failure
- AutoIT File Upload
- ChromeOptions
- Explicit Waits

The automation is implemented on:
https://automationexercise.com/

## Test Scenarios Automated
1. User Signup (Data Driven using Excel)
2. User Login
3. Contact Us Form
4. Products Page
5. Add Product to Cart
6. View Cart
7. Proceed to Checkout
8. Place Order
9. Payment
10. Logout

## Framework Structure
- base → BaseTest
- driver → DriverFactory
- pages → Page Classes
- tests → Test Classes
- utils → ExcelUtils, ScreenshotUtil
- resources → config.properties, testdata.xlsx

## How to Run
Right click testng.xml → Run As → TestNG Suite