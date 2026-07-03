package com.oldboy.barbershop.config;

import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:config/test.properties",
        "system:properties"
})
public interface TestConfig extends Config {

    @Key("base.url")
    @DefaultValue("https://oldboybarbershop.com")
    String baseUrl();

    @Key("timeout.seconds")
    @DefaultValue("10")
    int timeoutSeconds();

    @Key("browser.name")
    @DefaultValue("chrome")
    String browserName();

    @Key("headless.mode")
    @DefaultValue("false")
    boolean headlessMode();

    @Key("allure.results.directory")
    @DefaultValue("build/allure-results")
    String allureResultsDirectory();
}
