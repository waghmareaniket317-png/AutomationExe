package com.skillio.runner;

import com.intuit.karate.junit5.Karate;

/**
 * ============================================================
 * Karate API Test Runner
 * Runs all .feature files inside src/test/java/com/skillio/karate/
 *
 * To run only specific tags:
 *   mvn test -Dkarate.options="--tags @positive"
 *   mvn test -Dkarate.options="--tags @negative"
 *   mvn test -Dkarate.options="--tags @user_api"
 *   mvn test -Dkarate.options="--tags @product_api"
 *   mvn test -Dkarate.options="--tags @order_api"
 * ============================================================
 */
public class KarateApiRunner {

    @Karate.Test
    Karate testAll() {
        return Karate.run("classpath:karate/api").relativeTo(getClass());
    }
}