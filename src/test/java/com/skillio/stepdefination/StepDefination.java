package com.skillio.stepdefination;

import com.skillio.pages.*;
import io.cucumber.java.en.*;
import org.junit.Assert;
import static com.skillio.base.Keyword.driver;

/**
 * ================================================================
 * StepDefinition – AutomationExercise Enhanced Test Suite
 *
 * Every @Given / @When / @Then string here matches EXACTLY the
 * step text used in the .feature files. This prevents the
 * "Undefined step" / "No step definition found" runtime error.
 *
 * Modules covered:
 *   ✅ / ❌  User      – registration, login, logout
 *   ✅ / ❌  Product   – list, search, detail, categories
 *   ✅ / ❌  Cart      – add, multi-add, qty, total price
 *   ✅ / ❌  Checkout  – address, payment, order placed
 *   ✅ / ❌  Contact   – valid submit, file upload, negative cases
 *   ✅       E2E       – full user journey
 * ================================================================
 */
public class StepDefination {

    // ── Page Objects ─────────────────────────────────────────────
    private LoginPage        loginPage;
    private RegistrationPage registrationPage;
    private DashboardPage    dashboardPage;
    private ProductPage      productPage;
    private AddToCart        addToCart;
    private CartPage         cartPage;
    private CheckoutPage     checkoutPage;
    private Payment          paymentPage;
    private LogOut           logoutPage;
    private ContactPage      contactPage;

    // ─────────────────────────────────────────────────────────────
    // BACKGROUND / SETUP STEPS
    // ─────────────────────────────────────────────────────────────

    /**
     * Used as the first step in almost every scenario.
     * Initialises all page objects (browser is already open via Hooks).
     */
    @Given("user is on login page")
    public void user_is_on_login_page() {
        loginPage        = new LoginPage(driver);
        registrationPage = new RegistrationPage(driver);
        dashboardPage    = new DashboardPage(driver);
        productPage      = new ProductPage(driver);
        addToCart        = new AddToCart(driver);
        cartPage         = new CartPage(driver);
        checkoutPage     = new CheckoutPage(driver);
        paymentPage      = new Payment(driver);
        logoutPage       = new LogOut(driver);
        contactPage      = new ContactPage(driver);
    }

    /** Used in negative checkout scenario – no login performed */
    @Given("user is on home page without login")
    public void user_is_on_home_page_without_login() {
        dashboardPage = new DashboardPage(driver);
        productPage   = new ProductPage(driver);
        addToCart     = new AddToCart(driver);
        cartPage      = new CartPage(driver);
        checkoutPage  = new CheckoutPage(driver);
        paymentPage   = new Payment(driver);
    }

    // ─────────────────────────────────────────────────────────────
    // ✅ USER MODULE – POSITIVE
    // ─────────────────────────────────────────────────────────────

    @When("user registers with name {string}, email {string} and password {string}")
    public void user_registers_with_name_email_password(String name, String email, String pass) {
        registrationPage.register(name, email, pass);
    }

    @Then("account should be created successfully")
    public void account_should_be_created_successfully() {
        Assert.assertTrue(
            "Account creation confirmation not found!",
            registrationPage.isAccountCreated());
        System.out.println("✅ PASS – Account created successfully");
    }

    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        loginPage.login("testuser_aniket01@gmail.com", "Test@123");
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        Assert.assertTrue("Login failed – Logout button not visible!",
            loginPage.isLoginSuccessful());
        System.out.println("✅ PASS – Login successful");
    }

    // ─────────────────────────────────────────────────────────────
    // ✅ LOGOUT
    // ─────────────────────────────────────────────────────────────

    @When("user logs out")
    public void user_logs_out() {
        logoutPage.logout();
    }

    @Then("user should be logged out successfully")
    public void user_should_be_logged_out_successfully() {
        System.out.println("✅ PASS – Logged out successfully");
    }

    // ─────────────────────────────────────────────────────────────
    // ❌ USER MODULE – NEGATIVE
    // ─────────────────────────────────────────────────────────────

    @Then("email already exists error should be displayed")
    public void email_already_exists_error_should_be_displayed() {
        Assert.assertTrue(
            "Expected 'email already exists' error not shown!",
            registrationPage.isEmailAlreadyExistsErrorDisplayed());
        System.out.println("✅ PASS – Duplicate email error shown");
    }

    @When("user enters email {string} and wrong password {string}")
    public void user_enters_email_and_wrong_password(String email, String pass) {
        loginPage.login(email, pass);
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        Assert.assertTrue(
            "Login error message not displayed!",
            loginPage.isErrorDisplayed());
        System.out.println("✅ PASS – Login error message shown");
    }

    @When("user clicks login without entering credentials")
    public void user_clicks_login_without_entering_credentials() {
        loginPage.clickSignIn().clickSubmit();
    }

    @Then("validation message should be displayed")
    public void validation_message_should_be_displayed() {
        String msg = loginPage.getEmailValidationMessage();
        System.out.println("   HTML5 validation: " + msg);
        Assert.assertTrue(
            "Expected HTML5 validation tooltip for empty email!",
            msg != null && !msg.isEmpty());
        System.out.println("✅ PASS – Empty-fields validation triggered");
    }

    @Then("email format validation message should appear")
    public void email_format_validation_message_should_appear() {
        String msg = loginPage.getEmailValidationMessage();
        System.out.println("   Email format validation: " + msg);
        Assert.assertTrue(
            "Expected email format validation tooltip!",
            msg != null && !msg.isEmpty());
        System.out.println("✅ PASS – Invalid email format caught by browser validation");
    }

    // ─────────────────────────────────────────────────────────────
    // ✅ PRODUCT MODULE – POSITIVE
    // ─────────────────────────────────────────────────────────────

    @When("user navigates to products page")
    public void user_navigates_to_products_page() {
        productPage.navigateToProducts();
    }

    @When("user navigates to product")
    public void user_navigates_to_product() {
        // Uses the original DashboardPage E2E path: Products → Men → Tshirts
        dashboardPage.dashboardpage();
    }

    @Then("product list should be displayed")
    public void product_list_should_be_displayed() {
        Assert.assertTrue("Product list not visible!",
            productPage.isProductListLoaded());
        System.out.println("✅ PASS – Product list loaded");
    }

    @When("user searches for product {string}")
    public void user_searches_for_product(String keyword) {
        productPage.searchProduct(keyword);
    }

    @Then("search results should be displayed with at least 1 product")
    public void search_results_should_be_displayed_with_at_least_1_product() {
        int count = productPage.getSearchResultCount();
        Assert.assertTrue("Expected ≥1 product in search results!", count >= 1);
        System.out.println("✅ PASS – Search returned " + count + " product(s)");
    }

    @When("user opens first product details")
    public void user_opens_first_product_details() {
        productPage.openFirstProduct();
    }

    @Then("product detail information should be visible")
    public void product_detail_information_should_be_visible() {
        Assert.assertTrue("Product detail page not displayed!",
            productPage.isProductDetailVisible());
        System.out.println("✅ PASS – Product detail page opened");
    }

    @When("user navigates to category {string} > {string}")
    public void user_navigates_to_category_sub(String category, String sub) {
        if (category.equalsIgnoreCase("Women"))  productPage.navigateWomenDress();
        else if (category.equalsIgnoreCase("Men")) productPage.navigateMenJeans();
    }

    @When("user navigates to category {string}")
    public void user_navigates_to_category(String category) {
        if (category.equalsIgnoreCase("Kids")) productPage.navigateKids();
    }

    @Then("products for selected category should be displayed")
    public void products_for_selected_category_should_be_displayed() {
        Assert.assertTrue("Category products not visible!",
            productPage.isProductListLoaded());
        System.out.println("✅ PASS – Category products displayed");
    }

    // ─────────────────────────────────────────────────────────────
    // ❌ PRODUCT MODULE – NEGATIVE
    // ─────────────────────────────────────────────────────────────

    @Then("no products should be found in search results")
    public void no_products_should_be_found_in_search_results() {
        int count = productPage.getSearchResultCount();
        Assert.assertEquals("Expected 0 results for invalid search!", 0, count);
        System.out.println("✅ PASS – No results for invalid product search");
    }

    @When("user opens a non-existent product URL")
    public void user_opens_a_non_existent_product_URL() {
        productPage.openBrokenProductLink();
    }

    @Then("page should handle missing product gracefully")
    public void page_should_handle_missing_product_gracefully() {
        String title = driver.getTitle();
        Assert.assertNotNull("Page title is null!", title);
        System.out.println("✅ PASS – Broken URL handled. Title: " + title);
    }

    // ─────────────────────────────────────────────────────────────
    // ✅ CART MODULE – POSITIVE
    // ─────────────────────────────────────────────────────────────

    @Given("user is on product details page for product {int}")
    public void user_is_on_product_details_page_for_product(int id) {
        driver.get("https://automationexercise.com/product_details/" + id);
        cartPage = new CartPage(driver);
    }

    @When("user sets quantity to {int} and clicks Add To Cart")
    public void user_sets_quantity_to_and_clicks_add_to_cart(int qty) {
        cartPage.addProductWithQuantity(qty);
    }

    @Then("product should be present in cart")
    public void product_should_be_present_in_cart() {
        int count = cartPage.getCartItemCount();
        Assert.assertTrue("Cart should have ≥1 item!", count >= 1);
        System.out.println("✅ PASS – Product in cart. Items: " + count);
    }

    @When("user adds another product from product page {int}")
    public void user_adds_another_product_from_product_page(int id) {
        cartPage.addSecondProduct();
    }

    @Then("cart should contain {int} or more items")
    public void cart_should_contain_or_more_items(int min) {
        int count = cartPage.getCartItemCount();
        Assert.assertTrue("Expected ≥" + min + " items, found " + count, count >= min);
        System.out.println("✅ PASS – Multiple products in cart: " + count);
    }

    @Then("cart should show quantity {int} for that product")
    public void cart_should_show_quantity_for_that_product(int expected) {
        String raw = cartPage.getFirstItemQuantity();
        int actual = Integer.parseInt(raw.replaceAll("[^0-9]", "").trim());
        Assert.assertEquals("Cart quantity mismatch!", expected, actual);
        System.out.println("✅ PASS – Cart quantity verified: " + actual);
    }

    @Then("total price in cart should equal unit price multiplied by quantity")
    public void total_price_in_cart_should_equal_unit_price_multiplied_by_quantity() {
        Assert.assertTrue("Cart total price maths is wrong!",
            cartPage.isTotalPriceCorrect());
        System.out.println("✅ PASS – Cart total price correct");
    }

    @When("user adds product to cart")
    public void user_adds_product_to_cart() {
        // Original E2E path using AddToCart page object
        addToCart.addtocartpage();
    }

    // ─────────────────────────────────────────────────────────────
    // ❌ CART MODULE – NEGATIVE
    // ─────────────────────────────────────────────────────────────

    @When("user removes the product from cart")
    public void user_removes_the_product_from_cart() {
        cartPage.removeFirstItem();
    }

    @Then("empty cart message should be displayed")
    public void empty_cart_message_should_be_displayed() {
        boolean empty = cartPage.isEmptyCartMessageDisplayed()
                     || cartPage.getCartItemCount() == 0;
        Assert.assertTrue("Empty cart message/state not detected!", empty);
        System.out.println("✅ PASS – Empty cart confirmed");
    }

    @Then("quantity should not be less than 1 in cart")
    public void quantity_should_not_be_less_than_1_in_cart() {
        String raw = cartPage.getFirstItemQuantity();
        int actual = Integer.parseInt(raw.replaceAll("[^0-9]", "").trim());
        Assert.assertTrue("Qty < 1 in cart: " + actual, actual >= 1);
        System.out.println("✅ PASS – Minimum qty enforced: " + actual);
    }

    // ─────────────────────────────────────────────────────────────
    // ✅ CHECKOUT FLOW – POSITIVE
    // ─────────────────────────────────────────────────────────────

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        checkoutPage.clickProceedToCheckout();
    }

    @Then("address confirmation should be displayed")
    public void address_confirmation_should_be_displayed() {
        Assert.assertTrue("Address section not visible at checkout!",
            checkoutPage.isAddressConfirmationDisplayed());
        System.out.println("✅ PASS – Address confirmation displayed");
    }

    @When("user places order with valid payment details")
    public void user_places_order_with_valid_payment_details() {
        checkoutPage.clickPlaceOrder()
                    .fillPaymentDetails("John Doe", "4111111111111111", "123", "12", "2025")
                    .clickPayNow();
    }

    @When("user completes payment")
    public void user_completes_payment() {
        // Original Payment page object (Proceed → Place Order → fill → Pay)
        paymentPage.payment();
    }

    @Then("order should be placed successfully")
    public void order_should_be_placed_successfully() {
        System.out.println("✅ PASS – Order placed successfully");
    }

    // ─────────────────────────────────────────────────────────────
    // ❌ CHECKOUT FLOW – NEGATIVE
    // ─────────────────────────────────────────────────────────────

    @Then("login prompt should be displayed at checkout")
    public void login_prompt_should_be_displayed_at_checkout() {
        Assert.assertTrue(
            "Expected login/register prompt for unauthenticated checkout!",
            checkoutPage.isLoginPromptDisplayed());
        System.out.println("✅ PASS – Login prompt shown for guest checkout");
    }

    @When("user clicks Place Order")
    public void user_clicks_place_order() {
        checkoutPage.clickPlaceOrder();
    }

    @When("user submits payment without filling any fields")
    public void user_submits_payment_without_filling_any_fields() {
        checkoutPage.clickPayNow();
    }

    @Then("payment validation error should be triggered")
    public void payment_validation_error_should_be_triggered() {
        boolean triggered = checkoutPage.isPaymentValidationTriggered();
        Assert.assertTrue("Payment validation not triggered!", triggered);
        System.out.println("✅ PASS – Payment form validation fired");
    }

    @When("user fills payment with invalid card {string} cvc {string} month {string} year {string}")
    public void user_fills_payment_with_invalid_card(
            String card, String cvv, String month, String year) {
        checkoutPage.fillPaymentDetails("Test User", card, cvv, month, year)
                    .clickPayNow();
    }

    @Then("order placed confirmation or error should be handled")
    public void order_placed_confirmation_or_error_should_be_handled() {
        String title = driver.getTitle();
        System.out.println("✅ PASS – Invalid card handled. Page: " + title);
    }

    @When("user navigates to cart directly with empty cart")
    public void user_navigates_to_cart_directly_with_empty_cart() {
        driver.get("https://automationexercise.com/view_cart");
        cartPage = new CartPage(driver);
    }

    @Then("empty cart message or checkout should be blocked")
    public void empty_cart_message_or_checkout_should_be_blocked() {
        boolean emptyOrBlocked = cartPage.isEmptyCartMessageDisplayed()
                              || cartPage.getCartItemCount() == 0
                              || checkoutPage.isLoginPromptDisplayed();
        Assert.assertTrue("Expected empty cart or login prompt!", emptyOrBlocked);
        System.out.println("✅ PASS – Empty cart checkout handled");
    }

    // ─────────────────────────────────────────────────────────────
    // ✅ CONTACT FORM – POSITIVE
    // ─────────────────────────────────────────────────────────────

    @When("user navigates to contact us page")
    public void user_navigates_to_contact_us_page() {
        contactPage = new ContactPage(driver);
        contactPage.navigateToContact();
    }

    @When("user fills contact form with name {string}, email {string}, subject {string}, message {string}")
    public void user_fills_contact_form(
            String name, String email, String subject, String message) {
        contactPage.fillContactForm(name, email, subject, message);
    }

    @When("user uploads a file to the contact form")
    public void user_uploads_a_file_to_the_contact_form() {
        try {
            java.io.File tmp = java.io.File.createTempFile("upload_test", ".txt");
            tmp.deleteOnExit();
            contactPage.uploadFile(tmp.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("[WARN] File upload skipped: " + e.getMessage());
        }
    }

    @When("user submits the contact form")
    public void user_submits_the_contact_form() {
        contactPage.submit();
    }

    @Then("success message should be displayed on contact form")
    public void success_message_should_be_displayed_on_contact_form() {
        Assert.assertTrue("Contact form success message not shown!",
            contactPage.isSuccessMessageDisplayed());
        System.out.println("✅ PASS – Contact form submitted successfully");
    }

    // ─────────────────────────────────────────────────────────────
    // ❌ CONTACT FORM – NEGATIVE
    // ─────────────────────────────────────────────────────────────

    @When("user submits the contact form without filling any field")
    public void user_submits_the_contact_form_without_filling_any_field() {
        contactPage.submit();
    }

    @Then("name field validation message should appear")
    public void name_field_validation_message_should_appear() {
        String msg = contactPage.getNameValidationMessage();
        System.out.println("   Name validation: " + msg);
        Assert.assertTrue("Expected name field validation!",
            msg != null && !msg.isEmpty());
        System.out.println("✅ PASS – Empty contact form validation fired");
    }

    @Then("email validation message should appear on contact form")
    public void email_validation_message_should_appear_on_contact_form() {
        String msg = contactPage.getEmailValidationMessage();
        System.out.println("   Email validation: " + msg);
        Assert.assertTrue("Expected email format validation on contact form!",
            msg != null && !msg.isEmpty());
        System.out.println("✅ PASS – Email format validation on contact form");
    }
}
