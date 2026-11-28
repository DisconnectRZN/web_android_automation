package invitro.ru.automation.android.web.testpackage.steps;

import invitro.ru.automation.android.web.testpackage.data.FieldForm;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import invitro.ru.automation.android.web.testpackage.data.Form;
import invitro.ru.automation.android.web.testpackage.data.SavedData;
import invitro.ru.automation.android.web.testpackage.pages.MobilePage;
import net.thucydides.core.annotations.Shared;
import org.assertj.core.api.Assertions;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

public class CoreSteps {
    MobilePage page;

    @Shared
    SavedData savedData;

    @Then("^Проверить что в меню страницы отображаются пункты$")
    public void checkMenuItems(List<String> menuItems) {
        List<String> menuItemsFromPage = page.getSideBarMenuItems();
        Assertions.assertThat(menuItemsFromPage)
                .as("Левое меню содержит элементы отличные от списка поиска")
                .containsExactlyElementsOf(menuItems);
    }

    @Then("^Проверить отображение иконки для пунктов меню$")
    public void checkIconsForSideMenuItems(List<String> menuItemsForCheck) {
        page.checkIconsForSideMenuItems(menuItemsForCheck);
    }

    @Then("^Проверить отображение блока бургер меню$")
    public void checkBurgerMenuBlock() {
        page.checkBurgerMenuBlock();
    }

    @When("^Кликнуть в бургер меню на пункт (.*)$")
    public void clickOnBurgerMenuOption(String menuName) {
        page.clickOnBurgerMenuOption(menuName);
        page.closeWidgetOffer();
    }

    @When("^Раскрыть меню страницы$")
    public void openPageMenu() {
        page.openPageMenu();
    }

    @When("^Закрыть меню страницы$")
    public void closePageMenu() {
        page.openPageMenu();
    }

    @When("^Кликнуть на раскрытии пункта меню страницы (.*)$")
    public void clickOnOpenPageMenuOption(String menuName) {
        savedData.setPreviousSideMenu(page.getSideBarMenuItems());
        page.clickOnOpenPageMenuElement(menuName);
        savedData.setSideMenuOpenElement(menuName);
    }

    @When("^Кликнуть на закрытии пункта меню страницы (.*)$")
    public void clickOnClosePageMenuOption(String menuName) {
        clickOnOpenPageMenuOption(menuName);
    }

    @When("^Кликнуть на пункте меню страницы (.*)$")
    public void clickOnPageMenuOption(String menuName) {
        savedData.setPreviousSideMenu(page.getSideBarMenuItems());
        page.clickOnPageMenuElement(menuName);
        savedData.setSideMenuOpenElement(menuName);
    }

    @Then("^Проверяю что в левом меню исчезли пункты$")
    public void checkHideSideBarItem(List<String> removedItems) {
        List<String> menuItemsFromPage = page.getSideBarMenuItems();
        List<String> previousSideMenu = savedData.getPreviousSideMenu();
        Assertions.assertThat(previousSideMenu)
                .as("В меню до закрытия не было пунктов")
                .containsSequence(removedItems);
        previousSideMenu.removeAll(removedItems);
        Assertions.assertThat(previousSideMenu)
                .as("В меню после пункта " + savedData.getSideMenuOpenElement() +
                        " не добавились пункты")
                .containsExactlyElementsOf(menuItemsFromPage);
    }

    @Then("^Проверить что в левом меню появились пункты$")
    public void checkAppearSideBarItem(List<String> addedItems) {
        List<String> newMenuItemsOrder = new ArrayList<>(addedItems);
        List<String> menuItemsFromPage = page.getSideBarMenuItems();
        List<String> previousSideMenu = savedData.getPreviousSideMenu();
        newMenuItemsOrder.add(0, savedData.getSideMenuOpenElement());
        if (previousSideMenu.indexOf(savedData.getSideMenuOpenElement()) <
                previousSideMenu.size() - 1) {
            int nextElementBeforeOpenIndex =
                    previousSideMenu.indexOf(savedData.getSideMenuOpenElement()) + 1;
            String nextElementBeforeOpen = previousSideMenu.get(nextElementBeforeOpenIndex);
            newMenuItemsOrder.add(nextElementBeforeOpen);
        }
        Assertions.assertThat(menuItemsFromPage)
                .as("В меню после пункта " + savedData.getSideMenuOpenElement() +
                        " не добавились пункты")
                .containsSequence(newMenuItemsOrder);
    }

    @Then("^Проверить что в заголовке отображается (.*)$")
    public void checkHeadlineVisible(String header) {
        page.checkHeadlineVisible(header);
    }

    @Then("^Заполнить на форме (.*) в поле (.*) значение (.*)$")
    public void inputValueInFormGeneral(String form, String input, String value) throws ParseException {
        page.inputValueInFormGeneral(Form.valueOfStr(form).getXpath(), input, value);
    }

    @When("^Заполнить на форме (.*) в указанные поля значения$")
    public void inputValueInFormGeneral(String form, List<FieldForm> fieldForms) throws ParseException {
        for (FieldForm str : fieldForms) {
            page.inputValueInFormGeneral(Form.valueOfStr(form).getXpath(), str.getName(), str.getValue());
        }
    }

    @Then("^Заполнить на форме (.*) телефон значением (.*) и сверить с (.*)$")
    public void inputTelephoneInFormGeneral(String form, String phone, String phoneCheck) {
        page.inputTelephoneInFormGeneral(Form.valueOfStr(form).getXpath(), phone, phoneCheck);
    }

    @Then("^Проверить что все заголовки полей поп-апа содержат$")
    public void checkAllHeadingNamesPopUp(List<String> menu) {
        Assertions.assertThat(page.getAllHeadingNamesPopUp())
                .as("Заголовки полей не совпадают")
                .containsExactlyInAnyOrderElementsOf(menu);
    }

    @When("^Повернуть устройство$")
    public void rotateDevice() {
        page.rotateDevice();
    }

    @Then("^Проверить что пункт (.*) в списке активен$")
    public void checkActiveSideBarItem(String menuName) {
        Assertions.assertThat(page.getActiveSideBarMenuItem())
                .as("Активен другой элемент в списке")
                .isEqualTo(menuName);
    }

    @When("^Открыть выбор раздела сайта$")
    public void openChooseSectionSite() {
        page.openChooseSectionSite();
    }

    @When("^Выбрать раздел сайта '(.*)'$")
    public void selectSectionSite(String item) {
        page.selectSectionSite(item);
        page.closeWidgetOffer();
    }

    @When("^Нажать на (.*) в нижнем блоке$")
    public void pressInLowBlock(String item) {
        page.closeWidgetOffer();
        page.pressInLowBlock(item);
    }

    @When("^Вернуться назад$")
    public void goBack() {
        page.goBack();
    }

    @When("^Закрыть уведомления$")
    public void closeNotifications() {
        page.closeNotification();
    }

    @When("^Перейти на URL (.*)$")
    public void openURL(String url) {
        page.openURL(url);
        page.closeWidgetOffer();
    }

    @Then("^Проверить видимость виджета об антителах$")
    public void checkCovidWidgetVisibility() {
        page.checkCovidWidgetVisibility();
    }

    @When("^Закрыть виджет об антителах$")
    public void closeCovidWidget() {
        page.closeCovidWidget();
    }

    @Then("^Проверить отсутствие виджета об антителах$")
    public void checkCovidWidgetNotVisibility() {
        page.checkCovidWidgetNotVisibility();
    }

    @Then("^Проверить видимость виджета о cookie$")
    public void checkCookiesWidgetVisibility() {
        page.checkCookiesWidgetVisibility();
    }

    @When("^Закрыть виджет о cookie$")
    public void closeCookiesWidget() {
        page.closeCookiesWidget();
    }

    @Then("^Проверить отсутствие виджета о cookie$")
    public void checkCookiesWidgetNotVisibility() {
        page.checkCookiesWidgetNotVisibility();
    }
}
