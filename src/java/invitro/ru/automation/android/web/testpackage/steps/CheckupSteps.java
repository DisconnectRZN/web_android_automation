package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.CheckupPage;

public class CheckupSteps {
    CheckupPage page;

    @Then("^Проверить отображение иконок в блоке меню в разделе 'Комплексные обследования'$")
    public void checkVisibleIconsInMenu() {
        page.checkVisibleIconsInMenu();
    }

    @Then("^Проверить отображение баннера у чекапов$")
    public void checkVisibleCheckupBanner() {
        page.checkVisibleCheckupBanner();
    }

    @Then("^Проверить появление 404 при нажатии на баннер$")
    public void pressBannerAndWaiting404() {
        page.pressBannerAndWaiting404();
    }

    @Then("^Нажать на кнопку 'Записаться' на форме для записи на чекап$")
    public void clickMakeAppointment() {
        page.clickMakeAppointment();
    }

    @When("^При раскрытии чекапа нажать на кнопку 'Записаться'$")
    public void clickMakeAppointmentOnCheckup() {
        page.clickMakeAppointmentOnCheckup();
    }

    @Then("^Проверить обязательность заполнения полей на форме для записи на чекап$")
    public void checkMandatoryFieldsOnMakingAppointmentForm() {
        page.checkMandatoryFieldsOnMakingAppointmentForm();
    }

    @Then("^Проверить отображение заголовка на форме записи на чекап$")
    public void checkVisibleHeader() {
        page.checkVisibleHeader();
    }

    @Then("^Проверить отображение кнопки 'Записать' на форме записи на чекап$")
    public void checkVisibleButtonMakeAppointment() {
        page.checkVisibleButtonMakeAppointment();
    }

    @When("^Выбор рандомного чекапа$")
    public void clickRandomCheckup() {
        page.clickRandomCheckup();
    }

    @Then("^Проверить отображение информационного блока при раскрытии чекапа$")
    public void checkVisibleInfoBlockCheckup() {
        page.checkVisibleInformationCheckup();
    }

    @Then("^Проверить отображение блока записи при раскрытии чекапа$")
    public void checkVisibleMakingAppointmentCheckup() {
        page.checkVisibleMakingAppointmentCheckup();
    }

    @When("^Перейти по вкладкам и проверить, что там не пусто$")
    public void clickTabsAndCheckNotClear() {
        page.clickTabsAndCheckNotClear();
    }

    @Then("^Проверить отображение хотя бы одного чекапа в каждом разделе$")
    public void checkVisibleAtLeastOneCheckupEverySection() {
        page.checkVisibleAtLeastOneCheckupEverySection();
    }
}
