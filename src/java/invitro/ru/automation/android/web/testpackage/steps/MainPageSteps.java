package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.MainPage;
import invitro.ru.automation.core.DevicePool;
import invitro.ru.automation.core.driver.GridAppiumDriver;
import invitro.ru.automation.core.driver.QuitCheckable;
import net.serenitybdd.core.Serenity;
import org.assertj.core.api.Assertions;

import java.util.List;

public class MainPageSteps {

    MainPage mainPage;

    @Before()
    public void getPool(Scenario scenario) {
        DevicePool.getMobileSystemType();
        DevicePool.preparingDevicesPool();
        GridAppiumDriver.scenario = scenario;
        System.out.println("Start scenario " + scenario.getName());
    }

    @After
    public void freeDevice(Scenario scenario) {
        System.out.println("Finish scenario " + scenario.getName());
    }

//    @After
//    public void freeDevice(){
//        QuitCheckable driver = mainPage.quitCheckableDriver();
//        if (!driver.hasQuit()){
//            System.out.println("Драйвер активен. Выключаю драйвер");
//            mainPage.getDriver().quit();
//        }
//    }

    @Given("^Открыть главную страницу сайта$")
    public void openMainPage() {
        mainPage.openMainPage();
    }

    @Given("^Открыть главную страницу сайта не закрывая виджет о выборе города$")
    public void openMainPageDontCloseWidgetCity() {
        mainPage.openMainPageCity();
    }

    @Given("^Открыть главную страницу сайта не закрывая виджет об антителах$")
    public void openMainPageDontCloseWidgetCovid() {
        mainPage.openMainPageDontCloseWidgetCovid();
    }

    @When("^Кликнуть 'Открыть бургер меню'$")
    public void clickOpenMainMenu() {
        mainPage.clickOpenMainMenu();
    }

    @Then("^Проверить отображение кнопки 'Войти'$")
    public void checkHeaderEnterInLK() {
        mainPage.checkHeaderEnterInLK();
    }

    @Then("^Проверить отображение логотипа ИНВИТРО$")
    public void visibleInvitroLogo() {
        mainPage.visibleInvitroLogo();
    }

    @Then("^Проверить отображение блока номеров телефона$")
    public void checkHeaderPhoneBlock() {
        mainPage.checkHeaderPhoneBlock();
    }

    @Then("^Кликнуть 'Закрыть бургер меню'$")
    public void clickCloseBurgerMenu() {
        mainPage.clickCloseBurgerMenu();
    }

    @Then("^Проверить отображение кнопки 'Результаты'$")
    public void checkGetTheTestResults() {
        mainPage.checkGetTheTestResults();
    }

    @Then("^Проверить отображение слайдера с акциями$")
    public void checkSlider() {
        mainPage.checkSlider();
    }

    @Then("^Проверить отображение иконок соцсетей$")
    public void visibleIconFBinFooter() {
        mainPage.visibleIconFBinFooter();
    }

    @Then("^Проверить отображение блока 'Группа компаний ИНВИТРО'$")
    public void checkGroupOfCompaniesBlock() {
        mainPage.checkGroupOfCompaniesBlock();
    }

    @Then("^Проверить отображение блока 'Лицензия компании'$")
    public void checkLicenseBlock() {
        mainPage.checkLicenseBlock();
    }

    @Then("^Проверить отображение способов оплаты$")
    public void visibleWorldIcon() {
        mainPage.visibleWorldIcon();
    }

    @Then("^Проверить отображение иконки ограничения по возрасту$")
    public void visibleAgeIcon() {
        mainPage.visibleAgeIcon();
    }

    @Then("^Проверить что в меню отображаются пункты$")
    public void checkMainMenu(List<String> menuItems) {
        final List<String> mainMenuItems = mainPage.getMainMenuItems();
        Assertions.assertThat(mainMenuItems)
            .as("Главное меню не содержит ожидаемых пунктов")
            .containsExactlyElementsOf(menuItems);
    }

    @Then("^Проверить блок 'Популярные анализы'$")
    public void checkPopularAnalyzes() {
        mainPage.checkPopularAnalyzes();
    }

    @Then("^Переключиться на (.*)$")
    public void chooseSectionPopular(String name) {
        mainPage.chooseSectionPopular(name);
    }

    @Then("^Проверить блок 'Медицинские услуги в Москве'$")
    public void checkMedicalServicesBlock() {
        mainPage.checkMedicalServicesBlock();
    }

    @Then("^Проверить баннеры слайдера$")
    public void checkSlidersBanners() {
        mainPage.checkSlidersBanner();
    }

    @Then("^Проверить блок 'Имеются противопоказания'$")
    public void checkContraindicationsBlock() {
        mainPage.checkContraindicationsBlock();
    }

    @Then("^Проверить блок 'Вопрос дня'$")
    public void questionOfTheDay() {
        mainPage.questionOfTheDay();
    }

    @Then("^Проверить блок 'Дарите здоровье'$")
    public void checkBlockGiveHealth() {
        mainPage.checkBlockSpecialProjects();
    }

    @Then("^Проверить новый блок 'Новости'$")
    public void checkNewBlockNews() {
        mainPage.checkBlockNews();
    }

    @Then("^Проверить блок 'Почему мы'$")
    public void checkBlockWhyWe() {
        mainPage.checkBlockWhyWe();
    }

    @Then("^Проверить новый блок 'О компании''$")
    public void checkNewBlockAboutCompany() {
        mainPage.checkNewBlockAboutCompany();
    }

    @Then("^Проверить отображение блока 'Быстрые ссылки'$")
    public void checkDirectionsCompanyBlock() {
        mainPage.checkFastLinksCompanyBlock();
    }

    @Then("^Проверить иконки внутри блока 'Быстрые ссылки'$")
    public void checkDirectionsCompanyBlockIcons() {
        mainPage.checkDirectionsCompanyBlockIcons();
    }

    @Then("^Проверить отображение блока 'Здоровый кэшбэк'$")
    public void checkHealthyCashbackBlock() {
        mainPage.checkHealthyCashbackBlock();
    }

    @When("^Остановить слайдер баннеров$")
    public void stopSliderBanners() {
        mainPage.stopSliderBanners();
    }

    @Then("^Прокликать все баннеры и проверить что ссылки отрываются$")
    public void clickCurrentBanner() {
        mainPage.clickCurrentBanner();
    }

    @When("^Просвайпать (\\d+) раза вверх$")
    public void swipeNUp(int arg0) {
        for (int i = 0; i < arg0; i++) {
            mainPage.swipeDown();
        }
    }

    @When("^Кликнуть на заголовок$")
    public void clickHeader() {
        mainPage.clickHeader();
    }
}
