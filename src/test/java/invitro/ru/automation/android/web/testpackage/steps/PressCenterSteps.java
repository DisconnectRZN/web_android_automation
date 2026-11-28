package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.PressCenterPage;


public class PressCenterSteps {

    PressCenterPage page;

    @Then("^Проверить отображение блока 'Контакты'$")
    public void visibleNewsContactsBlock() {
        page.visibleNewsContactsBlock();
    }

    @When("^Кликнуть на (\\d{4}) год$")
    public void clickArchiveNewsYear(String year) {
        page.clickArchiveNewsYear(year);
    }

    @When("^Выбрать случайный год из доступных$")
    public void selectRndYear() {
        page.randomClickOnYears();
    }

    @Then("^Проверить правильность открытия выбранного года$")
    public void checkYear() {
        page.checkYear();
    }

    @Then("^Проверить наличие всех блоков на детальной странице статьи$")
    public void checkDetailPage() {
        page.checkDetailPage();
    }

    @When("^Кликнуть случайную статью$")
    public void clickRndNews() {
        page.clickRndNews();
    }

    @Then("^Проверить заголовок блока 'Новости'$")
    public void checkNews() {
        page.checkNews();
    }

    @Then("^Проверить кнопку 'Все новости' в слайдере новостей$")
    public void checkButtonsAllNews() {
        page.checkButtonsAllNews();
    }

    @Then("^Проверить стрелку 'Следующая' в слайдере новостей$")
    public void checkNextArrow() {
        page.checkNextArrow();
    }

    @Then("^Проверить стрелку 'Предыдущая' в слайдере новостей$")
    public void checkPrevArrow() {
        page.checkPrevArrow();
    }

    @Then("^Проверить отображение всех статей на выбранной странице$")
    public void visiblePressCenterBlock() {
        page.visiblePressCenterBlock();
    }

    @Then("^Проверить переход на страницу (.*) списка$")
    public void clickPressCenterPage(String number) {
        page.clickPressCenterPage(number);
    }

    @Then("^Проверить отображение меню на странице 'Фото и Видео'$")
    public void checkPhotoAndVideoAllBlocks() {
        page.checkPhotoAndVideoMenu();
    }

    @When("^Кликнуть (.*) в меню$")
    public void clickItemLeftMenuButton(String item) {
        page.clickPhotoLeftMenuButton(item);
    }

    @When("^Кликнуть (.*) в меню, раздела (.*)$")
    public void clickYearItemLeftMenuButton(String year, String item) {
        page.clickPhoto2018LeftMenuButton(year, item);
    }

    @Then("^Проверить отображение блоков на странице 'Фото и Видео'$")
    public void checkAllBlockOnPage() {
        page.checkAllBlockOnPage();
    }
}
