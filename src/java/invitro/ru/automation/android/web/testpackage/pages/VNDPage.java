package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.jetbrains.annotations.NotNull;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class VNDPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Кнопка "Заказать звонок"
     */
    @FindBy(xpath = "//form[@name='SIMPLE_FORM_3']/input[contains(@class,'js')]")
    private WebElementFacade requestCall;

    /**
     * Заголовок блока 'Дополнительные возможности'
     */
    @FindBy(xpath = "(//section[@class='catalog']/div[@class='service-home-row pb0']/div/h2)[1]")
    private WebElementFacade additionalPossibilitiesHeader;

    /**
     * Список блока 'Дополнительные возможности'
     */
    @FindBys({@FindBy(xpath = "//div[@class='service-home-main__item service-home-main__item--half']")})
    private List<WebElementFacade> additionalPossibilitiesList;

    /**
     * Заголовок блока 'Как получить результат анализов'
     */
    @FindBy(xpath = "(//div[@class='service-home-column-side'])[2]")
    private WebElementFacade howToGetResultsHeader;

    /**
     * Список блока 'Как получить результат анализов'
     */
    @FindBys({@FindBy(xpath = "//div[@class='service-home-answer']")})
    private List<WebElementFacade> howToGetResultsAnswers;

    /**
     * Заголовок блока 'Стоимость вызова'
     */
    @FindBy(xpath = "(//div[@class='service-home-column-side'])[3]")
    private WebElementFacade costsTableHeader;

    /**
     * Список блока 'Стоимость вызова' (левая часть с текстом)
     */
    @FindBys({@FindBy(xpath = "//div[@class='service-home-price']//div[@class='service-home-price__left']/p")})
    private List<WebElementFacade> textTableBlock;

    /**
     * Список блока 'Стоимость вызова' (правая часть с ценой)
     */
    @FindBys({@FindBy(xpath = "//div[@class='service-home-price']//div[@class='service-home-price__right']/span")})
    private List<WebElementFacade> costsTableBlock;

    /**
     * Поле ввода названия города
     */
    @FindBy(xpath = "//input[@id='select-basket-city-input']")
    private WebElementFacade inputChangeCity;

    /**
     * Список результатов поиска города
     */
    By locatorFoundCity = By.xpath("//div[@id='eac-container-select-basket-city-input']/ul/li");

    /**
     * Заголовок блока 'Преимущества'
     */
    @FindBy(xpath = "//*[@class='service-home-row pb0']/div/h2")
    private WebElementFacade advantagesHeader;

    /**
     * Список блока 'Преимущества'
     */
    @FindBys({@FindBy(xpath = "//*[@class='service-home-main__item service-home-main__item--half']")})
    private List<WebElementFacade> advantagesItems;

    /**
     * Заголовок блока 'Стоимость выезда'
     */
    @FindBy(xpath = "//div[contains(@class,'service-home__rate')]/parent::div//h2")
    private WebElementFacade costHeader;

    /**
     * Список блока 'Стоимость выезда'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'service-home-column-main')]/div[@class='service-home__table']/div")})
    private List<WebElementFacade> costDivTable;

    /**
     * Заголовок блока 'График оказания услуг'
     */
    @FindBy(xpath = "//div[@class='schedule-slider-wrap']/parent::div//h2")
    private WebElementFacade headerSchedule;

    /**
     * Список блока 'График оказания услуг'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'service-home__schedule')]/div[@class='service-home__table']/div")})
    private List<WebElementFacade> scheduleDivTable;

    /**
     * Баннер страницы
     */
    @FindBy(xpath = "//img[@class='main-slider__img']")
    private WebElementFacade banner;

    /**
     *  Блок Заказать услуги
     */
    @FindBy(xpath = "//*[@class='service-home-about']")
    private WebElementFacade blockUnderBanner;

    /**
     * Блок с иконками под баннерром
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'active')]//div[contains(@class,'img-wrap')]")})
    private List<WebElementFacade> homeServicesBlock;

    /**
     * Заголовок блока 'Где провести осмотр ваших сотрудников'
     */
    @FindBy(xpath = "//div[@class='service-home-row pb0']/div/h2")
    private WebElementFacade headerWhereToInspect;

    /**
     * Список блока 'Где провести осмотр ваших сотрудников'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'service-home-main__items')]")})
    private List<WebElementFacade> listWhereToInspect;

    /**
     * Список блока 'Оформите заявку'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'directions--three')]/div/div")})
    private List<WebElementFacade> listSteps;

    /**
     * Блок Нужна консультация
     */
    @FindBy(xpath = "//p[@class='mb0']/parent::div")
    private WebElementFacade needConsult;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Метод проверки блока с заголовком и списком
     * @param headerXpath локатор самого заголовка блока
     * @param headerName название заголовка блока как на странице
     * @param list локатор на список, входящий в блок
     */
    public void checkBlock (WebElementFacade headerXpath, String headerName, @NotNull List<WebElementFacade> list) {
        scrollTo(headerXpath);
        assertElementIsDisplayed(headerXpath,
                "Заголовок не отображается");
        Assertions.assertThat(normalize(headerXpath.getText()))
                .as("Заголовок не соответствует ожидаемому")
                .isEqualTo(headerName);
        Assertions.assertThat(list.size())
                .as("Блок должен содержать элементы")
                .isPositive();
        for (WebElementFacade element : list) {
            scrollTo(element);
            assertElementIsDisplayed(element,
                    "Текст не отображается");
            assertTextIsNotBlank(element,
                    "Текст отсутствует");
        }
    }

    /**
     * Метод проверки блока с заголовком и списком
     * @param headerXpath локатор самого заголовка блока
     * @param headerName название заголовка блока как на странице
     */
    public void checkBlock (WebElementFacade headerXpath, String headerName) {
        scrollTo(headerXpath);
        assertElementIsDisplayed(headerXpath,
                "Заголовок не отображается");
        Assertions.assertThat(normalize(headerXpath.getText()))
                .as("Заголовок не соответствует ожидаемому")
                .isEqualTo(headerName);
    }

    /**
     * Проверка блока в списке
     * @param list список блоков, который будет проверяться (блок должен содержать иконку, заголовок и описание)
     */
    private void checkListElement(@NotNull List<WebElementFacade> list) {
        for (WebElementFacade element : list) {

        WebElementFacade subElement = element.find(By.xpath(".//img"));
        checkImageBlock(subElement,
                "Иконка");

        subElement = element.find(By.xpath(".//p"));
        checkTextBlock(subElement,
                "Описание");

        if (isElementPresent(element, By.xpath(".//span"))) {
            subElement = element.find(By.xpath(".//span"));
        } else {
            subElement = element.find(By.xpath(".//div/div"));
        }
        checkTextBlock(subElement,
                "Заголовок");
        }
    }

    /**
     * Проверка кнопки 'Заказать звонок'
     */
    public void checkRequestCall() {
        scrollTo(requestCall);
        checkButton(requestCall,
                "Кнопка 'Заказать звонок'");
    }

    /**
     * Проверка блока 'Дополнительные возможности'
     */
    public void checkBlockAdditionalPossibilities() {
        checkBlock(additionalPossibilitiesHeader,
                "Дополнительные возможности");
        checkListElement(additionalPossibilitiesList);
    }

    /**
     * Проверка блока 'Как получить результат анализов'
     */
    public void checkBlockAnalyzes() {
        checkBlock(howToGetResultsHeader,
                "Как получить результат анализов");
        checkListElement(howToGetResultsAnswers);
    }

    /**
     * Проверка блока 'Стоимость выезда'
     */
    public void checkBlockCost() {
        checkBlock(costsTableHeader,"Стоимость выезда", textTableBlock);
        for (WebElementFacade element : costsTableBlock) {
            assertElementIsDisplayed(element,
                    "Не отображается цена в одном из полей");
            Assertions.assertThat(normalize(element.getText()))
                    .as("Цена не соответствует шаблону")
                    .containsPattern("^[ \\d]* руб$");
        }
    }

    /**
     * Выбрать нужный город
     * @param city название города, который нужно выбрать
     */
    public void clickPickCity(String city) {
        clickOn(inputChangeCity);
        enterText(inputChangeCity, city);
        WebElementFacade newCity = find(locatorFoundCity);
        specialJSClick(newCity);
        waitForLoadStarted();
        waitForLoadCompleted();
    }

    /**
     * Проверка блока 'Преимущества'
     */
    public void checkAdvantages() {
        checkBlock(advantagesHeader,"Преимущества", advantagesItems);

        for (WebElementFacade element : advantagesItems) {
            checkImageBlock(element.find(By.xpath(".//img")),
                    "Изображение");
        }
    }

    /**
     * Проверка блока 'Стоимость выезда' с вариантами
     */
    public void checkCostOfDeparture() {
        checkBlock (costHeader,"Стоимость выезда",costDivTable);
    }

    /**
     * Проверка блока 'График оказания услуг'
     */
    public void checkScheduleOfServices() {
        checkBlock(headerSchedule,"График оказания услуг",scheduleDivTable);
    }

    /**
     * Открыть одну из подстраниц ВНД (ЭКГ на дому, УЗИ на дому и т.д.)
     * @param item название пункта меню для выбора подстраницы
     */
    public void clickInspectionDriversLink(String item) {
        WebElementFacade itemLink = find(By.xpath(String.format(
                "//div[@class='directions__title' and text()='%s']/../../div[@class='directions__img']/a",
                item)));
        scrollTo(itemLink);
        clickOn(itemLink);
        waitForLoadStarted();
        waitForLoadCompleted();
    }

    /**
     * Проверка отображения баннера
     */
    public void checkBannerVisible() {
        checkImageBlock(banner,
                "Баннер");
    }

    /**
     * Проверка блока под баннером
     */
    public void checkBlockUnderBanner() {
        scrollTo(blockUnderBanner);
        checkTextBlock(blockUnderBanner,
                "Блок под баннером");
    }

    /**
     * Проверка блока 'Услуги на дому'
     */
    public void checkBlockAnalyzesHome() {
        checkListElement(homeServicesBlock);
    }

    /**
     * Проверка блока 'Где провести осмотр ваших сторудников'
     */
    public void checkBlockInspection() {
        checkBlock(headerWhereToInspect,"Где провести осмотр ваших сотрудников",listWhereToInspect);
    }

    /**
     * Проверка блока 'Оформите заявку'
     */
    public void checkListSteps() {
        checkListElement(listSteps);
    }

    /**
     * Проверка блока 'Нужна консультация?'
     */
    public void checkNeedConsultBlock() {
        checkBlock(needConsult.find(By.xpath("./h2")),"Нужна консультация?");

        List<WebElementFacade> links = needConsult.thenFindAll(By.xpath(".//p/a"));

        WebElementFacade subElement = links.get(0);
        Assertions.assertThat(normalize(subElement.getAttribute("href")))
                .as("Телефон не тот, что ожидался")
                .isEqualTo("tel:+74999221887");

        subElement = links.get(1);
        Assertions.assertThat(normalize(subElement.getAttribute("href")))
                .as("Адрес электронной почты не тот, что ожидался")
                .isEqualTo("mailto:predosmotr@invitro.ru");
    }
}