package invitro.ru.automation.android.web.testpackage.steps;


import invitro.ru.automation.android.web.testpackage.pages.NewsPage;
import io.cucumber.java.en.Then;

public class NewsSteps {

    NewsPage page;

    ///////////////////////////////////////////Проверка детальной страницы 'Новости'\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    @Then("^Проверить блок 'Новости'$")
    public void checkNewsBlock() {
        page.checkNewsBlock();
    }
}
