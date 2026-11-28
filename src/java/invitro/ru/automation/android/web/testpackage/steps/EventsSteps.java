package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.data.SavedData;
import invitro.ru.automation.android.web.testpackage.pages.EventsPage;
import net.thucydides.core.annotations.Shared;

public class EventsSteps {

    EventsPage page;

    @Shared
    SavedData savedData;

    @Then("^Проверить блок 'Мероприятия'$")
    public void checkEvents() {
        if (!savedData.isHasEvents()){
            page.checkMissingEvents();
        } else {
            page.checkEvents();
        }
    }

    @When("^Перейти на страницу 'Мероприятия'$")
    public void openEventsPage() {
        page.openEventsPage();
    }

    @When("^Открыть фильтр мероприятий$")
    public void openFilterEvents() {
        page.openFilterEvents();
    }

    @Then("^Проверить отображение всех мероприятий$")
    public void checkEventBlocks() {
        page.checkEventBlocks();
    }

    @When("^Открыть рандомное мероприятие$")
    public void openRndEvent() {
        savedData.setHasEvents(page.openRndEvent());
    }

    @Then("^Нажать (.*) в фильтре 'Для кого'$")
    public void pressInWho(String who) {
        page.pressInWho(who);
    }

    @Then("^Нажать (.*) в фильтре 'Тип мероприятия'$")
    public void selectFull(String full) {
        page.selectFull(full);
    }

    @Then("^Нажать (.*) в фильтре Организатор$")
    public void selectOrganizer(String organizer) {
        page.selectOrganizer(organizer);
    }

    @Then("^Выбрать в фильтре город (.*)$")
    public void selectCity(String city) {
        page.selectCity(city);
    }

    @Then("^Проверить отображение даты начала (.*)$")
    public void inputDateOver(String dateOver) {
        page.inputDateOver(dateOver);
    }

    @Then("^Проверить отображение даты окончания (.*)$")
    public void inputDateEnd(String dateEnd) {
        page.inputDateEnd(dateEnd);
    }

    @When("^Кликнуть в фильтре 'Показать'$")
    public void setFilterButton() {
        page.setFilterButton();
    }

    @Then("^Проверить заголовок на детальной странице мероприятия$")
    public void checkTitle() {
        if (!savedData.isHasEvents()){
            return;
        }
        page.checkTitle();
    }

    @Then("^Проверить отображение текста на странице$")
    public void checkTextOnPoliticsPage() {
        if (!savedData.isHasEvents()){
            return;
        }
        page.checkArticleOnPage();
    }

    @Then("^Проверить блок 'Для кого' на детальной странице мероприятия$")
    public void checkWhoBlock() {
        if (!savedData.isHasEvents()){
            return;
        }
        page.checkWhoBlock();
    }

    @Then("^Проверить блок 'Информация о мероприятии' на детальной странице мероприятия$")
    public void checkInfo() {
        if (!savedData.isHasEvents()){
            return;
        }
        page.checkInfo();
    }
}
