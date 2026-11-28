package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.AppointmentDoctorPage;

import java.util.List;

public class AppointmentDoctorSteps {

    AppointmentDoctorPage page;

    @Then("^Проверить отображение блока с фильтрами$")
    public void checkFilterToTheDoctor() {
        page.checkFilterToTheDoctor();
    }

    @Then("^Проверить отображение блока с врачами$")
    public void checkDoctorsBlockVisible() {
        page.checkDoctorsBlockVisible();
    }

    @Then("^Нажать на кнопку 'Фильтр'$")
    public void checkOpenFilter() {
        page.openFilter();
    }

    @When("^Нажать кнопку 'Показать'$")
    public void checkButtonShowVisible() {
        page.checkButtonShowVisible();
    }

    @When("^Нажать кнопку 'Сбросить'$")
    public void checkButtonResetVisible() {
        page.checkButtonResetVisible();
    }

    @Then("^Проверить отображение заголовка карточки врача$")
    public void checkDoctorHeaderVisible() {
        page.checkDoctorHeaderVisible();
    }

    @Then("^Проверить отображение текста 'Специальность'$")
    public void checkDescriptionDoctorVisible() {
        page.checkDescriptionDoctorVisible();
    }

    @Then("^Проверить отображение блока 'Оказываемые услуги'$")
    public void checkListServicesVisible() {
        page.checkListServicesVisible();
    }

    @Then("^Проверить отображение фотографии$")
    public void checkImageDoctorVisible() {
        page.checkImageDoctorVisible();
    }

    @Then("^Проверить отображение 'Адреса приема'$")
    public void checkAddressAppointmentDoctorVisible() {
        page.checkAddressAppointmentDoctorVisible();
    }

    @Then("^Проверить отображение текста 'Общий врачебный стаж'$")
    public void checkMedicalExperienceDoctorVisible() {
        page.checkMedicalExperienceDoctorVisible();
    }

    @Then("^Прохождение по всем разделам врачей и проверка что разделы не пустые$")
    public void clickAllDoctorsSectionAndCheckNotEmpty() {
        page.clickAllDoctorsSectionAndCheckNotEmpty();
    }

    @When("^Кликать кнопку 'Показать еще' пока она отображается$")
    public void clickShowMoreWhileDisplayed() {
        page.clickShowMoreWhileDisplayed();
    }

    @When("^Выбрать рандомного врача$")
    public void clickRandomDoctor() {
        page.clickRandomDoctor();
    }

    @Then("^Проверить чекбокс и радиобаттоны$")
    public void checkRadioButtons(List<String> radioButtonsNames) {
        page.checkRadioButtons(radioButtonsNames);
    }

    @Then("^Проверить отображение всех полей блока$")
    public void checkFilterField(List<String> fieldNames) {
        page.checkHeadingFieldNames(fieldNames);
        page.checkFieldsFilter();
    }

    @When("^Изменить данные в фильтре$")
    public void editFieldsFilter() {
        page.editFieldsFilter();
    }

    @Then("^Проверить что показаны врачи по критериям фильтра$")
    public void checkFilterDoctors() {
//        page.openFilter();
        page.checkFilterDoctors();
    }

    @Then("^Проверить что блок с полями отображается$")
    public void checkFilterOpenedBlock() {
        page.checkFilterOpenedBlock();
    }

    @Then("^Проверить что все поля сбросились по умолчанию$")
    public void checkFilterReset() {
        page.openFilter();
        page.checkFilterReset();
    }

    @Then("^Проверить что карточек с врачами стало больше$")
    public void checkDoctorsCardList() {
        page.checkDoctorsCardList();
    }

    @Then("^Нажать на кнопку 'Показать ещё'$")
    public void clickShowMoreButton() {
        page.clickShowMoreButton();
    }

    @When("^Перейти в случайный раздел$")
    public void clickRandomSection() {
        page.clickRandomSection();
    }

    @Then("^Выбрать врача '(.*)'$")
    public void clickDoctor(String doctor) {
        page.clickDoctor(doctor);
    }

    @Then("^Проверить отображение блока 'Ограничение'$")
    public void checkLimitation() {
        page.checkLimitation();
    }

    @Then("^Проверить отображение блока 'Первичный прием'$")
    public void checkPrimaryReception() {
        page.checkPrimaryReception();
    }

    @Then("^Проверить отображение блока 'Повторный прием'$")
    public void checkRepeatedReception() {
        page.checkRepeatedReception();
    }

    @When("^Нажать на кнопку 'Записаться'$")
    public void clickButtonSignUp() {
        page.clickButtonSignUp();
    }

    @When ("^Нажать на кнопку 'Продолжить' и проверить предыдущий пункт$")
    public void clickOnButtonNextCheckPreviousPoint() {
        page.clickOnButtonNextCheckPreviousPoint();
    }

    @When ("^Нажать на кнопку 'Продолжить'$")
    public void clickOnButtonNext() {
        page.clickOnButtonNext();
    }

    @When ("^Выбрать услугу из списка$")
    public void checkBlockSignUpChooseService() {
        page.checkBlockSignUpChooseService();
    }

    @When ("^Выбрать случайную дату и время записи$")
    public void checkBlockSignUpRandomDate() {
        page.checkBlockSignUpRandomDate();
    }

    @Then ("^Проверить что открылась вкладка (.*) и она активна в правом списке$")
    public void checkBlockSignUpCheckTab(String menuName) {
        page.checkBlockSignUpCheckTab(menuName);
    }

    @When ("^Выбрать медофис из списка$")
    public void checkBlockSignUpChooseMO() {
        page.checkBlockSignUpChooseMO();
    }

    @Then ("^Проверить что открылась форма записи к врачу$")
    public void checkBlockSignUp() {
        page.checkBlockSignUp();
    }

    @When("^Кликнуть на заголовок формы записи$")
    public void clickHeaderForm() {
        page.clickHeaderForm();
    }
}
