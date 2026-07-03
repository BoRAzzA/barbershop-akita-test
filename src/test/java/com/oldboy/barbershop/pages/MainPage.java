package com.oldboy.barbershop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {

    @FindBy(xpath = "//title")
    private SelenideElement pageTitle;

    private final SelenideElement headerLogo = $x("//a[contains(@class, 'logo') or contains(text(), 'OldBoy')]");
    private final SelenideElement appStoreButton = $x("//a[contains(@href, 'apps.apple.com')]");
    private final SelenideElement googlePlayButton = $x("//a[contains(@href, 'play.google.com')]");
    private final SelenideElement servicesSection = $x("//section[contains(@class, 'services') or contains(h2, 'Услуги')]");
    private final SelenideElement cosmeticsSection = $x("//section[contains(@class, 'cosmetics')]");
    private final SelenideElement franchiseSection = $x("//section[contains(@class, 'franchising')]");
    private final SelenideElement mapSection = $x("//section[contains(@class, 'map')]");

    private final ElementsCollection serviceLinks = $x("//section[contains(@class, 'services')]//a | //a[contains(@href, '/services/')]");

    public void openPage() {
        open("/");
    }

    public void openPage(String url) {
        open(url);
    }

    public boolean isHeaderDisplayed() {
        return headerLogo.shouldBe(visible).isDisplayed();
    }

    public String getPageTitle() {
        return $x("//title").getAttribute("textContent");
    }

    public boolean isAppStoreLinkPresent() {
        return appStoreButton.shouldBe(visible).isDisplayed();
    }

    public boolean isGooglePlayLinkPresent() {
        return googlePlayButton.shouldBe(visible).isDisplayed();
    }

    public boolean isServicesSectionDisplayed() {
        return servicesSection.shouldBe(visible).isDisplayed();
    }

    public boolean isCosmeticsSectionDisplayed() {
        return cosmeticsSection.shouldBe(visible).isDisplayed();
    }

    public boolean isFranchiseSectionDisplayed() {
        return franchiseSection.shouldBe(visible).isDisplayed();
    }

    public boolean isMapSectionDisplayed() {
        return mapSection.shouldBe(visible).isDisplayed();
    }

    public int getServiceLinksCount() {
        return serviceLinks.size();
    }

    public void clickServiceLink(String serviceName) {
        $x("//a[contains(text(), '" + serviceName + "')]").shouldBe(visible).click();
    }

    public String getCurrentUrl() {
        return com.codeborne.selenide.WebDriverRunner.url();
    }

    public boolean isPageContainsText(String text) {
        return com.codeborne.selenide.$("body").getText().contains(text);
    }
}
