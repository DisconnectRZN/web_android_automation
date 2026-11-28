package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.AnalyzesAndPricesPage;

import org.assertj.core.api.Assertions;
import java.util.List;


public class AnalyzesAndPricesSteps {
    AnalyzesAndPricesPage page;

    @Then("^Проверить наличие блока с текстом 'Стоимость анализов указана без учета взятия биоматериала'$")
    public void checkVisibleCostText() {
        page.checkVisibleCostText();
    }

    @Then("^Проверить кнопку Показать еще$")
    public void checkVisibleLoadMoreButton() {
        page.checkVisibleLoadMoreButton();
    }

    @When("^Открытие рандомного анализа на проверку$")
    public void openRandomAnalyze() {
        page.openRandomAnalyze();
    }

    @Then("^Проверить отображение Информационного блока$")
    public void checkInfoBlockVisible() {
        page.checkInfoBlockVisible();
    }

    @Then("^Проверить отображение блока со вкладками$")
    public void checkBlockWithTabsVisible() {
        page.checkBlockWithTabsVisible();
    }

    @Then("^Добавление анализа в корзину и проверка правильности отображения цены и прайса в корзине$")
    public void checkAddingAnalysisIntoBasket() {
        page.checkAddingAnalysisIntoBasket();
    }

    @Then("^Удаление анализов в корзине$")
    public void removeAnalysisInBasket() {
        page.removeAnalysisInBasket();
    }

    @Then("^Проверить отображение блока со списком анализов$")
    public void checkAnalyzesBlock() {
        page.checkAnalyzesBlock();
    }

    @Then("^Проверить что меню карточки заказа содержит$")
    public void checkAnalyzesMenuItems(List<String> menuItems) {
        List<String> menuItemsFromPage = page.getAnalyzesMenuItems();
        Assertions.assertThat(menuItemsFromPage)
                .as("Меню анализа содержит элементы отличные от списка поиска")
                .containsExactlyElementsOf(menuItems);
    }

    @When("^Кликнуть на пункт (.*) в меню анализа$")
    public void clickOnAnalyzesMenu(String menuName) {
        page.clickOnAnalyzesMenu(menuName);
    }

    @When("^Рандомно выбрать анализ$")
    public void selectRandomAnalyse() {
        page.selectRandomAnalyse();
    }

    @Then("^Проверить что в анализе отображается кнопка (.*)$")
    public void checkVisibleAddAnalyseToBasket(String buttonText) {
        page.checkVisibleAddAnalyseToBasket(buttonText);
    }

    @When("^Кликнуть на кнопку добавления в корзину$")
    public void clickAddAnalyseToBasket() {
        page.clickAddAnalyseToBasket();
    }

    @Then("^Проверить что открылась корзина$")
    public void checkBasketOpened() {
        page.checkBasketOpened();
    }
}
