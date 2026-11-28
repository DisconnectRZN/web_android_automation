package invitro.ru.automation.android.web.testpackage.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.pages.SanEpidAuditPage;
import org.assertj.core.api.Assertions;

import java.util.List;

public class SanEpidAuditSteps {

    SanEpidAuditPage page;

    @Then("^Проверить отображение заголовочного блока$")
    public void checkSanepidauditBlock() {
        page.checkSanepidauditBlock();
    }

    @Then("^Проверить отображение заголовочного фото блока$")
    public void checkSanepidauditPhoto() {
        page.checkSanepidauditPhoto();
    }

    @Then("^Проверить кнопку 'Заказать звонок'$")
    public void checkSanauditCallBack() {
        page.checkSanauditCallBack();
    }

    @Then("^Проверить отображение блока 'Санэпидбезопасность'$")
    public void checkSanauditSecurityBlock() {
        page.checkSanauditSecurityBlock();
    }

    @Then("^Проверить отображение блока 'Комплексный подход'$")
    public void checkSanauditIntegratedApproach() {
        page.checkSanauditIntegratedApproach();
    }

    @Then("^Проверить документы в блоке 'Соблюдение рекомендаций РОСПОТРЕБНАДЗОРа при COVID-19'$")
    public void checkSanauditRecommendations() {
        page.checkSanauditRecommendations();
    }

    @Then("^Проверить отображение блока 'Преимущества для вашего бизнеса'$")
    public void checkSanauditAdvantages() {
        page.checkSanauditAdvantages();
    }

    @Then("^Проверить отображение блока 'Оставьте заявку'$")
    public void checkSanauditRequest() {
        page.checkSanauditRequest();
    }

    @Then("^Проверить отображение блока 'Кому подходит'$")
    public void checkSanauditSuitable() {
        page.checkSanauditSuitable();
    }

    @Then("^Проверить отображение блока 'Наша цель'$")
    public void checkSanauditOurGoal() {
        page.checkSanauditOurGoal();
    }

    @Then("^Проверить блок 'Контакты'$")
    public void checkSanauditContacts() {
        page.checkSanauditContacts();
    }

    @Then("^Проверить блоки с изображениями$")
    public void checkSEAOurCare() {
        page.checkSEAOurCare();
    }

    @When("^Открыть 'Производственный контроль'$")
    public void openProductionControl() {
        page.openProductionControl();
    }

    @Then("^Проверить блок 'Наши тарифы'$")
    public void checkOurTariffs() {
        page.checkOurTariffs();
    }

    @Then("^Проверить блок с информацией о правах$")
    public void checkCopyrights() {
        page.checkCopyrights();
    }

    @Then("^Проверить блок 'Условия обучения'$")
    public void checkConditionsOfStudy() {
        page.checkConditionsOfStudy();
    }

    @Then("^Проверить блок 'Для кого'$")
    public void checkBlockForWhom() {
        page.checkBlockForWhom();
    }

    @Then("^Проверить блок 'Программа аккредитована\\.\\.\\.'$")
    public void checkAccreditation() {
        page.checkAccreditation();
    }

    @Then("^Проверить блок 'Знать/Уметь'$")
    public void checkBlockBeAbleAndKnow() {
        page.checkBlockBeAbleAndKnow();
    }

    @Then("^Проверить что в контент меню отображаются пункты$")
    public void checkContentMenuHasItems(List<String> checkItems) {
        final List<String> contentMenuItems = page.getContentMenuItems();
        Assertions.assertThat(contentMenuItems)
                .as("Пункты контент меню не те, что ожидались")
                .containsExactlyElementsOf(checkItems);
    }

    @Then("^Проверить верхний блок описания инструмента$")
    public void checkTopBlockDescrInstrument() {
        page.checkTopBlockDescrInstrument();
    }

    @Then("^Проверить блок названия тарифа$")
    public void checkTariffName() {
        page.checkTariffName();
    }

    @Then("^Нажать в блоке тарифа на кнопку 'Подключить'$")
    public void pressConnectBtn() {
        page.pressConnectBtn();
    }

    @Then("^Нажать кнопку 'Далее' на форме 'Подключить тариф'$")
    public void pressNextOnConnectTariffForm() {
        page.pressNextOnConnectTariffForm();
    }

    @Then("^Проверить чекбоксы со ссылками на форме 'Подключить тариф'$")
    public void checkCheckboxes() {
        page.checkCheckboxes();
    }

    @Then("^Проверить кнопки на второй части формы 'Подключить тариф'$")
    public void checkButtonsSecondPart() {
        page.checkButtonsSecondPart();
    }

    @Then("^Нажать кнопку 'Закрыть' на поп-апе$")
    public void closePopUp() {
        page.closePopUp();
    }

    @Then("^Проверить статистические данные на странице 'Проверено INVITRO'$")
    public void checkStatisticData() {
        page.checkStatisticData();
    }

    @Then("^Проверить блок 'Для кого наш сервис'$")
    public void checkForWhomService() {
        page.checkForWhomService();
    }

    @Then("^Проверить блок 'Компания ИНВИТРО владеет экспертизой на основе многолетнего опыта'$")
    public void checkCompanyHasExpertise() {
        page.checkCompanyHasExpertise();
    }

    @Then("^Проверить блок 'Тарифы'$")
    public void checkBlockTariffs() {
        page.checkBlockTariffs();
    }

    @Then("^Проверить блок 'Часто задаваемые вопросы'$")
    public void checkBlockFAQ() {
        page.checkBlockFAQ();
    }

    @Then("^Проверить блоки 'Остались вопросы' и 'Заказать обратный звонок'$")
    public void checkCallbackBlocks() {
        page.checkCallbackBlocks();
    }

    @Then("^Проверить футер$")
    public void checkFooter() {
        page.checkFooter();
    }
}