package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.MedicalServicesPage;

public class MedicalServiceSteps {

    MedicalServicesPage page;

    @Then("^Проверить список услуг$")
    public void checkListServices() {
        page.checkListServices(true);
    }

    @Then("^Прокликать и проверить все пункты левого меню мед услуг$")
    public void clickAndCheckAllMenuItems() {
        page.clickAndCheckAllMenuItems();
    }

    @Then("^Проверка наличия баннера на странице 'Медицинские услуги'$")
    public void checkBanner() {
        page.checkBanner();
    }

    @When("^Открыть поп-ап с любой услугой$")
    public void clickOnSignUpMedServicePage() {
        page.clickOnSignUpMedServicePage();
    }

    @Then("^Заполнить на форме Запись на услугу в поле Дата и время приёма$")
    public void checkDateTimeInput() {
        page.checkDateTimeInput();
    }

    @Then("^Проверить отображение адреса приёма для выбранной мед.услуги$")
    public void checkAddressMedService() {
        page.checkAddressMedService();
    }

    @Then("^Проверить отображение блока с ценой мед.услуги$")
    public void checkPriceBlockOnForm() {
        page.checkPriceBlockOnForm();
    }

    @Then("^Проверить состояние кнопки 'Записаться' до нажатия на чекбокс$")
    public void checkButtonBeforeClick() {
        page.checkButtonBeforeClick();
    }

    @Then("^Проверить чекбокс согласия на обработку персональных данных$")
    public void checkCheckBoxAgreement() {
        page.checkCheckBoxAgreement();
    }

    @Then("^Проверить состояние кнопки 'Записаться' после нажатия на чекбокс$")
    public void checkButtonAfterClick() {
        page.checkButtonAfterClick();
    }

    @When("^Открыть поп-ап с любой диагностикой$")
    public void clickOnSignUpDiagnosticsPage() {
        page.clickOnSignUpDiagnosticsPage();
    }

    @Then("^Проверить заполненность поля 'Название услуги'$")
    public void checkNameServiceField() {
        page.checkNameServiceField();
    }

    @Then("^Проверить состояние кнопки 'Записаться' на форме 'Запись на диагностику'$")
    public void checkButtonOnDiagnosticsForm() {
        page.checkButtonOnDiagnosticsForm();
    }
}
