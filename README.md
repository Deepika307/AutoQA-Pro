# 🛒 Ecommerce Automation Framework

## 📌 Project Overview

This project is a Selenium-based automation framework developed for testing an e-commerce website.
It follows the **Page Object Model (POM)** design pattern and supports **data-driven testing**, **reporting**, and **modular structure** for scalability.

---

## 🚀 Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* Apache POI (Excel handling)
* Extent Reports

---

## 📂 Project Structure

```
EcommerceAT/
│
├── pom.xml
├── signup.xml
├── testng.xml
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/srm/
│   │           ├── pages/
│   │           │   ├── ProductsPage.java
│   │           │   ├── CartPage.java
│   │           │   ├── LoginPage.java
│   │           │   ├── SignupPage.java
│   │           │   ├── CheckoutPage.java
│   │           │   └── ContactUs.java
│   │           │
│   │           ├── utils/
│   │           │   ├── ExcelUtils.java
│   │           │   ├── ScreenshotUtil.java
│   │           │   ├── ConfigReader.java
│   │           │   └── WaitHelper.java
│   │           │
│   │           ├── driver/
│   │           │   └── DriverFactory.java
│   │           │
│   │           └── base/
│   │               └── BasePage.java
│   │
│   ├── test/
│   │   └── java/
│   │       └── com/srm/
│   │           ├── tests/
│   │           │   ├── ProductsTest.java
│   │           │   ├── CartTest.java
│   │           │   ├── CheckoutFlowTest.java
│   │           │   ├── LoginTest.java
│   │           │   ├── SignupTest.java
│   │           │   └── ContactUsTest.java
│   │           │
│   │           ├── base/
│   │           │   └── BaseTest.java
│   │           │
│   │           ├── listeners/
│   │           │   └── TestListener.java
│   │           │
│   │           └── dataproviders/
│   │               └── DataProviders.java
│   │
│   └── resources/
│       ├── config.properties
│       └── testdata.xlsx
│
├── reports/
│   └── ExtentReport.html
│
├── screenshots/
│   └── (failure screenshots)
│
└── .gitignore
```

---

## ✅ Features Implemented

* User Registration, Login, and Logout
* Product Search and Details Verification
* Add to Cart and Remove Items
* Checkout Flow with Payment
* Data-driven testing using Excel
* Screenshot capture on failure
* Extent Reports for execution results

---

## ▶️ How to Run

1. Clone the repository
2. Import as Maven Project in Eclipse
3. Run `testng.xml`

---

## 📊 Reporting

* Execution report: `reports/ExtentReport.html`
* Screenshots: `screenshots/`

---

## 👩‍💻 Author

Deepika
