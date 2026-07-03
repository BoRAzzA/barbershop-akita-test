package com.oldboy.barbershop.steps;

import com.oldboy.barbershop.config.TestConfig;
import com.oldboy.barbershop.pages.MainPage;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import org.aeonbits.owner.ConfigFactory;

import static com.codeborne.selenide.Selenide.$;
import static org.assertj.core.api.Assertions.assertThat;

public class MainPageSteps {

    private final TestConfig config = ConfigFactory.create(TestConfig.class);
    private final MainPage mainPage = new MainPage();

    @Дано("пользователь открывает сайт oldboybarbershop.com")
    public void userOpensMainPage() {
        mainPage.openPage(config.baseUrl());
    }

    @Дано("пользователь открывает сайт {string}")
    public void userOpensUrl(String url) {
        mainPage.openPage(url);
    }

    @Тогда("заголовок страницы содержит {string}")
    public void pageTitleContains(String expectedTitle) {
        String actualTitle = mainPage.getPageTitle();
        assertThat(actualTitle)
                .as("Заголовок страницы должен содержать: %s", expectedTitle)
                .contains(expectedTitle);
    }

    @Тогда("логотип OldBoy отображается на странице")
    public void headerIsDisplayed() {
        assertThat(mainPage.isHeaderDisplayed())
                .as("Логотип OldBoy должен отображаться на странице")
                .isTrue();
    }

    @Тогда("секция услуг отображается на странице")
    public void servicesSectionIsDisplayed() {
        assertThat(mainPage.isServicesSectionDisplayed())
                .as("Секция услуг должна отображаться на главной странице")
                .isTrue();
    }

    @Тогда("ссылка на мобильное приложение в App Store присутствует")
    public void appStoreLinkIsPresent() {
        assertThat(mainPage.isAppStoreLinkPresent())
                .as("Ссылка на App Store должна присутствовать")
                .isTrue();
    }

    @Тогда("ссылка на мобильное приложение в Google Play присутствует")
    public void googlePlayLinkIsPresent() {
        assertThat(mainPage.isGooglePlayLinkPresent())
                .as("Ссылка на Google Play должна присутствовать")
                .isTrue();
    }

    @Тогда("секция косметики отображается на странице")
    public void cosmeticsSectionIsDisplayed() {
        assertThat(mainPage.isCosmeticsSectionDisplayed())
                .as("Секция косметики должна отображаться")
                .isTrue();
    }

    @Тогда("секция франшизы отображается на странице")
    public void franchiseSectionIsDisplayed() {
        assertThat(mainPage.isFranchiseSectionDisplayed())
                .as("Секция франшизы должна отображаться")
                .isTrue();
    }

    @Тогда("количество ссылок на услуги больше {int}")
    public void serviceLinksCountIsGreaterThan(int expectedCount) {
        assertThat(mainPage.getServiceLinksCount())
                .as("Количество ссылок на услуги должно быть больше %d", expectedCount)
                .isGreaterThan(expectedCount);
    }

    @Когда("пользователь нажимает на ссылку услуги {string}")
    public void userClicksServiceLink(String serviceName) {
        mainPage.clickServiceLink(serviceName);
    }

    @Тогда("URL страницы содержит {string}")
    public void urlContains(String expectedPart) {
        assertThat(mainPage.getCurrentUrl())
                .as("Текущий URL должен содержать: %s", expectedPart)
                .contains(expectedPart);
    }

    @Тогда("текст {string} присутствует на странице")
    public void textIsPresent(String text) {
        assertThat(mainPage.isPageContainsText(text))
                .as("Текст '%s' должен присутствовать на странице", text)
                .isTrue();
    }

    @Тогда("страница успешно загружена")
    public void pageIsLoaded() {
        assertThat(mainPage.isHeaderDisplayed())
                .as("Страница должна быть успешно загружена (проверка логотипа)")
                .isTrue();
    }
}
