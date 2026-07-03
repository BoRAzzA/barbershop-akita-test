package com.oldboy.barbershop.hooks;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import com.oldboy.barbershop.config.TestConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;
import org.aeonbits.owner.ConfigFactory;

import java.io.ByteArrayInputStream;

public class Hooks {

    private final TestConfig config = ConfigFactory.create(TestConfig.class);

    @Before
    public void setUp() {
        Configuration.baseUrl = config.baseUrl();
        Configuration.timeout = config.timeoutSeconds() * 1000L;
        Configuration.browser = config.browserName();
        Configuration.headless = config.headlessMode();
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = false;
        Configuration.screenshots = true;
        Configuration.savePageSource = false;

        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(false)
        );
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotName = scenario.getName().replaceAll("\\s+", "_");
            byte[] screenshot = Selenide.screenshotAsBytes();
            Allure.addAttachment(
                    "Скриншот: " + scenario.getName(),
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    "png"
            );
        }
        Selenide.closeWebDriver();
    }
}
