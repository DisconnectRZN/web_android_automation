package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import invitro.ru.automation.android.web.testpackage.pages.LegalInformationPage;

public class LegalInformationSteps {
    private LegalInformationPage page;

    @Then("^Проверить отображение текста страницы$")
    public void checkContentText() {
        page.checkContentText();
    }

    @Then("^Проверить список годов и отображение сертификатов$")
    public void checkListOfYearsAndCertificates() {
        page.checkListOfYearsAndCertificates();
    }
}
