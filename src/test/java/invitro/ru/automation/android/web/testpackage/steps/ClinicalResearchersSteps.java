package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import invitro.ru.automation.android.web.testpackage.pages.ClinicalResearchesPage;

public class ClinicalResearchersSteps {

    ClinicalResearchesPage page;

    @Then("^Проверка наличия блока с текстом на странице$")
    public void checkCentralLaboratoryPageBlock() {
        page.checkTextBlock();
    }
}
