package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import invitro.ru.automation.android.web.testpackage.pages.FranchisingPage;

public class FranchisingPageSteps {

    FranchisingPage page;

    @Then("^Проверить отображение блока 'Видео'$")
    public void checkVideo() {
        page.checkVideo();
    }

    @Then("^Проверить отображение блока 'Собственный бизнес с лидером'$")
    public void checkBanner() {
        page.checkBanner();
    }

    @Then("^Проверить отображение блока 'INVITRO – один из самых известных брендов'$")
    public void checkHeaderInvitro() {
        page.checkHeaderInvitro();
    }

    @Then("^Проверить отображение блока '5 шагов к собственному медицинскому офису'$")
    public void checkSteps() {
        page.checkSteps();
    }

    @Then("^Проверить отображение блока 'Требования к инвесторам'$")
    public void checkRequirements() {
        page.checkRequirements();
    }

    @Then("^Проверить отображение блока 'Выберите удобную схему сотрудничества'$")
    public void checkScheme() {
        page.checkScheme();
    }

    @Then("^Проверить отображение блока 'Мы уже открыли более 1500 медицинских офисов'$")
    public void checkMap() {
        page.checkMap();
    }
}