package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.core.DevicePool;
import io.appium.java_client.touch.offset.PointOption;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MedOfficesPage extends MobilePage {

//----------------------------------------------------- Локаторы -----------------------------------------------------//

    /**
     * Поле поиска на странице 'Список'
     */
    @FindBy(xpath = "//input[contains(@name, 'search-office')]")
    private WebElementFacade searchBar;

    /**
     * Крестик в поле поиска на странице 'Список' и 'Карта'
     */
    @FindBy(xpath = "//span[contains(@class,'iwg_icon js-input-search__clear')]")
    private WebElementFacade searchBarClear;

    /**
     * Кнопка 'Список'
     */
    private final By buttonSwitchListLocator = By.xpath("//label[@for='switch_2']");

    /**
     * Заголовок страницы на разводящей странице
     */
    @FindBy(xpath = "//div[@class='show-block-wrap']//h1")
    private WebElementFacade headingName;

    /**
     * Иконка 'Лупа' в поле поиска
     */
    @FindBy(xpath = "//span[@class='iwg_icon js-search']")
    private WebElementFacade searchBarIcon;

    /**
     * Все карточки с МО в списке
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'offices-list__item')]")})
    private List<WebElementFacade> allMOCards;

    /**
     * Все видимые карточки с МО в списке
     */
    private final By allVisibleMOCardsLocator = By.xpath("//div[contains(@class,'offices-list__item') and @data-filter-show='true']");

    /**
     * Локатор заголовка карточки МО
     */
    private final By headingMOCard = By.xpath(".//h3/a");

    /**
     * Локатор всех адресов на карточке МО
     */
    private final By addressMOCard = By.xpath(".//div[contains(@class,'office-card__row wrap iwg_text_2_semibold')]");

    /**
     * Блок с городами 'Города Московской области'
     */
    @FindBy(xpath = "//div[contains(@class, 'cities-list-wrap')]//h3")
    private WebElementFacade headingRegionCities;

    /**
     * Блок 'Города Московской области'
     */
    @FindBy(xpath = "//ul[contains(@class, 'cities-list')]")
    private WebElementFacade blockRegionCities;

    /**
     * Блок 'SEO'
     */
    @FindBy(xpath = "//div[contains(@class,'seo_text_block')]")
    private WebElementFacade blockSEO;

    /**
     * Все видимые карточки с МО на карте
     */
    @FindBys({@FindBy(xpath = "//li[contains(@class, 'map-panel__result-list-item') and not(@style='display: none;')]")})
    private List<WebElementFacade> allVisibleMOCardsMap;

    /**
     * Локатор всех адресов на карточке МО на карте
     */
    private final By addressMOCardMap = By.xpath(".//div[contains(@class, 'office-card__row wrap iwg_text_2_semibold')]");

    /**
     * Заголовок 'Результаты поиска' на странице 'Список'
     */
    @FindBy(xpath = "//div[@id='mapMetroList']//h6")
    private WebElementFacade headingSearchResultList;

    /**
     * Заголовок 'Результаты поиска' на странице 'Карта'
     */
    @FindBy(xpath = "//div[@class='map-panel__result open']/h6")
    private WebElementFacade headingSearchResultMap;

    /**
     * Блок 'Важное объявление'
     */
    @FindBy(xpath = "//div[@class='medoffice-attention']")
    private WebElementFacade detailPageImportantAnnouncement;

    /**
     * Локатор ссылки в блоке 'Важное объявление'
     */
    private final By detailPageImportantAnnouncementLink = By.xpath(".//a");

    /**
     * Локатор заголовка в блоке 'Важное объявление'
     */
    private final By detailPageImportantAnnouncementTitle = By.xpath("./div[contains(@class, 'title')]");

    /**
     * Блок 'Контактная информация'
     */
    @FindBy(xpath = "//div[@class='contacts-box']")
    private WebElementFacade detailPageContactInformation;

    /**
     * Локатор заголовка в блоке 'Контактная информация'
     */
    private final By detailPageContactInformationTitle = By.xpath("./h4");

    /**
     * Локатор текста в блоке 'Контактная информация'
     */
    private final By detailPageContactInformationInfo = By.xpath(".//span[contains(@class, 'medoffice-contacts__column-info')]");

    /**
     * Локатор цвета ветки метро в блоке 'Контактная информация'
     */
    private final By detailPageContactInformationMetroColor = By.xpath(".//div[contains(@class, 'subway-line')]");

    /**
     * Кнопки вверху страницы
     */
    @FindBys({@FindBy(xpath = "//a[@class='medoffice-links-item']")})
    private List<WebElementFacade> detailPageHigherButtons;

    /**
     * Локатор заголовков кнопок
     */
    private final By detailPageHigherButtonsName = By.xpath("./div[@class='medoffice-links-item__title']");

    /**
     * Блок 'Список услуг'
     */
    @FindBy(xpath = "//div[contains(@class,'medoffice-services') and contains(@id,'med-services')]")
    private WebElementFacade detailPageListOfServices;

    /**
     * Локатор заголовка в блоке 'Список услуг'
     */
    private final By detailPageListOfServicesTitle = By.xpath(".//span[contains(@class, 'title')]");

    /**
     * Локатор всех услуг в блоке 'Список услуг'
     */
    private final By detailPageListOfServicesItems = By.xpath(".//div[contains(@class, 'item')]");

    /**
     * Локатор перехода по ссылке в блоке 'Список услуг'
     */
    private final By detailPageListOfServicesLink = By.xpath("./a");

    /**
     * Блок 'Выезд на дом'
     */
    @FindBy(xpath = "//div[contains(@class,'vnd-box-wrapper')]")
    private WebElementFacade detailPageHomeVisit;

    /**
     * Локатор заголовока в блоке 'Выезд на дом'
     */
    private final By titlePhoneLocator = By.xpath(".//div[@class='vnd-box__controls-title']");

    /**
     * Локатор номера телефона в блоке 'Выезд на дом'
     */
    private final By phoneLocator = By.xpath(".//a[@class='vnd-box__controls-phone']");

    /**
     * Локатор кнопки 'Собрать корзину' в блоке 'Список услуг'
     */
    private final By buttonLocator = By.xpath(".//a[contains(@class, 'button')]");

    /**
     * Блок 'Расписание оказания услуг медофиса'
     */
    @FindBy(xpath = "//div[@class='vnd-box__title']//span")
    private WebElementFacade detailPageWorkTime;

    /**
     * Список всех дат в календаре в блоке 'Расписание оказания услуг медофиса'
     */
    @FindBys({@FindBy(xpath = "//div[@class='work-time__weeks-day']")})
    private List<WebElementFacade> days;

    /**
     * Наименование месяца в блоке 'Расписание оказания услуг медофиса'
     */
    @FindBy(xpath = "//span[@class='work-time__weeks-month']")
    private WebElementFacade month;

    /**
     * Карточки с расписанием в блоке 'Расписание оказания услуг медофиса'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'current')]//div[@class='work-time__services-item']")})
    private List<WebElementFacade> services;

    /**
     * Локатор наименования услуги в карточке расписания
     */
    private final By titleLocator = By.xpath("./span[contains(@class,'title')]");

    /**
     * Локатор времени услуги в карточке расписания
     */
    private final By timeLocator = By.xpath("./div[contains(@class,'timing')]");

    /**
     * Блок 'Как добраться'
     */
    @FindBy(xpath = "//div[contains(@class,'find-us_map')]/..")
    private WebElementFacade detailPageFindUs;

    /**
     * Локатор заголовка блока
     */
    private final By titleBlock = By.xpath(".//h2");

    /**
     * Блок 'Фотографии офиса'
     */
    @FindBy(xpath = "//div[contains(@class,'container photogallery-office')]")
    private WebElementFacade picturesOfOfficeBlock;

    /**
     * Локатор картинок
     */
    private final By picturesOfOfficePic = By.xpath("//div[contains(@class, 'photogallery')]//div[@class='slick-slide']//img");

    /**
     * Блок 'Объявления офиса'
     */
    @FindBy(xpath = "//div[contains(@class,'container announcement')]")
    private WebElementFacade detailPageAnnouncementBox;

    /**
     * Блок 'Специалисты'
     */
    @FindBy(xpath = "//div[contains(@class,'container specialists')]") // Блок 'Специалисты'
    private WebElementFacade detailPageSpecialists;

    /**
     * Карточки специалистов
     */
    @FindBys({@FindBy(xpath = "//div[@class='specialists_box-slider-item']")})
    private List<WebElementFacade> specialists;

    /**
     * Локатор фото врача
     */
    private final By photoDoctorLocator = By.xpath("./div[contains(@class, 'img-inside')]/img");

    /**
     * Локатор имя врача
     */
    private final By nameDoctorLocator = By.xpath("./div/div[contains(@class, 'title')]/a");

    /**
     * Локатор специализация врача
     */
    private final By doctorSpecializationLocator = By.xpath(".//div[@class='specialists_box-specialization']");

    /**
     * Локатор картинка специализации
     */
    private final By iconDoctorSpecializationLocator = By.xpath(".//div[@class='specialists_box-specialization-icon']/img");

    /**
     * Локатор информация о враче
     */
    private final By doctorInfoLocator = By.xpath(".//div[@class='specialists_box-info']");

    /**
     * Локатор кнопки записи к врачу
     */
    private final By recordButtonLocator = By.xpath(".//a[@data-entity-type='doctor'] ");

    /**
     * Блок 'Текущие акции'
     */
    @FindBy(xpath = "//div[contains(@class,'container med-office-stock')]")
    private WebElementFacade detailPagePromotions;

    /**
     * Картинки в блоке 'Текущие акции'
     */
    @FindBys({@FindBy(xpath = "//img[contains(@class,'slider-item-link-img')]")})
    private List<WebElementFacade> promotionsImages;

    /**
     * Блок с кнопками внизу страницы
     */
    @FindBy(xpath = "//div[contains(@class,'how_prepare') and ./a]")
    private WebElementFacade detailPagePrepare;

    /**
     * Кнопки внизу страницы
     */
    @FindBys({@FindBy(xpath = "//a[@class='how_prepare-btn']")})
    private List<WebElementFacade> preparingLinks;

    /**
     * Блок с SEO на детальной странице адреса
     */
    @FindBy(xpath = "//div[contains(@class,'seo-text')]")
    private WebElementFacade detailPageSeoText;

    @FindBy(xpath = "//div/ymaps")
    private WebElementFacade mapBlock;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Клик по кнопке 'Список'
     */
    public void clickButtonList() {
        final WebElementFacade buttonSwitchList = find(buttonSwitchListLocator);
        clickOn(buttonSwitchList);
    }

    /**
     * Проверка отображения кнопок 'Список/Карта'
     */
    public void visibleButtonsListMap() {
        final WebElementFacade buttonSwitchList = find(buttonSwitchListLocator);
        assertElementIsDisplayed(buttonSwitchList, "Кнопка 'Список' не отображается");
    }

    /**
     * Проверка отображения заголовка страницы
     */
    public void visibleHeadingName() {
        assertElementIsDisplayed(headingName, "Заголовок страницы не отображается");
    }

    /**
     * Проверка отображения поисковой строки адреса или метро
     */
    public void visibleSearchBar() {
        assertElementIsDisplayed(searchBar, "Поисковая строка адреса не отображается");
    }

    /**
     * Проверка отображения иконки 'Лупа'
     */
    public void visibleSearchBarIcon() {
        assertElementIsDisplayed(searchBarIcon, "Иконка 'Лупа' в поисковой строке не отображается");
    }

    /**
     * Проверка отображения заголовка 'Города Московской области'
     */
    public void visibleHeadingRegionCities() {
        scrollTo(headingRegionCities);
        Assertions.assertThat(isElementDisplayed(headingRegionCities))
                .as("Заголовок 'Города Московской области' не отображается")
                .isTrue();
    }

    /**
     * Проверка отображения блока с городами 'Города Московской области'
     */
    public void visibleBlockRegionCities() {
        scrollTo(blockRegionCities);
        assertElementIsDisplayed(blockRegionCities, "Блок с городами 'Города Московской области' не отображается");
        assertTextIsNotBlank(blockRegionCities, "Блок с городами 'Города Московской области' не содержит текста");
    }

    /**
     * Проверка блока SEO
     */
    public void checkBlockSEO() {
        scrollTo(blockSEO);
        assertTextIsNotBlank(blockSEO, "Блок 'SEO' не отображается");
        assertElementIsDisplayed(blockSEO, "Нет текста в блоке 'SEO'");
    }

    /**
     * Ввод текста в поле поиска на странице 'Список'
     *
     * @param value Название МО
     */
    public void enterSearchMO(String value) {
        assertElementIsDisplayed(searchBar,
                "Поисковое поле на странице 'Список' не отображается");
        clickOn(searchBar);
        searchBar.sendKeys(value);
        hideKeyboard();
//        waitABit(15000);
    }

    /**
     * Нажать на крестик, чтобы очистить поле поиска на странице 'Список'
     */
    public void clearSearchMO() {
        swipeUpToElement(searchBarClear);
        clickOn(searchBarClear);
    }

    /**
     * Проверка всех видимых карточек, что в них содержатся вводимые значения
     *
     * @param value Название МО
     */
    public void checkSearchResult(String value) {
        final List<WebElementFacade> allVisibleMOCards = findAll(allVisibleMOCardsLocator);
        for (WebElementFacade element : allVisibleMOCards) {
            scrollTo(element);
            WebElementFacade heading = element.find(headingMOCard);
            WebElementFacade address = element.find(addressMOCard);
            if (heading.getText().contains(value) || address.getText().contains(value)) {
                return;
            } else {
                Assertions.assertThat(address.getText())
                        .as("Отображается карточка, которая не содержит название " + value + " в заголовке и адресе")
                        .contains(value);
            }
        }
    }

    /**
     * Проверка наличия заголовка 'Результаты поиска'
     */
    public void visibleHeadingSearchResultList() {
        Assertions.assertThat(normalize(headingSearchResultList.getText()))
                .as("Заголовок результатов поиска не содержит ожидаемого текста")
                .isEqualTo("Результаты поиска");
        assertElementIsDisplayed(headingSearchResultList, "Заголовок 'Результаты поиска' не отображается");
    }

    /**
     * Проверка наличия заголовка 'Результаты поиска'
     */
    public void visibleHeadingSearchResultMap() {
        assertElementIsDisplayed(headingSearchResultMap, "Заголовок 'Результаты поиска' не отображается");
        Assertions.assertThat(normalize(headingSearchResultMap.getText()))
                .as("Заголовок результатов поиска не содержит ожидаемого текста")
                .isEqualTo("Результаты поиска");
    }

    /**
     * Метод сверяет массив всех карточек с массивом видимых карточек
     */
    public void checkAllVisibleMOCards() {
        Assertions.assertThat(allMOCards.size())
                .as("Карточки МО не отображаются")
                .isPositive();
    }

    /**
     * Проверка всех видимых карточек, что в них содержатся вводимые значения на странице 'Карта'
     *
     * @param value Название МО
     */
    public void checkSearchResultMap(String value) {
        for (WebElementFacade element : allVisibleMOCardsMap) {
            scrollTo(element);
            WebElementFacade heading = element.find(headingMOCard);
            WebElementFacade address = element.find(addressMOCardMap);
            if (heading.getText().contains(value)) {
                return;
            } else {
                Assertions.assertThat(address.getText())
                        .as("Отображается карточка, которая не содержит название " + value + " в заголовке и адресе")
                        .contains(value);
            }
        }
    }

    /**
     * Ищем и переходим на детальную страницу указанного МО
     *
     * @param value Название МО
     */
    public void clickDetailMOPage(String value) {
        enterSearchMO(value);
        withTimeoutOf(10, ChronoUnit.SECONDS)
                .doWait()
                .until(webDriver -> !find(By.xpath("//div[contains(@class,'preload')]")).isDisplayed());
        final List<WebElementFacade> allVisibleMOCards = findAll(By.xpath("//li[@class='map-panel__result-list-item' and not(@style)]"));
        for (WebElementFacade element : allVisibleMOCards) {
            scrollTo(element);
            WebElementFacade heading = element.find(headingMOCard);
            if (heading.getText().equals(value)) {
                clickOn(heading);
                waitForLoadStarted();
                waitForLoadCompleted();
//                waitABit(5000);
                return;
            }
        }
        Assert.fail("Среди результатов поиска не найден МО " + value);
    }

    /**
     * Проверка блока 'Важное объявление'
     */
    public void visiblePageImportantAnnouncement() {
        scrollTo(detailPageImportantAnnouncement);
        assertElementIsDisplayed(detailPageImportantAnnouncement,
                "Блок 'Важное объявление' не отображается");
        assertTextIsNotBlank(detailPageImportantAnnouncement,
                "Блок 'Важное объявление' не содержит текста");

        final WebElementFacade link = detailPageImportantAnnouncement.find(detailPageImportantAnnouncementLink);
        Assertions.assertThat(link.isClickable())
                .as("Ссылка в блоке 'Важное объявление' не кликабельна")
                .isTrue();
        Assertions.assertThat(link.getAttribute("href"))
                .as("Ссылка в блоке 'Важное объявление' имеет не верный url")
                .contains("invitro.indiex.ru/store/create_order/");

        final WebElementFacade title = detailPageImportantAnnouncement.find(detailPageImportantAnnouncementTitle);
        assertElementIsDisplayed(title, "Заголовок блока 'Важное объявление' не отображается");
        assertTextIsNotBlank(title, "В заголовке блока 'Важное объявление' отсутствует текст");
    }

    /**
     * Проверка блока 'Контактная информация'
     */
    public void visiblePageContactInformation() {
        scrollTo(detailPageContactInformation);
        assertElementIsDisplayed(detailPageContactInformation,
                "Блок 'Контактная информация' не отображается");
        assertTextIsNotBlank(detailPageContactInformation,
                "Блок 'Контактная информация' не содержит текста");
        final WebElementFacade title = detailPageContactInformation.find(detailPageContactInformationTitle);
        assertElementIsDisplayed(title, "Заголовок в блоке 'Контактная информация' не отображается");
        assertTextIsNotBlank(title, "В заголовке блока 'Контактная информация' отсутствует текст");

        final List<WebElementFacade> texts = detailPageContactInformation.thenFindAll(detailPageContactInformationInfo);
        for (WebElementFacade text : texts) {
            assertElementIsDisplayed(text, "В блоке 'Контактная информация' не отображается текст");
            assertTextIsNotBlank(text, "В блоке 'Контактная информация' отсутствует текст");
        }

        Assertions.assertThat((detailPageContactInformation.find(detailPageContactInformationMetroColor)).getAttribute("style"))
                .as("Отсутствует цает ветки метро на детельной странице МО")
                .isNotEmpty();
    }

    /**
     * Проверка верхнего блока с кнопками
     *
     * @param higherButtonsList Список кнопок
     */
    public void visiblePageHigherButtons(List<String> higherButtonsList) {
        List<String> allHigherButtons = new ArrayList<>();
        for (WebElementFacade buttons : detailPageHigherButtons) {
            WebElementFacade buttonName = buttons.find(detailPageHigherButtonsName);
            assertElementIsDisplayed(buttons, "Кнопка " + buttonName.getText() + " не отображается");
            assertTextIsNotBlank(buttons, "Кнопка " + buttonName.getText() + " не содержит текста");
            allHigherButtons.add(normalize(buttonName.getText()));
        }
        Assertions.assertThat(allHigherButtons)
                .as("Названия кнопок не соответствует ожидаемому")
                .containsExactlyInAnyOrderElementsOf(higherButtonsList);
    }

    /**
     * Проверка блока 'Список услуг'
     */
    public void visiblePageListOfServices() {
        scrollTo(detailPageListOfServices);
        assertElementIsDisplayed(detailPageListOfServices,
                "Блок 'Список услуг' не отображается");

        final WebElementFacade title = detailPageListOfServices.find(detailPageListOfServicesTitle);
        assertElementIsDisplayed(title, "");
        assertTextIsNotBlank(title, "");

        final List<WebElementFacade> items = detailPageListOfServices.thenFindAll(detailPageListOfServicesItems);
        for (WebElementFacade item : items) {
            scrollTo(item);
            assertElementIsDisplayed(item, "Услуга в блоке 'Список услуг' не отображается");
            assertTextIsNotBlank(item, "Услуга в блоке 'Список услуг' не содержит текста");

            if (item.getText().contains("Взятие крови, мочи, кала")) {
                List<WebElementFacade> links = item.thenFindAll(detailPageListOfServicesLink);
                for (WebElementFacade link : links) {
                    checkLinkInAnotherWindow(link);
                }
            }
        }
    }

    /**
     * Проверка блока 'Выезд на дом'
     */
    public void visiblePageHomeVisit() {
        scrollTo(detailPageHomeVisit);
        assertElementIsDisplayed(detailPageHomeVisit, "Блок 'Выезд на дом' не отображается");
        final WebElementFacade titlePhone = detailPageHomeVisit.find(titlePhoneLocator);
        assertElementIsDisplayed(titlePhone, "Текст заголовка 'Заказать по телефону' не отображается");
        Assertions.assertThat(normalize(titlePhone.getText()))
                .as("Текст заголовка 'Заказать по телефону' пустой")
                .isEqualTo("Заказать по телефону");

        final WebElementFacade phone = detailPageHomeVisit.find(phoneLocator);
        assertElementIsDisplayed(phone, "Телефон не отображается");
        Assertions.assertThat(normalize(phone.getText()))
                .as("Текст телефона пустой")
                .isNotBlank();

        final WebElementFacade button = detailPageHomeVisit.find(buttonLocator);
        assertElementIsDisplayed(button, "Кнопка 'Собрать корзину' не отображается");
        Assertions.assertThat(button.isClickable())
                .as("Кнопка 'Собрать корзину' в блоке 'Выезд на дом' не кликабельна")
                .isTrue();
        Assertions.assertThat(button.getAttribute("href"))
                .as("Кнопка 'Собрать корзину' в блоке 'Выезд на дом' имеет не верный url")
                .contains("/analizes/for-doctors/moscow/?vnd");
    }

    /**
     * Проверка блока 'Расписание оказания услуг медофиса'
     */
    public void visiblePageWorkTime() {
        assertElementIsDisplayed(detailPageWorkTime, "Блок 'Расписание оказания услуг медофиса' не отображается");
        scrollTo(month);
        assertElementIsDisplayed(month, "Месяц не отображается");
        assertTextIsNotBlank(month, "Текст месяца пустой");
        for (WebElementFacade day : days) {
            scrollTo(day);
            assertElementIsDisplayed(day, "День не отображается");
            assertTextIsNotBlank(day, "Номер дня пустой");
        }
        for (WebElementFacade service : services) {
            scrollTo(service);
            if (!service.isDisplayed()) {
                swipeLeft();
            }
            final WebElementFacade title = service.find(titleLocator);
            assertElementIsDisplayed(title, "Заголовок услуги не отображается");
            assertTextIsNotBlank(title, "Заголовок услуги не содержит текста (пустой)");

            final WebElementFacade time = service.find(timeLocator);
            assertElementIsDisplayed(time, "Время не отображается");
            assertTextIsNotBlank(time, "Время пустое");
        }
    }

    /**
     * Проверка блока 'Как добраться'
     */
    public void visiblePageFindUs() {
        scrollTo(detailPageFindUs);
        assertElementIsDisplayed(detailPageFindUs, "Блок 'Как добраться' не отображается");

        final WebElementFacade title = detailPageFindUs.find(titleBlock);
        assertElementIsDisplayed(title, "Заголовок блока 'Как добраться' не отображается");
        assertTextIsNotBlank(title, "Заголовок блока 'Как добраться' не содержит текста");
    }

    /**
     * Проверка блока 'Фотографии офиса'
     */
    public void visiblePicturesOfOffice() {
        scrollTo(picturesOfOfficeBlock);
        assertElementIsDisplayed(picturesOfOfficeBlock, "Блок 'Фотографии офиса' не отображается");

        final WebElementFacade title = picturesOfOfficeBlock.find(titleBlock);
        assertElementIsDisplayed(title, "Заголовок блока 'Фотографии офиса' не отображается");
        assertTextIsNotBlank(title, "Заголовок блока 'Фотографии офиса' не содержит текста");

        final List<WebElementFacade> photos = findAll(picturesOfOfficePic);
        for (WebElementFacade photo : photos) {
            scrollTo(photo);
            assertIsImageOpened(photo, "Фотография медофиса не открывается");
        }
    }

    /**
     * Проверка блока 'Объявления офиса'
     */
    public void visiblePageAnnouncementBox() {
        scrollTo(detailPageAnnouncementBox);
        assertElementIsDisplayed(detailPageAnnouncementBox, "Блок 'Объявления офиса' не отображается");
        assertTextIsNotBlank(detailPageAnnouncementBox, "Блок 'Объявления офиса' пустой");

        final WebElementFacade title = detailPageAnnouncementBox.find(titleBlock);
        assertElementIsDisplayed(title, "Заголовок блока 'Объявления офиса' не отображается");
        assertTextIsNotBlank(title, "Заголовок блока 'Объявления офиса' не содержит текста");
    }

    /**
     * Проверка блока 'Специалисты'
     */
    public void visiblePageSpecialists() {
        scrollTo(detailPageSpecialists);
        assertElementIsDisplayed(detailPageSpecialists, "Блок 'Специалисты' не отображается");
        Iterator<WebElementFacade> iteratorSpecialists = specialists.iterator();
        while (iteratorSpecialists.hasNext()) {
            WebElementFacade specialist = iteratorSpecialists.next();
            scrollTo(specialist);
            final WebElementFacade photoDoctor = specialist.find(photoDoctorLocator);
            assertIsImageOpened(photoDoctor, "Изображение врача не открывается");
            assertElementIsDisplayed(photoDoctor, "Изображение врача не отображается");

            final WebElementFacade nameDoctor = specialist.find(nameDoctorLocator);
            assertElementIsDisplayed(nameDoctor, "Имя врача не отображается");
            assertTextIsNotBlank(nameDoctor, "Имя врача пустое");

            final WebElementFacade doctorSpecialization = specialist.find(doctorSpecializationLocator);
            assertElementIsDisplayed(doctorSpecialization, "Специальность врача не отображается");
            assertTextIsNotBlank(doctorSpecialization, "Специальность врача пустая");

            final WebElementFacade iconDoctorSpecialization = specialist.find(iconDoctorSpecializationLocator);
            assertElementIsDisplayed(iconDoctorSpecialization, "Специальность врача не отображается");
            assertIsImageOpened(iconDoctorSpecialization, "Изображение специальности не отображается");

            final WebElementFacade experienceHeader = specialist.find(doctorInfoLocator);
            assertElementIsDisplayed(experienceHeader, "Заголовок стажа врача не отображается");
            assertTextIsNotBlank(experienceHeader, "Заголовок стажа врача пустой");

            final WebElementFacade btnRecord = specialist.find(recordButtonLocator);
            assertElementIsDisplayed(btnRecord, "Кнопка записи не отображается");
            assertTextIsNotBlank(btnRecord, "Кнопка записи пустая");
            Assertions.assertThat(btnRecord.isClickable())
                    .as("Кнопка записи не кликабельна")
                    .isTrue();

            if (DevicePool.isIos && iteratorSpecialists.hasNext()) {
                swipe(PointOption.point(0, btnRecord.getLocation().y), PointOption.point(btnRecord.getLocation().x, btnRecord.getLocation().y));
            }
        }
    }

    /**
     * Проверка блока 'Текущие акции'
     */
    public void visiblePagePromotions() {
        scrollTo(detailPagePromotions);
        assertElementIsDisplayed(detailPagePromotions, "Блок 'Текущие акции' не отображается");

        for (WebElementFacade promotion : promotionsImages) {
            scrollTo(promotion);
            assertElementIsDisplayed(promotion.withTimeoutOf(10, ChronoUnit.SECONDS).waitUntilVisible(),
                    "Баннер акции не отображается");
            assertIsImageOpened(promotion,
                    "Баннер акции не открывается");
        }
    }

    /**
     * Проверка блока с кнопками внизу страницы
     */
    public void visiblePagePrepare() {
        scrollTo(detailPagePrepare);
        assertElementIsDisplayed(detailPagePrepare, "Блок с кнопками внизу страницы не отображается");
        for (WebElementFacade link : preparingLinks) {
            assertElementIsDisplayed(link, "Сслыка о подготовке не отображается");
            assertTextIsNotBlank(link, "Сслыка о подготовке пустая");
            checkLinkInAnotherWindow(link);
        }
    }

    /**
     * Проверка блока 'SEO'
     */
    public void visiblePageSeoText() {
        scrollTo(detailPageSeoText);
        assertElementIsDisplayed(detailPageSeoText, "Блок 'SEO' не отображается");
        assertTextIsNotBlank(detailPageSeoText, "Блок 'SEO' пустой");
    }

    public void checkMap() {
        assertElementIsDisplayed(mapBlock, "Блок с картой не отображается");
    }
}