package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.PromotionsPage;

public class PromotionsPageSteps {
    PromotionsPage promotionsPage;

    @Then("^Проверить наличие хотя бы одной акции$")
    public void checkAtLeastOnePromotion() {
        promotionsPage.checkAtLeastOnePromotion();
    }

    @Then("^Проверить отображение блоков с акциями$")
    public void checkPromotionsBlock() {
        promotionsPage.checkPromotionsBlock();
    }

    @When("^Выбрать рандомную акцию$")
    public void clickRandomPromotion() {
        promotionsPage.clickRandomPromotion();
    }

    @Then("^Проверить отоборажение баннера на детальной странице акции$")
    public void checkBanner() {
        promotionsPage.checkBanner();
    }

    @Then("^Проверить отображение текста под баннером$")
    public void checkTextUnderBanner() {
        promotionsPage.checkTextUnderBanner();
    }

    @Then("^Проверить отображение блока с условиями акции$")
    public void checkPromotionTerms() {
        promotionsPage.checkPromotionTerms();
    }

    @Then("^Проверить отображение блоков с картинками$")
    public void checkAllBlocksWithImage() {
        promotionsPage.checkAllBlocksWithImage();
    }

    @Then("^Проверить отображение блока 'Мы всегда на связи'$")
    public void checkContactsBlock() {
        promotionsPage.checkContactsBlock();
    }

    @Then("^Проверить отображение блока 'Принять участие в акции - это просто'$")
    public void checkBlockTakePartInPromotion() {
        promotionsPage.checkBlockTakePartInPromotion();
    }

    @When("^Выбрать рандомный лендинг$")
    public void clickRandomLanding() {
        promotionsPage.clickRandomLanding();
    }

    @Then("^Проверить отображение заголовка лендинга$")
    public void checkHeaderLanding() {
        promotionsPage.checkHeaderLanding();
    }

    @Then("^Проверить отображение страницы лендинга$")
    public void checkLandingPage() {
        promotionsPage.checkLandingPage();
    }
}