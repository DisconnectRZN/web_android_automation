package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.SearchPage;

public class SearchSteps {
    SearchPage page;

    @When("^Кликнуть кнопку 'В корзину' у результата$")
    public void clickPutInBasket() {
        page.clickPutInBasket();
    }

    @When("^Очистить поле поиска$")
    public void clearInputSearch() {
        page.clearInputSearch();
    }

    @Then("^Проверить отображение строки поиска$")
    public void checkSearchInput() {
        page.clickLensToOpenSearch();
        page.checkSearchInput();
        page.closeAttentionPopUp(20);
        page.closeWidgetOffer();
    }

    @When("^Ввести в поле поиска '(.*)'$")
    public void sendValue(String value) {
        page.sendValue(value);
    }

    @When("^Ввести в поле поиска '(.*)' и показать результаты$")
    public void searchValue(String value) {
        page.searchValue(value);
        page.closeWidgetOffer();
    }

    @Then("^Проверить отображение быстрого поиска$")
    public void checkFastSearch() {
        page.checkFastSearch();
    }

    @Then("^Проверить отображение заголовка 'Найдено'$")
    public void checkResultText() {
        page.checkResultText();
    }

    @When("^Проверить и кликнуть на кнопку '(.*)' если она не выбрана$")
    public void checkSearchPageButton(String name) {
        page.checkSearchPageButton(name);
    }

    @Then("^Проверить наличие всех элементов в блоках результатов анализов$")
    public void checkResultsSearchPage() {
        page.checkResultsSearchPage();
    }

    @Then("^Проверить наличие нужного результата по запросу '(.*)' в анализах$")
    public void checkResultAfterSearchPage(String text) {
        page.checkResultAfterSearchPage(text);
    }

    @Then("^Проверить наличие нужного результата по запросу '(.*)' в услугах$")
    public void checkResultService(String text) {
        page.checkResultService(text);
    }

    @Then("^Проверить отображение блока оценки результатов поиска$")
    public void checkRateSearchResult() {
        page.checkRateSearchResult();
    }

    @Then("^Проверить добавление продукта в корзину$")
    public void checkAddBasket() {
        page.checkAddBasket();
    }

    @Then("^Проверить отображение поп-апа одной из услуг$")
    public void checkResultServicePopUp() {
        page.checkResultServicePopUp();
    }

    @Then("^Проверить наличие всех элементов в блоках результатов врачей$")
    public void checkResultsSearchPageDoctors() {
        page.checkResultsSearchPageDoctors();
    }

    @Then("^Проверить наличие нужного результата по запросу '(.*)' во врачах$")
    public void checkResultDoctors(String text) {
        page.checkResultDoctors(text);
    }

    @Then("^Проверить отображение поп-апа одного из врачей$")
    public void checkResultDoctorPopUp() {
        page.checkResultDoctorPopUp();
    }

    @Then("^Проверить наличие всех элементов в блоках результатов новостей$")
    public void checkResultsSearchPageNews() {
        page.checkResultsSearchPageNews();
    }

    @Then("^Проверить наличие нужного результата по запросу '(.*)' в новостях$")
    public void checkResultNews(String text) {
        page.checkResultNews(text);
    }

    @Then("^Проверить наличие всех элементов в блоках результатов адресов$")
    public void checkResultsSearchPageAddresses() {
        page.checkResultsSearchPageAddresses();
    }

    @Then("^Проверить наличие нужного результата по запросу '(.*)' в адресах$")
    public void checkResultAddresses(String text) {
        page.checkResultAddresses(text);
    }

    @When("^Кликнуть на лупу чтобы открыть поле поиска$")
    public void clickLensToOpenSearch() {
        page.clickLensToOpenSearch();
    }
}
