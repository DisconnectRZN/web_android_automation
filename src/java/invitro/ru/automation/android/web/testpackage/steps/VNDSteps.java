package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.VNDPage;

public class VNDSteps {

    VNDPage page;

    @Then("^Проверить кнопки 'Заказать звонок'$")
    public void checkRequestCall() {
        page.checkRequestCall();
    }


    @Then("^Проверить блок 'Дополнительные возможности'$")
    public void checkBlockAdditionalPossibilities() {
        page.checkBlockAdditionalPossibilities();
    }

    @Then("^Проверить блок 'Как получить результат анализов'$")
    public void checkBlockAnalyzes() {
        page.checkBlockAnalyzes();
    }

    @Then("^Проверить блок 'Стоимость выезда'$")
    public void checkBlockCost() {
        page.checkBlockCost();
    }

    @When("^Выбрать город (.*)$")
    public void clickPickCity(String city) {
        page.clickPickCity(city);
    }

    @Then("^Проверить блок 'Преимущества'$")
    public void checkAdvantages() {
        page.checkAdvantages();
    }

    @Then("^Проверить блок 'Стоимость выезда' с вариантами$")
    public void checkCostOfDeparture() {
        page.checkCostOfDeparture();
    }

    @Then("^Проверить блок 'Графики оказания услуг'$")
    public void checkScheduleOfServices() {
        page.checkScheduleOfServices();
    }

    @When("^Открыть пункт (.*)$")
    public void clickInspectionDriversLink(String item) {
        page.clickInspectionDriversLink(item);
    }

    @Then("^Проверить видимость баннера$")
    public void checkBannerVisible() {
        page.checkBannerVisible();
    }

    @Then("^Проверить отображение текста и формы под баннером$")
    public void checkBlockUnderBanner() {
        page.checkBlockUnderBanner();
    }

    @Then("^Проверить блок 'Услуги на дому'$")
    public void checkBlockAnalyzesHome() {
        page.checkBlockAnalyzesHome();
    }

    @Then("^Проверить блок 'Где провести осмотр'$")
    public void checkBlockInspection() {
        page.checkBlockInspection();
    }

    @Then("^Проверить блок 'Оформите заявку'$")
    public void checkListSteps() {
        page.checkListSteps();
    }

    @Then("^Проверить блок 'Нужна консультация'$")
    public void checkNeedConsultBlock() {
        page.checkNeedConsultBlock();
    }
}
