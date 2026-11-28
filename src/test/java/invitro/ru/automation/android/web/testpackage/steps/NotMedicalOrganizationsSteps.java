package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.NotMedicalOrganizationsPage;

public class NotMedicalOrganizationsSteps {
    NotMedicalOrganizationsPage page;

    @Then("^Проверить отображение блока 'Вниманию HR-директоров и руководителей компаний'$")
    public void checkBlockPartnerNOT() {
        page.checkBlockPartnerNOT();
    }

    @Then("^Проверить блок 'Гарантии качества ИНВИТРО'$")
    public void checkReliableBlockNOT() {
        page.checkReliableBlockNOT();
    }

    @Then("^Проверить блок 'Что вы приобретаете'$")
    public void checkLaboratoryBlockNOT() {
        page.checkLaboratoryBlockNOT();
    }

    @Then("^Проверить блок 'Заинтересовала программа'$")
    public void checkDiscoverBlockNOT() {
        page.checkDiscoverBlockNOT();
    }

    @Then("^Проверить блок 'Выберите удобную схему сотрудничества'$")
    public void checkNOTAffiliateBlock() {
        page.checkNOTAffiliateBlock();
    }

    @Then("^Проверить блок 'Хранение биоматериала в лаборатори'$")
    public void checkNOTBenefitsBlock() {
        page.checkNOTBenefitsBlock();
    }

    @Then("^Проверить блок 'День здоровья'$")
    public void checkHealthyDayBlock() {
        page.checkHealthyDayBlock();
    }

    @Then("^Проверить блок 'Нам доверяют своих сотрудников компании'$")
    public void checkNOTEquipmentBlock() {
        page.checkNOTEquipmentBlock();
    }

    @Then("^Проверить блок 'Остались вопросы'$")
    public void checkNOTQuestionsBlock() {
        page.checkNOTQuestionsBlock();
    }

    @When("^Нажать на кнопку 'Отправить заявку'$")
    public void clickButtonSendRequest() {
        page.clickButtonSendRequest();
    }

    @Then("^Проверить отображение формы 'Отправить заявку'$")
    public void checkFormSendRequest() {
        page.checkFormSendRequest();
    }


    @Then("^Проверить отображение кнопки 'Отправить заявку' в форме$")
    public void checkButtonOnFormSendRequest() {
        page.checkButtonOnFormSendRequest();
    }

    @Then("^Проверить закрытие формы по нажатию на крестик$")
    public void checkCloseFormSendRequest() {
        page.checkCloseFormSendRequest();
    }

    @When("^Нажать на кнопку 'Перезвонить'$")
    public void clickButtonCallBack() {
        page.clickButtonCallBack();
    }

    @Then("^Проверить отображение формы 'Перезвонить' и его заголовок (.*)$")
    public void checkHeaderFormCallBack(String headerTxt) {
        page.checkHeaderFormCallBack(headerTxt);
    }

    @Then("^Проверить отображение кнопки 'Отправить заявку' в форме 'Перезвонить'$")
    public void checkButtonOnFormCallBack() {
        page.checkButtonOnFormCallBack();
    }

    @When("^Нажать на кнопку 'Антитела при Covid-19'$")
    public void clickButtonAntiCovid() {
        page.clickButtonAntiCovid();
    }

    @Then("^Проверить отображение формы 'Антитела при Covid-19'$")
    public void checkFormAntiCovid() {
        page.checkFormAntiCovid();
    }

    @Then("^Проверить отображение кнопки 'Отправить заявку' в форме 'Антитела при Covid-19'$")
    public void checkFormAntiCovidButtonSubmit() {
        page.checkFormAntiCovidButtonSubmit();
    }

    @Then("^Проверить открытие документа 'Коммерческое предложение'$")
    public void checkCommercialOnFormAntiCovid() {
        page.checkCommercialOnFormAntiCovid();
    }

    @Then("^Проверить текст на форме 'Антитела при Covid-19'$")
    public void checkTextOnFormAntiCovid() {
        page.checkTextOnFormAntiCovid();
    }

    @Then("^Проверить отображение формы 'Перезвонить'$")
    public void checkFormCallBack() {
        page.checkFormCallBack();
    }

}
