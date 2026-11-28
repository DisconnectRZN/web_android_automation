package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.LibraryPage;

public class LibrarySteps {
    LibraryPage page;

    @Then("^Проверка наличия баннера Библиотеки$")
    public void checkBanner() {
        page.checkBanner();
    }

    @Then("^Проверить блоки рекомендованных статей$")
    public void checkBlocksRecommendedArticles() {
        page.checkBlocksRecommendedArticles();
    }

    @Then("^Проверить блок заголовка статей$")
    public void checkHeaderArticles() {
        page.checkHeaderArticles();
    }

    @Then("^Проверить список статей$")
    public void checkListArticles() {
        page.checkListArticles();
    }

    @Then("^Прокликать и проверить все пункты левого меню библиотеки пациента$")
    public void clickAndCheckAllItemsPageMenu() {
        page.clickAndCheckAllItemsPageMenu();
    }

    @When("^Прокликать все разделы и проверить случайные буквы алфавитного рубрикатора$")
    public void clickAllMenuItemsAndCheckRndLetters() {
        page.clickAllMenuItemsAndCheckRndLetters();
    }

    @Then("^Проверить случайные буквы алфавитного рубрикатора специализаций и статей$")
    public void clickAllMenuItemsAndCheckRndLettersDoctor() {
        page.clickAndCheckAllItemsPageMenuDoctor();
    }

    @Then("^Открыть рандомную статью и проверить наличие текста$")
    public void openRndArticleAndCheckText() {
        page.openRndArticleAndCheckText();
    }

    @Then("^Проверить новости библиотеки$")
    public void checkLibraryNews() {
        page.checkLibraryNews();
    }

    @Then("^Проверить наличие блока Поделиться в соцсетях$")
    public void checkShareInSocials() {
        page.checkShareInSocials();
    }

    @Then("^Нажать Да в блоке подтверждения врача$")
    public void clickYesInConfirmationDoctor() {
        page.clickYesInConfirmationDoctor();
    }

    @Then("^Нажать Нет в блоке подтверждения врача$")
    public void clickNoInConfirmationDoctor() {
        page.clickNoInConfirmationDoctor();
    }
}
