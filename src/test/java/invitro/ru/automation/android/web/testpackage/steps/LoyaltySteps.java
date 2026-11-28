package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import invitro.ru.automation.android.web.testpackage.pages.LoyaltyPage;

public class LoyaltySteps {

    LoyaltyPage page;

    @Then("^Проверить блок с баннером и заголовком страницы Программа «Здоровый кэшбэк»$")
    public void checkHealthyCashbackBlock() {
        page.checkHealthyCashbackBlock();
    }

    @Then("^Проверить отображение блока 'Здоровый кэшбэк: просто и выгодно'$")
    public void checkSimpleAndProfitableBlock() {
        page.checkSimpleAndProfitableBlock();
    }

    @Then("^Проверить отображение блока 'Как пользоваться программой'$")
    public void checkHowUseProgramBlock() {
        page.checkHowUseProgramBlock();
    }

    @Then("^Проверить отображение блока 'Новым клиентам Инвитро'$")
    public void checkNewClientBlock() {
        page.checkNewClientBlock();
    }

    @Then("^Проверить отображение блока 'Кто ранее пользовался'$")
    public void checkWhoUsedBeforeBlock() {
        page.checkWhoUsedBeforeBlock();
    }

    @Then("^Проверить отображение блока 'Где потратить бонусные рубли'$")
    public void checkSpendBonusRublesBlock() {
        page.checkSpendBonusRublesBlock();
    }

    @Then("^Проверить отображение блока 'Как увеличить кэшбэк'$")
    public void checkHowIncreaseCashback() {
        page.checkHowIncreaseCashback();
    }

    @Then("^Проверить блок 'Условия программы кэшбэка'$")
    public void checkTermsBlock() {
        page.checkTermsBlock();
    }

    @Then("^Проверить блок 'Условия программы кэшбэка по пакету'$")
    public void checkTermsPocket() {
        page.checkTermsPocket();
    }

    @Then("^Проверить блок 'Социальный кэшбэк'$")
    public void checkSocialBlock() {
        page.checkSocialBlock();
    }

    @Then("^Проверить отображение блока 'Правила программы'$")
    public void checkProgramRulesBlock() {
        page.checkProgramRulesBlock();
    }
}