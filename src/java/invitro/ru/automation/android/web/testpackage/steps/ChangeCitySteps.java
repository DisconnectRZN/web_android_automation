package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.ChangeCityPage;
import org.assertj.core.api.Assertions;

import java.util.List;

public class ChangeCitySteps {

    ChangeCityPage page;

    @When("^Нажать на кнопку смены города 'Ваш город'$")
    public void ClickCityAppStep() {
        page.pressChangeCity();
    }


    @Then("^Проверить текст в апплете$")
    public void checkYouAreInTheCity() {
        page.checkYouAreInTheCity();
    }

    @When("^Нажать на кнопку 'Да, верно'$")
    public void checkButtonYes() {
        page.checkButtonYes();
    }

    @When("^Нажать на кнопку 'Выбрать другой'$")
    public void clickButtonChangeCity() {
        page.clickButtonChangeCity();
    }

    @Then("^Проверить отображение кнопки закрытия поп-апа 'Выбор города'$")
    public void checkCloseButton() {
        page.checkCloseButton();
    }

    @Then("^Проверить отображение поисковой строки$")
    public void checkSearchInput() {
        page.checkSearchInput();
    }

    @Then("^Проверить отображение кнопки 'Страны'$")
    public void checkCountiesButton() {
        page.checkCountiesButton();
    }

    @Then("^Проверить отображение и содержимое кнопки 'Крупные города'$")
    public void checkLargeCitiesButton() {
        page.checkBigCities();
    }

    @Then("^Проверить отображение алфавита для выбора города$")
    public void checkAlphabet() {
        page.checkAlphabet();
    }

    @Then("^Проверить отображение списка городов$")
    public void checkCitiesList(List<String> cities) {
        Assertions.assertThat(page.getActiveCities())
                .as("Список городов отличается")
                .containsExactlyInAnyOrderElementsOf(cities);
    }

    @Then("^Проверить отображение списка стран$")
    public void checkCountryList(List<String> countries) {
        Assertions.assertThat(page.getActiveCountries())
                .as("Список городов отличается")
                .containsExactlyInAnyOrderElementsOf(countries);
    }

    @When("^Нажать на кнопку 'Страны'$")
    public void clickCountriesButton() {
        page.clickCountriesButton();
    }

    @When("^Выбрать страну (.*)$")
    public void changeCountry(String country) {
        page.changeCountry(country);
    }

    @When("^Ввести в поисковое поле город (.*)$")
    public void inputCity(String city) {
        page.inputCity(city);
    }

    @When("^Выбрать найденный город (.*)$")
    public void clickFoundCity(String city) {
        page.clickFoundCity(city);
    }


    @When("^Выбрать из крупных городов город (.*)$")
    public void selectLargeCity(String city) {
        page.selectLargeCity(city);
    }

    @When("^Нажать на букву ([а-яА-Я]{1}) в списке городов$")
    public void clickOnCharInCities(String cityChar) {
        page.clickOnChar(cityChar);
    }

    @Then("^Проверить что город на странице (.*)$")
    public void checkCity(String city) {
        page.checkCity(city);
    }

    @Then("^Проверить что региональный город на странице (.*)$")
    public void checkRegionalCity(String city) {
        page.checkRegionalCity(city);
    }

}
