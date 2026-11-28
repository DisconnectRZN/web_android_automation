package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.MedOfficesPage;

import java.util.List;

public class MedOfficesSteps {

    MedOfficesPage page;

    @When("^Нажать на кнопку 'Список/Карта'$")
    public void clickButtonList() {
        page.clickButtonList();
    }

    @Then("^Проверить отображение кнопок 'Список/Карта'$")
    public void checkButtonsListMap() {
        page.visibleButtonsListMap();
    }

    @Then("^Проверить отображение заголовка на странице$")
    public void checkHeadingName() {
        page.visibleHeadingName();
    }

    @Then("^Проверить наличие поисковой строки адреса или метро$")
    public void checkSearchBar() {
        page.visibleSearchBar();
    }

    @Then("^Проверить отображение иконки 'Лупа' в поисковой строке$")
    public void checkSearchBarIcon() {
        page.visibleSearchBarIcon();
    }

    @Then("^Проверить заголовок 'Города Московской области'$")
    public void checkHeadingRegionCities() {
        page.visibleHeadingRegionCities();
    }

    @Then("^Проверить блок с городами 'Города Московской области'$")
    public void checkBlockRegionCities() {
        page.visibleBlockRegionCities();
    }

    @Then("^Проверить блок 'SEO'$")
    public void checkBlockSEO() {
        page.checkBlockSEO();
    }

    @When("^Ввести в поисковое поле раздела 'Адреса' (.*)$")
    public void enterSearchMO(String value) {
        page.enterSearchMO(value);
    }

    @When("^Очистить поле поиска раздела 'Адреса'$")
    public void clearSearchMO() {
        page.clearSearchMO();
    }

    @Then("^Проверить что в результатах поиска присутствуют только значения (.*)$")
    public void checkSearchResult(String value) {
        page.checkSearchResult(value);
    }

    @Then("^Проверить что в результатах поиска на странице 'Карта' присутствуют только значения (.*)$")
    public void checkSearchResultMap(String value) {
        page.checkSearchResultMap(value);
    }

    @Then("^Проверить отображение заголовка 'Результаты поиска' на странице 'Список'$")
    public void checkHeadingSearchResultList() {
        page.visibleHeadingSearchResultList();
    }

    @Then("^Проверить отображение заголовка 'Результаты поиска' на странице 'Карта'$")
    public void checkHeadingSearchResultMap() {
        page.visibleHeadingSearchResultMap();
    }

    @Then("^Проверить что отображаются все карточки МО$")
    public void checkAllVisibleMOCards() {
        page.checkAllVisibleMOCards();
    }

    @When("^Выбрать МО (.*)$")
    public void clickDetailMOPage(String value) {
        page.clickDetailMOPage(value);
    }

    @Then("^Проверить блок 'Важное объявление'$")
    public void checkPageImportantAnnouncement() {
        page.visiblePageImportantAnnouncement();
    }

    @Then("^Проверить блок 'Контактная информация'$")
    public void checkPageContactInformation() {
        page.visiblePageContactInformation();
    }

    @Then("^Проверить блок с кнопками$")
    public void checkPageHigherButtons(List<String> higherButtonsList) {
        page.visiblePageHigherButtons(higherButtonsList);
    }

    @Then("^Проверить блок 'Список услуг'$")
    public void checkPageListOfServices() {
        page.visiblePageListOfServices();
    }

    @Then("^Проверить блок 'Выезд на дом'$")
    public void checkPageHomeVisit() {
        page.visiblePageHomeVisit();
    }

    @Then("^Проверить блок 'Расписание оказания услуг медофиса'$")
    public void checkPageWorkTime() {
        page.visiblePageWorkTime();
    }

    @Then("^Проверить блок 'Как добраться'$")
    public void checkPageFindUs() {
        page.visiblePageFindUs();
    }

    @Then("^Проверить блок 'Фотографии офиса'$")
    public void checkPicturesOfOffice() {
        page.visiblePicturesOfOffice();
    }

    @Then("^Проверить блок 'Объявления офиса'$")
    public void checkPageAnnouncementBox() {
        page.visiblePageAnnouncementBox();
    }

    @Then("^Проверить блок 'Специалисты'$")
    public void checkPageSpecialists() {
        page.visiblePageSpecialists();
    }

    @Then("^Проверить блок 'Текущие акции'$")
    public void checkPagePromotions() {
        page.visiblePagePromotions();
    }

    @Then("^Проверить блок с кнопками внизу страницы$")
    public void checkPagePrepare() {
        page.visiblePagePrepare();
    }

    @Then("^Проверить блок 'SEO' на детальной странице адреса$")
    public void checkPageSeoText() {
        page.visiblePageSeoText();
    }

    @Then("^Проверить что карта отображается$")
    public void checkMap() {
        page.checkMap();
    }
}