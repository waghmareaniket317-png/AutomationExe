# AutomationExercise – Enhanced Test Suite 🚀

> **Framework:** Selenium + Cucumber (BDD) + Karate (API) + Allure Reports  
> **Language:** Java 21 | **Build:** Maven | **Site:** https://automationexercise.com

---

## 📁 Project Structure

```
AutomationExercise/
├── pom.xml
├── src/
│   ├── main/java/com/skillio/
│   │   ├── base/
│   │   │   ├── Hooks.java              ← Browser launch/quit + screenshot on fail
│   │   │   └── Keyword.java            ← WebDriver factory (Chrome/Firefox/Edge)
│   │   ├── pages/
│   │   │   ├── LoginPage.java          ← Login / logout locators & actions
│   │   │   ├── RegistrationPage.java   ← ✨ NEW – Full registration flow
│   │   │   ├── DashboardPage.java      ← Product nav via category
│   │   │   ├── ProductPage.java        ← ✨ NEW – Search, detail, category nav
│   │   │   ├── AddToCart.java          ← Add to cart (original)
│   │   │   ├── CartPage.java           ← ✨ NEW – Multi-item, remove, totals
│   │   │   ├── CheckoutPage.java       ← ✨ NEW – Checkout + payment validation
│   │   │   ├── Payment.java            ← Original payment page
│   │   │   ├── LogOut.java             ← Logout
│   │   │   └── ContactPage.java        ← ✨ NEW – Contact form (positive + negative)
│   │   └── utils/
│   │       └── WaitUtils.java          ← Safe click, sendKeys, isDisplayed, ad blocker
│   └── test/
│       ├── java/com/skillio/
│       │   ├── runner/
│       │   │   ├── TestRunner.java         ← Main runner (all tags)
│       │   │   ├── SmokeTestRunner.java    ← ✨ NEW – @smoke only
│       │   │   ├── NegativeTestRunner.java ← ✨ NEW – @negative only
│       │   │   └── KarateApiRunner.java    ← ✨ NEW – Karate API runner
│       │   ├── stepdefination/
│       │   │   └── StepDefination.java     ← All step definitions (UI)
│       │   └── karate/
│       │       ├── karate-config.js        ← Karate base URL config
│       │       ├── UserApi.feature         ← ✨ NEW – User API tests
│       │       ├── ProductApi.feature      ← ✨ NEW – Product/Brand API tests
│       │       └── OrderApi.feature        ← ✨ NEW – Order/Cart API tests
│       └── resources/features/
│           ├── UserModule.feature      ← ✨ NEW – Registration + Login + Logout
│           ├── ProductModule.feature   ← ✨ NEW – Product list, search, categories
│           ├── CartModule.feature      ← ✨ NEW – Cart add, remove, totals
│           ├── CheckoutFlow.feature    ← ✨ NEW – Full checkout + negative cases
│           ├── ContactForm.feature     ← ✨ NEW – Contact form positive + negative
│           └── E2E.feature             ← Full end-to-end user journey
```

---

## ✅ Test Coverage Summary

### 👤 User Module
| # | Test Case | Type | Tag |
|---|-----------|------|-----|
| 1 | Valid registration with all correct details | ✅ Positive | @registration |
| 2 | Login with valid email & password | ✅ Positive | @smoke @login |
| 3 | Logout successfully | ✅ Positive | @smoke @logout |
| 4 | Register with already existing email | ❌ Negative | @negative |
| 5 | Login with wrong password | ❌ Negative | @negative @login |
| 6 | Login with empty fields | ❌ Negative | @negative @login |
| 7 | Login with invalid email format (abc.com) | ❌ Negative | @negative @login |

### 🛍️ Product Module
| # | Test Case | Type | Tag |
|---|-----------|------|-----|
| 8 | Product list loads properly | ✅ Positive | @smoke |
| 9 | Search valid product (existing item) | ✅ Positive | @smoke |
| 10 | Product details page opens correctly | ✅ Positive | @smoke |
| 11 | Category navigation – Women/Dress | ✅ Positive | @positive |
| 12 | Category navigation – Men/Jeans | ✅ Positive | @positive |
| 13 | Category navigation – Kids | ✅ Positive | @positive |
| 14 | Search invalid product (no result) | ❌ Negative | @negative |
| 15 | Open broken product link (999) | ❌ Negative | @negative |

### 🛒 Cart Module
| # | Test Case | Type | Tag |
|---|-----------|------|-----|
| 16 | Product added to cart successfully | ✅ Positive | @smoke |
| 17 | Multiple products added to cart | ✅ Positive | @positive |
| 18 | Cart quantity updated correctly | ✅ Positive | @positive |
| 19 | Cart total price calculated correctly | ✅ Positive | @positive |
| 20 | Remove product – empty cart message | ❌ Negative | @negative |
| 21 | Quantity = 0 – minimum enforced | ❌ Negative | @negative |
| 22 | Quantity = -1 – minimum enforced | ❌ Negative | @negative |

### 💳 Checkout Flow
| # | Test Case | Type | Tag |
|---|-----------|------|-----|
| 23 | Product → Cart → Checkout complete | ✅ Positive | @smoke |
| 24 | Address confirmation at checkout | ✅ Positive | @positive |
| 25 | Payment submitted → order placed | ✅ Positive | @smoke |
| 26 | Checkout without login – login prompt | ❌ Negative | @negative |
| 27 | Payment with empty fields | ❌ Negative | @negative |
| 28 | Payment with invalid card details | ❌ Negative | @negative |
| 29 | Empty cart → checkout blocked | ❌ Negative | @negative |

### 📩 Contact Form
| # | Test Case | Type | Tag |
|---|-----------|------|-----|
| 30 | Valid form submission (name, email, msg) | ✅ Positive | @smoke |
| 31 | File upload success | ✅ Positive | @positive |
| 32 | Empty form submission | ❌ Negative | @negative |
| 33 | Invalid email format | ❌ Negative | @negative |
| 34 | Large message with special characters | ❌ Negative | @negative |

### 🔌 API Tests (Karate)
| # | Endpoint | Test Case | Type |
|---|----------|-----------|------|
| 35 | GET /productsList | Returns 200 + product array | ✅ Positive |
| 36 | POST /searchProduct | Search "top" returns results | ✅ Positive |
| 37 | POST /searchProduct | Search "jeans" returns results | ✅ Positive |
| 38 | GET /brandsList | Returns brands array | ✅ Positive |
| 39 | POST /verifyLogin | Valid credentials – User exists! | ✅ Positive |
| 40 | POST /createAccount | New user created (201) | ✅ Positive |
| 41 | GET /getUserDetailByEmail | Returns user object | ✅ Positive |
| 42 | PUT /updateAccount | User updated! | ✅ Positive |
| 43 | POST /productsList | Method not allowed (405) | ❌ Negative |
| 44 | PUT /brandsList | Method not allowed (405) | ❌ Negative |
| 45 | POST /searchProduct | Empty keyword → 400 | ❌ Negative |
| 46 | POST /verifyLogin | Wrong credentials → 404 | ❌ Negative |
| 47 | GET /verifyLogin | Method not allowed → 405 | ❌ Negative |
| 48 | POST /createAccount | Existing email → 400 | ❌ Negative |
| 49 | GET /getUserDetailByEmail | Non-existent email → 404 | ❌ Negative |
| 50 | DELETE /deleteAccount | Account not found → 404 | ❌ Negative |
| 51 | POST /searchProduct | SQL injection – no 500 | ❌ Negative |

---

## ▶️ How to Run

### Prerequisites
- Java 21+
- Maven 3.8+
- Firefox (default) or Chrome/Edge browser

### Run all tests
```bash
mvn test
```

### Run by tag
```bash
# Smoke tests only
mvn test -Dcucumber.filter.tags="@smoke"

# All positive tests
mvn test -Dcucumber.filter.tags="@positive"

# All negative tests
mvn test -Dcucumber.filter.tags="@negative"

# End-to-end only
mvn test -Dcucumber.filter.tags="@e2e"

# By module
mvn test -Dcucumber.filter.tags="@user"
mvn test -Dcucumber.filter.tags="@product"
mvn test -Dcucumber.filter.tags="@cart"
mvn test -Dcucumber.filter.tags="@checkout"
mvn test -Dcucumber.filter.tags="@contact"
```

### Run specific runner
```bash
# Smoke runner
mvn test -Dtest=SmokeTestRunner

# Negative runner
mvn test -Dtest=NegativeTestRunner

# API (Karate) runner
mvn test -Dtest=KarateApiRunner

# E2E runner
mvn test -Dtest=TestRunner -Dcucumber.filter.tags="@e2e"
```

### Switch browser (edit Hooks.java)
```java
Keyword.openbrowser("chrome");   // Chrome
Keyword.openbrowser("firefox");  // Firefox (default)
Keyword.openbrowser("edge");     // Edge
```

---

## 📊 Reports

| Report | Path |
|--------|------|
| Cucumber HTML | `target/cucumber-report.html` |
| Cucumber JSON | `target/cucumber.json` |
| Allure Raw Data | `allure-results/` |
| Allure HTML | Run `allure serve allure-results` |
| Karate HTML | `target/karate-reports/` |

### Generate Allure Report
```bash
mvn test
allure serve allure-results
```

---

## 🏷️ Tag Reference

| Tag | Description |
|-----|-------------|
| `@smoke` | Critical path – run in every build |
| `@positive` | Valid/happy path scenarios |
| `@negative` | Invalid input / error scenarios |
| `@e2e` | Full end-to-end journey |
| `@user` | User module (login/register/logout) |
| `@product` | Product module |
| `@cart` | Cart module |
| `@checkout` | Checkout & payment module |
| `@contact` | Contact form module |
| `@api` | Karate API tests |
| `@user_api` | User-specific API tests |
| `@product_api` | Product-specific API tests |
| `@order_api` | Order/Cart API tests |
| `@registration` | Registration-specific tests |
| `@login` | Login-specific tests |
| `@logout` | Logout-specific tests |
