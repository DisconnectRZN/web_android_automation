package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.MedicalOrganizationsPage;

public class MedicalOrganizationsSteps {

    MedicalOrganizationsPage page;

    @Then("^Проверить отображение блока 'Станьте партнером'$")
    public void checkBlockPartner() {
        page.checkBlockPartner();
    }

    @Then("^Проверить отображение блока 'ИНВИТРО – надежный партнер'$")
    public void checkReliableBlock() {
        page.checkReliableBlock();
    }

    @Then("^Проверить отображение блока 'более 2000 лабораторных исследований'$")
    public void checkLaboratoryBlock() {
        page.checkLaboratoryBlock();
    }

    @Then("^Проверить отображение блока 'Качество подтверждено!'$")
    public void checkQualityBlock() {
        page.checkQualityBlock();
    }

    @Then("^Проверить слайдер в блоке 'Наше оборудование'$")
    public void checkEquipmentBlock() {
        page.checkEquipmentBlock();
    }

    @Then("^Проверить отображение блока 'Партнерская программа ИНВИТРО'$")
    public void checkAffiliateBlock() {
        page.checkAffiliateBlock();
    }

    @Then("^Проверить отображение блока 'Возможность направлять'$")
    public void checkPossibilityBlock() {
        page.checkPossibilityBlock();
    }

    @Then("^Проверить отображение блока 'Преимущества сотрудничества'$")
    public void checkBenefitsBlock() {
        page.checkBenefitsBlock();
    }

    @Then("^Проверить отображение блока 'Автоматизируем работу с клиентами'$")
    public void checkAutomateBlock() {
        page.checkAutomateBlock();
    }

    @Then("^Проверить отображение блока 'Личный кабинет корпоративного клиента'$")
    public void checkLKCorporateClientBlock() {
        page.checkLKCorporateClientBlock();
    }

    @Then("^Проверить слайдер в блоке 'Более 5500 медучреждений в России'$")
    public void checkMedicalBlock() {
        page.checkMedicalBlock();
    }

    @Then("^Проверить слайдер в блоке 'Отзывы'$")
    public void checkFeedbackBlock() {
        page.checkFeedbackBlock();
    }

    @When("^Кликнуть на кнопку 'Отправить заявку'$")
    public void clickOnButtonSendRequest() {
        page.clickOnButtonSendRequest();
    }

    @Then("^Проверить форму 'Отправить заявку'$")
    public void checkFormSendRequest() {
        page.checkFormSendRequest();
    }

    @Then("^Проверить заголовок формы 'Отправить заявку'$")
    public void checkHeaderFormSendRequest() {
        page.checkHeaderFormSendRequest();
    }

    @Then("^Проверить кнопку 'Отправить заявку' в форме$")
    public void checkButtonOnFormSendRequest() {
        page.checkButtonOnFormSendRequest();
    }

    @Then("^Проверить кнопку 'Отправить заявку' в форме 'Антитела при Covid-19'$")
    public void checkButtonFormAntiCovid() {
        page.checkButtonFormAntiCovid();
    }

    @When("^Кликнуть на кнопку 'Перезвонить'$")
    public void clicOnkButtonCallBack() {
        page.clickOnButtonCallBack();
    }

    @Then("^Проверить кнопку 'Отправить заявку' в форме 'Перезвонить'$")
    public void checkButtonOnFormCallBack() {
        page.checkButtonOnFormCallBack();
    }


}