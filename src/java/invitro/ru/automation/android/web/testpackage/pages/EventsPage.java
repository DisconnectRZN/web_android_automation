package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.core.DevicePool;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.jetbrains.annotations.NotNull;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;
import java.util.Random;

public class EventsPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Блок "Мероприятия"
     */
    @FindBy(xpath = "//section[contains(@class,'side-slider--blocks-lg')]")
    private WebElementFacade activityBlock;

    /**
     * Стрелка вправо
     */
    private final By activityNextArrow = By.xpath(".//div[contains(@class,'side-nav__btn--next')]");

    /**
     * Блок событий
     */
    @FindBys({@FindBy(xpath = "//div[@class='eventDate']")})
    private List<WebElementFacade> events;

    /**
     * Локатор дня и месяца мероприятия
     */
    private final By dateEventLocator = By.xpath(".//div[contains(@class,'eventDate__header-date')]");

    /**
     * Локатор года мероприятия
     */
    private final By yearEventLocator = By.xpath(".//span[contains(@class,'eventDate__about')]");

    /**
     * Локатор заголовка мероприятия
     */
    private final By headerEventLocator = By.xpath(".//a[contains(@class,'eventDate__title')]");

    /**
     * Локатор заголовка мероприятия на странице 'Мероприятия'
     */
    @FindBy(xpath = "//div[contains(@class,'title-block')]")
    private WebElementFacade headerEvent;

    /**
     * Кнопка "Все мероприятия"
     */
    private final By buttonAllActivity = By.xpath(".//a[contains(@class,'btn')]");

    /**
     * Локатор кнопки 'Фильтр'
     */
    @FindBy(xpath = "//button[contains(@class,'events-filter__btn')]")
    private WebElementFacade filterButton;

    /**
     * Локатор формы фильтра
     */
    @FindBy(xpath = "//div[@class='events-filter-settings']")
    private WebElementFacade filterFormLocator;

    /**
     * Чек-боксы фильтра
     */
    @FindBys({@FindBy(xpath = "//div[@class='iwg_checkbox_switch']")})
    private List<WebElementFacade> checkBoxForm;

    /**
     * Локатор списка событий
     */
    @FindBys({@FindBy(xpath = "//div[@class='eventDate']")})
    private List<WebElementFacade> eventBlocksLocator;

    /**
     * Локатор даты события
     */
    private final By dateLocator = By.xpath(".//span[contains(@class,'eventDate__date')]");

    /**
     * Локатор блока 'Для кого?'
     */
    private final By forWhoLocator = By.xpath(".//span[@class='eventDate__for-who']");

    /**
     * Локатор типа мероприятия (онлайн)
     */
    private final By eventTypeOnline = By.xpath(".//div[contains(@class,'type-online')]");

    /**
     * Локатор типа мероприятия (очно)
     */
    private final By eventTypeFullTime = By.xpath(".//div[contains(@class,'type-person')]");


    /**
     * Локатор названия мероприятия
     */
    private final By nameLocator = By.xpath(".//a[@class='eventDate__title']");

    /**
     * Локатор кнопки 'Подробнее'
     */
    private final By moreLinkLocator = By.xpath(".//a[@class='eventDate__link']");

    /**
     * Локатор не найденных событий
     */
    @FindBy(xpath = "//div[@class='eventDate-block-error']/span")
    private WebElementFacade eventsNotFoundLocator;

    /**
     * Значение 'Для кого' на детальной странице мероприятия
     */
    @FindBy(xpath = "//div[contains(@class, 'main')]//span[@class='info-block__value']")
    private WebElementFacade whoValue;

    /**
     * Локатор инпута чекбокса
     */
    private final By inputLocator = By.xpath("../../div/input");

    /**
     * Список чекбоксов "Для кого?"
     */
    @FindBys({@FindBy(xpath = "//label[contains(@for, 'who')]/span[not(@class)]")})
    private List<WebElementFacade> who;

    /**
     * Список чекбоксов "Тип мероприятия"
     */
    @FindBys({@FindBy(xpath = "//label[contains(@for, 'type')]/span[not(@class)]")})
    private List<WebElementFacade> types;

    /**
     * Список чекбоксов "Организатор"
     */
    @FindBys({@FindBy(xpath = "//label[contains(@for, 'organazer')]/span[not(@class)]")})
    private List<WebElementFacade> organizers;

    /**
     * Отображаемый выпадающий список городов
     */
    @FindBy(xpath = "//div[@class='events-filter__city-select form__select']")
    private WebElementFacade displayedSelect;

    /**
     * Города в выпадающем списке
     */
    @FindBys({@FindBy(xpath = "//ul[contains(@class, 'ss__list scroll-content')]/li[@class='ss__item']")})
    private List<WebElementFacade> citiesInSelect;

    /**
     * Локатор инпута даты начала
     */
    @FindBy(xpath = "//input[@name='arrFilter_pf[EVENT_DATE][START]']")
    private WebElementFacade inputStart;

    /**
     * Локатор инпута даты окончания
     */
    @FindBy(xpath = "//input[@name='arrFilter_pf[EVENT_DATE][END]']")
    private WebElementFacade inputEnd;

    /**
     * Значение введённой даты (записывается в спан, проверка идёт по спану)
     */
    private final By valueDate = By.xpath("./../span");

    /**
     * Кнопка установить фильтр
     */
    @FindBy(xpath = "//input[contains(@class, 'themes') and @name='set_filter']")
    private WebElementFacade setFilterButton;

    /**
     * Текст на странице
     */
    private final By textInfoPageLocator = By.xpath("//div[contains(@class,'article') and not(contains(@class, 'tab'))]");

    /**
     * Заголовок 'Для кого' на детальной странице мероприятия
     */
    @FindBy(xpath = "//div[contains(@class, 'main')]//span[@class='info-block__title']")
    private WebElementFacade whoTitle;

    /**
     * Информационные блоки на детальной странице мероприятия
     */
    @FindBys({@FindBy(xpath = "//div[@class='info-block__inner']/div/span")})
    private List<WebElementFacade> infoBlocks;

    /**
     * Заголовок на детальной странице мероприятия
     */
    @FindBy(xpath = "//h1")
    private WebElementFacade detailPageTitle;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка блока 'Мероприятия'
     */
    public void checkEvents() {
//        if (getDriver().getCurrentUrl().contains("news")) {
//            scrollTo(activityBlock.find(By.xpath("./following::div")));
//        } else {
            scrollTo(activityBlock);
//        }
        WebElementFacade nextArrow = activityBlock.find(activityNextArrow);
        for (WebElementFacade event : events) {
            scrollTo(event);
            final WebElementFacade dateEvent = event.find(dateEventLocator);
            assertElementIsDisplayed(dateEvent,
                    "Дата мероприятия не отображается");
            Assertions.assertThat(normalize(dateEvent.getText()))
                    .as("Блок не содержит даты мероприятия")
                    .containsPattern("^\\d{2} */ *\\d{2}$");

            final WebElementFacade yearEvent = event.find(yearEventLocator);
            assertElementIsDisplayed(yearEvent,
                    "Год мероприятия не отображается");
            Assertions.assertThat(normalize(yearEvent.getText()))
                    .as("Блок не содержит года мероприятия")
                    .containsPattern("^\\d{4}$");

            checkTextBlock(event.find(headerEventLocator),"Заголовок мероприятия");

            if (!nextArrow.getAttribute("class").contains("slick-disabled")) {
                clickOn(nextArrow);
                waitEndSlidingRight(event.find(By.xpath("./ancestor::div[@class='slick-list draggable']")),event);
            }
        }
    }

    /**
     * Проверка отсутствия блока 'Мероприятия'
     */
    public void checkMissingEvents() {
        Assertions.assertThat(isElementPresent(By.xpath("//section[contains(@class,'side-slider--blocks-lg')]"))
                && isElementDisplayed(activityBlock))
                .as("Блок 'Мероприятия' отображается, хотя мероприятий нет")
                .isFalse();
    }


    /**
     * Открытие страницы 'Мероприятия'
     */
    public void openEventsPage() {
//        waitABit(5000);
        WebElementFacade headerActivity = activityBlock.find(buttonAllActivity);
        scrollTo(headerActivity);
        clickOn(headerActivity);
        waitForLoadCompleted();
        Assertions.assertThat(waitLoading(headerEvent, 30) && waitLoading(filterButton, 30))
                .as("Страница 'Мероприятия' не загрузилась")
                .isTrue();
    }

    /**
     * Открыть фильтр событий
     */
    public void openFilterEvents() {
        scrollTo(filterButton);
        checkTextBlock(filterButton,"Кнопка фильтра");
        clickOn(filterButton);
        Assertions.assertThat(waitLoading(filterFormLocator, 10))
                .as("Форма не раскрылась после нажатия на кнопку 'Фильтр'")
                .isTrue();
        for (WebElementFacade checkBox : checkBoxForm) {
            Assertions.assertThat(waitLoading(checkBox, 10))
                    .as("Чек-бокс в фильтре не отображается")
                    .isTrue();
        }
    }

    /**
     * Проверить отображение всех событий
     */
    public void checkEventBlocks() {
        if (!eventBlocksLocator.isEmpty()) {
            for (WebElementFacade eventBlock : eventBlocksLocator) {
                scrollTo(eventBlock);
                assertElementIsDisplayed(eventBlock,
                        "Блок мероприятия не отображается");

                final List<WebElementFacade> dates = eventBlock.thenFindAll(dateLocator);
                String date = normalize(dates.get(0).getText() + dates.get(1).getText());
                Assertions.assertThat(date)
                        .as("Дата не соответствует шаблону")
                        .containsPattern("^\\d{2}[А-Яа-яA-Za-z]* \\d{4}$");

                checkTextBlock(eventBlock.find(forWhoLocator),"Блок 'Для кого'");

                if (isElementPresent(eventBlock, eventTypeOnline)) {
                    checkTextBlock(eventBlock.find(eventTypeOnline),
                            "Обозначение типа мероприятия 'Онлайн'");
                } else {
                    checkTextBlock(eventBlock.find(eventTypeFullTime),
                            "Обозначение типа мероприятия 'Очно'");
                }

                checkTextBlock(eventBlock.find(nameLocator),"Блок названия мероприятия");
                checkTextBlock(eventBlock.find(moreLinkLocator),"Кнопка 'Подробнее'");
            }
        } else {
            scrollTo(eventsNotFoundLocator);
            checkTextBlock(eventsNotFoundLocator,"Строка о ненайденных мероприятиях");
        }
    }

    /**
     * Открывает рандомное мероприятие
     */
    public boolean openRndEvent() {
        if (eventBlocksLocator.size()>0) {
            final Random rnd = new Random();
            WebElementFacade rndEvent = eventBlocksLocator
                    .get(rnd.nextInt(eventBlocksLocator.size()))
                    .find(moreLinkLocator);
            scrollTo(rndEvent);
            jsClick(rndEvent);
            waitLoading(whoValue,60);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Выбрать 'Для кого?' по значению в фильтре событий
     * @param who значение поля "Для кого?", которое будет искаться и по которому будет произведён
     * клик в фильтре (На момент написания данного метода доступно 2 значения - "Медицинский
     * работник" и "Клиент")
     */
    public void pressInWho(String who) {
        selectCheckbox(who, this.who, "Пункт в блоке 'Для кого?'");
    }

    /**
     * Выбрать 'Тип мероприятия' по значению в фильтре событий
     * @param full значение поля "Тип мероприятия", которое будет искаться и по которому будет
     * произведён клик в фильтре (На момент написания данного метода доступно 2 значения - "Очно" и
     * "Онлайн")
     */
    public void selectFull(String full) {
        selectCheckbox(full, types, "Пункт в блоке 'Тип мероприятия'");
    }

    /**
     * Выбрать 'Организатор' по значению в фильтре событий
     * @param organizer значение поля "Организатор", которое будет искаться и по которому будет
     * произведён клик в фильтре (На момент написания данного метода доступно 2 значения -"ИНВИТРО"
     * и "Сторонние организаторы")
     */
    public void selectOrganizer(String organizer) {
        selectCheckbox(organizer, organizers, "Пункт в блоке 'Организатор'");
    }

    /**
     * Выбрать и проверить город в выпадающем списке
     * @param city значение города для поиска в выпадающем списке
     */
    public void selectCity(String city) {
        checkUnusualSelect(displayedSelect, citiesInSelect, city);
        scrollTo(filterButton);
    }

    /**
     * Ввод даты начала в поле фильтра
     * @param dateOver дата, которая вводится и проверяется
     */
    public void inputDateOver(String dateOver) {
        inputEnter(dateOver, inputStart);

        if(DevicePool.isAndroid) {
            inputStart.sendKeys(Keys.ENTER);
        }
        if (DevicePool.isIos) {
            inputEnd.click();
        }

        Assertions.assertThat(normalize(inputStart.find(valueDate).getText()))
                .as("Введёная дата не верная")
                .isEqualTo(normalize(dateOver));
    }

    /**
     * Ввод и проверка даты окончания
     * @param dateEnd дата окончания, которая вводится и проверяется
     */
    public void inputDateEnd(String dateEnd) {
        inputEnter(dateEnd, inputEnd);

        if(DevicePool.isAndroid) {
            inputEnd.sendKeys(Keys.ENTER);
        }
        if (DevicePool.isIos) {
            inputStart.click();
        }
        Assertions.assertThat(normalize(inputEnd.find(valueDate).getText()))
                .as("Введёная дата не верная")
                .isEqualTo(normalize(dateEnd));
    }

    /**
     * Проверка ввода даты
     * Используется в inputDateEnd() и inputDateOver()
     *
     * @param date  дата, которая должна быть введена
     * @param input локатор инпута, в которую будем вводить дату
     */
    private void inputEnter(@NotNull String date, WebElementFacade input) {
        assertElementIsDisplayed(input,
                "Элемент ввода даты не отображается");
        scrollTo(input);
        // Так как 'input' совмещен со 'span', дата корректно не вводится
        // Предварительно производится клик на 'span', после чего корректно вводятся символы
        clickOn(input.find(By.xpath("./following-sibling::span")));
//        waitABit(2000);
        for (char ch : date.toCharArray()) {
            input.sendKeys(String.valueOf(ch));
        }
    }

    /**
     * Кликнуть кнопку 'Показать' в фильтре
     */
    public void setFilterButton() {
        assertElementIsDisplayed(setFilterButton,
                "Кнопка 'Показать' не отображается");
        clickOn(setFilterButton);
//        waitABit(5000);
    }

    /**
     * Кликнуть и проверить один из чекбоксов фильтра
     * @param itemTxt Текст чекбокса
     * @param elements Элементы в группе чекбоксов
     * @param text Начало текста ошибки
     */
    private void selectCheckbox(String itemTxt, List<WebElementFacade> elements, String text) {
        for (WebElementFacade element : elements) {
            checkTextBlock(element, text);
            if (normalize(element.getText()).equals(itemTxt)) {
                scrollTo(element);
                clickOn(element);
                Assertions.assertThat(element.find(inputLocator).getAttribute("disabled"))
                        .as("Не кликнулось по чекбоксу")
                        .isNull();
                return;
            }
        }
    }

    /**
     * Проверка заголовка на детальной странице мероприятия
     */
    public void checkTitle() {
        checkTextBlock(detailPageTitle,"Заголовок на детальной странице мероприятия");
    }

    /**
     * Проверка текста на странице
     */
    public void checkArticleOnPage() {
        checkTextBlock(find(textInfoPageLocator),"Информация на детальной странице мероприятия");
    }

    /**
     * Проверить Блок 'Для кого' в детальной странице мероприятия
     */
    public void checkWhoBlock() {
        checkTextBlock(whoTitle,"Заголовок 'Для кого'");
        checkTextBlock(whoValue,"Блок 'Для кого'");
    }

    /**
     * Проверить блок с информацией в детальной странице мероприятия
     */
    public void checkInfo() {
        for (WebElementFacade info : infoBlocks) {
            checkTextBlock(info,"Один из пунктов с информацией");
        }
    }
}
