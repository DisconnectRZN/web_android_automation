package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.ForDoctorsPage;

public class ForDoctorsSteps {
    ForDoctorsPage page;

    @Then("^Проверить блок 'Вопрос от врача'$")
    public void checkQuestionFromTheDoctor() {
        page.checkQuestionsBlocks();
    }

    @Then("^Проверить блок 'Инструкции по правилам сбора БМ для МБ исследований'$")
    public void checkInstructions() {
        page.checkInstructions();
    }

    @Then("^Проверить отображение баннера для врачей$")
    public void checkVisibleBanner() {
        page.checkVisibleBanner();
    }

    @When("^Кликнуть в блоке 'Вопрос от врача' кнопку 'Подробнее'$")
    public void clickMoreInDoctorQuestion() {
        page.clickMoreInDoctorQuestion();
    }

    @Then("^Проверить описание страницы$")
    public void checkDetails() {
        page.checkDetails();
    }

    @Then("^В поле 'Тема вопроса' выбрать тему (.*)$")
    public void checkThemeInput(String theme) {
        page.checkThemeInput(theme);
    }

    @Then("^Проверить согласие с условиями ОПД$")
    public void checkProcessingPersonalData() {
        page.checkProcessingPersonalData();
    }

    @Then("^Проверить кнопку 'Отправить'$")
    public void checkButtonSend() {
        page.checkButtonSend();
    }
}

