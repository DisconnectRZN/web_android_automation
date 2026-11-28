package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.core.DevicePool;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;

public class SearchPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Иконка лупы в поиске
     */
    @FindBy(xpath = "//div[@id='mobile_search']")
    private WebElementFacade iconSearch;

    /**
     * Поле поиска
     */
    private final By searchInputLocator = By.xpath("//input[@name='q']");

    /**
     * Локатор кнопки 'Добавить в корзину' на странице результатов поиска
     */
    private final By addToBasketLocator = By.xpath("//a[contains(@class,'basket-analysis-item')]");

    /**
     *  Заголовок "Найдено N Анализ/Новости/Врачи/Услуги"
     */
    @FindBy(xpath = "//div[contains(@class,'search__count-results')]")
    private WebElementFacade ResultText;

    /**
     * Кнопки с результатами поиска Анализы/Новости/Врачи/Услуги
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'iwg_but_container')]/button")})
    private List<WebElementFacade> searchPageButtons;

    /**
     * Блоки с анализами результатов поиска
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'search__result iwg_container')]")})
    private List<WebElementFacade> resultAfterSearchPage;
    /**
     * Артикул блока с анализом в результатах поиска
     */
    private final By resultCode = By.xpath(".//div[contains(@class,'number')]");
    /**
     * Категория блока с анализом в результатах поиска
     */
    private final By resultCategory = By.xpath(".//div[contains(@class,'category')]");
    /**
     * Заголовок блока с анализом в результатах поиска
     */
    private final By resultTitle = By.xpath(".//a[contains(@class,'title')]");
    /**
     * Описание блока с анализом в результатах поиска
     */
    private final By resultDescription = By.xpath(".//p[contains(@class,'description')]");
    /**
     * Информация о времени, ВНД и т.д. блока с анализом в результатах поиска
     */
    private final By resultInfo = By.xpath(".//div[contains(@class,'search__result-info-item')]");
    /**
     * Иконка в информации блока с анализом в результатах поиска
     */
    private final By resultInfoIcon = By.xpath("./div[contains(@class,'icon')]");
    /**
     * Текст в информации блока с анализом в результатах поиска
     */
    private final By resultInfoText = By.xpath("./div[contains(@class,'text')]");
    /**
     * Цена в информации блока с анализом в результатах поиска
     */
    private final By resultPrice = By.xpath(".//div[contains(@class,'order-meta-price')]");
    /**
     * Кнопка 'В корзину' блока с анализом в результатах поиска
     */
    private final By resultButton = By.xpath(".//div[contains(@class,'order-meta-button')]/a");
    /**
     * Кнопка 'В корзину' после нажатия
     */
    private final By activeButton = By.xpath("./a[contains(@class,'active')]");

    /**
     * Блок пагинации
     */
    @FindBy(xpath = "//div[contains(@class,'active')]//ul[contains(@class,'search__pagination')]")
    private WebElementFacade blockPagination;
    /**
     * Активная кнопка пагинации
     */
    private final By activePagination = By.xpath(".//*[contains(@class,'active')]");

    /**
     * Блок 'Пожалуйста, оцените результат поиска'
     */
    @FindBy(xpath = "//div[contains(@class,'search__feedback')]")
    private WebElementFacade rateSearchResult;
    /**
     * Заголовок блока 'Пожалуйста, оцените результат поиска'
     */
    private final By rateTitle = By.xpath(".//div[contains(@class,'title')]");
    /**
     * Звездочки в блоке 'Пожалуйста, оцените результат поиска'
     */
    private final By rateStars = By.xpath(".//div[contains(@class,'list')]//label");

    /**
     * Поп-ап блока 'Пожалуйста, оцените результат поиска'
     */
    @FindBy(xpath = "//div[contains(@class,'user-search-feedback')]")
    private WebElementFacade ratePopUp;
    /**
     * Крестик поп-апа 'Пожалуйста, оцените результат поиска'
     */
    private final By ratePopUpClose = By.xpath(".//button[contains(@title,'Close')]"); //

    /**
     * Иконка корзины
     */
    @FindBy(xpath = "//div[@class='invitro_header-cart']")
    private WebElementFacade basketIcon;

    /**
     * Блоки с услугами
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'active')]//ul[contains(@class,'search-service-list')]/li")})
    private List<WebElementFacade> resultSearchPageService;
    /**
     * Артикул и категория в блоке с услугами
     */
    private final By serviceCodeCategory = By.xpath(".//div[contains(@class,'search-service-item__type')]/div");
    /**
     * Название услуги
     */
    private final By serviceName = By.xpath(".//h2");
    /**
     * Цена услуги
     */
    private final By servicePrice = By.xpath(".//h3");

    /**
     * Кнопки 'Записаться' в блоках с услугами
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'active')]//ul[contains(@class,'search-service-list')]/li//button")})
    private List<WebElementFacade> serviceButtons;

    /**
     * Поп-ап записи на услугу
     */
    @FindBy(xpath = "//div[contains(@class,'mfp-content')]/div")
    private WebElementFacade servicePopUp;

    /**
     * Блоки с врачами в поиске
     */
    @FindBys({@FindBy(xpath = "//li[contains(@class,'search-doctor-list')]")})
    private List<WebElementFacade> resultSearchDoctors;
    /**
     * Фото врача
     */
    private final By doctorPhoto = By.xpath(".//img");
    /**
     * Специальность врача
     */
    private final By doctorSpeciality = By.xpath(".//div[contains(@class,'positions')]/ul");
    /**
     * ФИО врача
     */
    private final By doctorName = By.xpath(".//h2");
    /**
     * Врачебный стаж
     */
    private final By doctorYears = By.xpath(".//h3[(contains(text(),'лет')) or (contains(text(),'год'))]");
    /**
     * Текст 'Врачебный стаж' и 'Первичный прием'
     */
    private final By doctorText = By.xpath("./following-sibling::p");
    /**
     * Кнопка 'Записаться'
     */
    private final By doctorButton = By.xpath(".//button");

    /**
     * Блоки с новостями в поиске
     */
    private final By resultSearchNewsLocator = By.xpath("//div[contains(@class, 'News')]" +
            "//li[contains(@class,'search-news-list')]");
    /**
     * Дата
     */
    private final By newsDate = By.xpath(".//div[contains(@class,'date')]");
    /**
     * Заголовок
     */
    private final By newsTitle = By.xpath(".//h3");
    /**
     * Описание
     */
    private final By newsDescription = By.xpath(".//div[contains(@class,'detail')]");

    /**
     * Блоки с адресами в поиске
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'iwg_wite_bg office-card')]")})
    private List<WebElementFacade> resultSearchAddresses;
    /**
     * Заголовок
     */
    private final By addressTitle = By.xpath(".//h3");

    /**
     * Адрес в блоке результата
     */
    private final By addressText = By.xpath(".//div[contains(@class,'iwg_text_2_semibold')]");

    /**
     * Блок с результатами быстрого поиска
     */
    @FindBy(xpath = "//ul[contains(@class,'side-bar__list')]")
    private WebElementFacade fastSearchBlock;
    /**
     * Список результатов быстрого поиска
     */
    private final By fastSearchResults = By.xpath("./li");


//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Очищает поле поиска
     */
    public void clearInputSearch() {
        find(searchInputLocator).clear();
    }

    /**
     * Клик по кнопке "Добавить в корзину"
     */
    public void clickPutInBasket() {
        final List<WebElementFacade> all = findAll(addToBasketLocator);
        Assertions.assertThat(all.size())
                .as("Результатов поиска нет")
                .isPositive();
        all.get(0).click();
    }

    /**
     * Клик по иконке лупы
     */
    public void clickLensToOpenSearch() {
        assertElementIsDisplayed(iconSearch,
                "Иконка лупы не отображается");
        clickOn(iconSearch);
    }

    /**
     * Проверка на доступность строки поиска
     */
    public void checkSearchInput() {
        assertElementIsDisplayed(find(searchInputLocator),
                "Строка поиска не отображается");
    }

    /**
     * Ввести значения в поиск и искать
     * @param search вводимые значения в поиск
     */
    public void searchValue(String search) {
        final WebElementFacade searchInput = find(searchInputLocator);
        clickOn(searchInput);
        searchInput.sendKeys(search);
        if (DevicePool.isAndroid) {
            searchInput.sendKeys(Keys.ENTER);
        }
        if (DevicePool.isIos) {
            doInAppContext(driver -> {
                AppiumDriver<MobileElement> mobileAppiumDriver = getMobileAppiumDriver();
                MobileElement searchInputMobile = mobileAppiumDriver.findElement(By.xpath("//XCUIElementTypeTextField[@value='" + search + "']"));
                searchInputMobile.click();
                mobileAppiumDriver.findElementByAccessibilityId("Go").click();
            });
        }
        waitForLoadStarted();
        waitForLoadCompleted();
    }

    /**
     * Ввести значения в поиск
     * @param search вводимый текст в поиск
     */
    public void sendValue(String search) {
        Actions actions = new Actions(getDriver());
        final WebElementFacade searchInput = find(searchInputLocator);
//        actions.click(searchInput).pause(1000).sendKeys(search).pause(2000).perform();
        clickOn(searchInput);
        searchInput.sendKeys(search);
    }

    /**
     * Проверка быстрого поиска
     */
    public void checkFastSearch() {
        assertElementIsDisplayed(fastSearchBlock,
                "Блок с результатами быстрого поиска не отображается");
        List<WebElementFacade> results = fastSearchBlock.thenFindAll(fastSearchResults);
        if (results.size() > 0) {
            for (WebElementFacade result : results) {
                checkTextBlock(result,
                        "Один из пунктов результатов быстрого поиска");
            }
        } else {
            Assert.fail("В результатах быстрого поиска нет списка результатов");
        }
    }

    /**
     * Проверка отображения блока "Найдено" на странице результатов поиска
     */
    public void checkResultText() {
        checkTextBlock(ResultText,
                "Заголовок с текстом 'Найдено'");
    }

    /**
     * Проверка кнопки вверху поиска и клик по ней
     * @param name название кнопки
     */
    public void checkSearchPageButton(String name) {
        scrollTo(find(searchInputLocator));
        withTimeoutOf(5, ChronoUnit.SECONDS)
                .waitForCondition()
                .until(driver -> !find(By.xpath("//div[contains(@class,'tab_') and contains(@class, 'active')]")).getText().isEmpty());
        if (searchPageButtons.size() > 0) {
            for (WebElementFacade button : searchPageButtons) {
                if (button.getText().contains(name)) {
                    assertElementIsDisplayed(button,
                            "Кнопка '" + name + "' не отображается");
                    assertTextIsNotBlank(button,
                            "Кнопка '" + name + "' не содержит текста");
                    if (!button.getAttribute("class").contains("active")) {
                        clickOn(button);
                        withTimeoutOf(3, ChronoUnit.SECONDS)
                                .waitForCondition()
                                .withMessage("После клика кнопка не стала активной")
                                .until(ExpectedConditions.attributeContains(button, "class", "_active"));
                    }
                    return;
                }
            }
            Assertions.fail("Отсутствует кнопка '" + name + "' в результатах поиска");
        } else {
            Assertions.fail("Не найдены кнопки с результатами на странице поиска");
        }
    }

    /**
     * Проверка на отображение блоков результата поиска содержащие анализы
     */
    public void checkResultsSearchPage() {
        if (resultAfterSearchPage.size() > 0) {
            for (WebElementFacade result : resultAfterSearchPage) {
                scrollTo(result);
                checkTextBlock(result.find(resultCode),
                        "Артикул в блоке результата");
                checkTextBlock(result.find(resultCategory),
                        "Категория в блоке результата");
                checkTextBlock(result.find(resultTitle),
                        "Заголовок в блоке результата");

                List<WebElementFacade> info = result.thenFindAll(resultInfo); // Информация по срокам готовности и т.д.
                for (WebElementFacade infoCheck : info) {
                    assertElementIsDisplayed(infoCheck.find(resultInfoIcon),
                            "Иконка в информации не отображается");
                    checkTextBlock(infoCheck.find(resultInfoText),
                            "Текст в информации");
                }
                checkTextBlock(result.find(resultPrice),
                        "Цена в блоке результата");
                checkButton(result.find(resultButton),
                        "Кнопка 'В корзину' в блоке результата");
            }
        } else {
            Assertions.fail("Не найдены результаты на странице поиска");
        }
        if (resultAfterSearchPage.size() == 10) {
            assertElementIsDisplayed(blockPagination,
                    "Пагинация на странице не отображается");
            Assertions.assertThat(blockPagination.find(activePagination).getText()) // Проверяем что активна первая кнопка пагинации
                    .as("Активна не первая кнопка пагинации")
                    .contains("1");
        }
    }

    /**
     * Проверка наличия хотя бы одного правильного результата по запросу в анализах
     * @param text текст запроса
     */
    public void checkResultAfterSearchPage(String text) {
        for (WebElementFacade result : resultAfterSearchPage) {
            scrollTo(result);
            String newText = text.replaceAll(".$", "");
            // Находим совпадения
            if (normalize(result.find(resultCode).getText()).contains(newText)) { // Артикул
                return;
            }
            if (normalize(result.find(resultCategory).getText()).contains(newText)) { // Категория
                return;
            }
            if (normalize(result.find(resultTitle).getText()).contains(newText)) { // Заголовок
                return;
            }
            if (normalize(result.find(resultDescription).getText()).contains(newText)) { // Описание
                return;
            }
        }
        Assertions.fail("Не найдено совпадений по запросу");
    }

    /**
     * Проверка наличия хотя бы одного правильного результата по запросу в услугах
     * @param text текст запроса
     */
    public void checkResultService(String text) {
        for (WebElementFacade resultService : resultSearchPageService) {
            scrollTo(resultService);
            String newText = text.replaceAll(".$", "");
            // Находим совпадения
            if (normalize(resultService.find(serviceCodeCategory).getText()).contains(newText)) { // Артикул и категория услуги
                return;
            }
            if (normalize(resultService.find(serviceName).getText()).contains(newText)) { // Название услуги
                return;
            }
            if (normalize(resultService.find(servicePrice).getText()).contains(newText)) { // Цена услуги
                return;
            }
        }
        Assertions.fail("Не найдено совпадений по запросу");
    }

    /**
     * Проверка поп-апа одной из услуг
     */
    public void checkResultServicePopUp() {
        if (serviceButtons.size() > 0) {
            randomClick(serviceButtons);
            assertElementIsDisplayed(servicePopUp,
                    "Поп-ап записи на услугу не открылся");
        } else {
            Assert.fail("В услугах нет ни одной кнопки записи");
        }
    }

    /**
     * Проверка отображения блока 'Пожалуйста, оцените результат поиска'
     */
    public void checkRateSearchResult() {
        scrollTo(rateSearchResult);
        assertElementIsDisplayed(rateSearchResult,
                "Блок 'Пожалуйста, оцените результат поиска' не отображается");
        checkTextBlock(rateSearchResult.find(rateTitle),
                "Заголовок блока 'Пожалуйста, оцените результат поиска'");

        List<WebElementFacade> stars = rateSearchResult.thenFindAll(rateStars);
        randomClick(stars);
        assertElementIsDisplayed(ratePopUp,
                "Поп-ап оценки результата поиска не открылся");
        actionClick(ratePopUp.find(ratePopUpClose));
    }

    /**
     * Проверка добавления продукта в корзину
     */
    public void checkAddBasket() {
        scrollTo(iconSearch);
        // Кликаем на кнопку 'В корзину' у случайного результата
        int random_number = new Random().nextInt(resultAfterSearchPage.size());
        WebElementFacade blockResult = resultAfterSearchPage.get(random_number);
        scrollTo(blockResult);
        WebElementFacade button = blockResult.find(resultButton);
        button.click();
        withTimeoutOf(2, ChronoUnit.SECONDS)
                .waitForCondition()
                .withMessage("Кнопка добавления в корзину не стала активна после нажатия")
                .until(driver -> button.getAttribute("class").contains("active"));
        // Проверяем что иконка с корзиной появилась
        Assertions.assertThat(isElementDisplayed(basketIcon))
                .as("Иконка корзины не отображается после добавления продукта в корзину")
                .isTrue();
    }

    /**
     * Проверка блоков врачей в поиске
     */
    public void checkResultsSearchPageDoctors() {
        for (WebElementFacade resultNews : resultSearchDoctors) {
            scrollTo(resultNews);
            WebElementFacade name = resultNews.find(doctorName); // ФИО врача
            checkButton(name,
                    "ФИО врача");
            String nameText = name.getText();
            checkImageBlock(resultNews.find(doctorPhoto),
                    "Фото врача " + nameText);
            checkTextBlock(resultNews.find(doctorSpeciality),
                    "Специальность врача " + nameText);
            WebElementFacade years = resultNews.find(doctorYears); // Врачебный стаж врача
            checkTextBlock(years,
                    "Врачебный стаж врача " + nameText);
            checkTextBlock(years.find(doctorText),
                    "Текст 'Врачебный стаж' врача " + nameText);
            checkButton(resultNews.find(doctorButton),
                    "Кнопка 'Записаться' у врача " + nameText);
        }
        if (resultSearchDoctors.size() == 12) {
            assertElementIsDisplayed(blockPagination,
                    "Не отображается пагинация на странице");
            // Проверяем что активна первая кнопка пагинации
            Assertions.assertThat(blockPagination.find(activePagination).getText())
                    .as("Активна не первая кнопка пагинации")
                    .contains("1");
        }
    }

    /**
     * Проверка наличия хотя бы одного правильного результата
     * @param text текст запроса
     */
    public void checkResultDoctors(String text) {
        for (WebElementFacade block : resultSearchDoctors) {
            String speciality = normalize(block.find(doctorSpeciality).getText()); // Специальность врача
            if (speciality.contains(text)) {
                return;
            }
        }
        Assertions.fail("Не найдено совпадений по запросу");
    }

    /**
     * Проверка отображения поп-апа после клика на кнопку 'Записаться'
     */
    public void checkResultDoctorPopUp() {
        if (serviceButtons.size() > 0) {
            randomClick(serviceButtons);
            assertElementIsDisplayed(servicePopUp,
                    "Поп-ап записи к врачу не открылся");
        } else {
            Assert.fail("Во врачах нет ни одной кнопки записи");
        }
    }

    /**
     * Проверка блоков с новостями в поиске
     */
    public void checkResultsSearchPageNews() {
        final List<WebElementFacade> resultSearchNews = findAll(resultSearchNewsLocator);
        for (WebElementFacade resultNews : resultSearchNews) {
            scrollTo(resultNews);
            checkTextBlock(resultNews.find(newsDate),
                    "Дата у одной из новостей");
            checkTextBlock(resultNews.find(newsTitle),
                    "Заголовок у одной из новостей");
            checkTextBlock(resultNews.find(newsDescription),
                    "Описание у одной из новостей");
        }
        if (resultSearchNews.size() >= 5) {
            assertElementIsDisplayed(blockPagination,
                    "Не отображается пагинация на странице");
            // Проверяем что активна первая кнопка пагинации
            Assertions.assertThat(blockPagination.find(activePagination).getText())
                    .as("Активна не первая кнопка пагинации")
                    .contains("1");
        }
    }

    /**
     * Проверяем наличие хотя бы одного правильного результата
     * @param text текст запроса
     */
    public void checkResultNews(String text) {
        final List<WebElementFacade> resultSearchNews = findAll(resultSearchNewsLocator);
        for (WebElementFacade resultNews : resultSearchNews) {
            scrollTo(resultNews);
            String newText = text.replaceAll(".$", "");
            // Находим совпадения
            if (normalize(resultNews.find(newsTitle).getText()).contains(newText)) { // Заголовок
                return;
            }
            if (normalize(resultNews.find(newsDescription).getText()).contains(newText)) { // Описание
                return;
            }
        }
        Assertions.fail("Не найдено совпадений по запросу");
    }

    /**
     * Проверка результатов поиска по адресам
     */
    public void checkResultsSearchPageAddresses() {
        for (WebElementFacade resultAddress : resultSearchAddresses) {
            scrollTo(resultAddress);
            checkTextBlock(resultAddress.find(addressTitle),
                    "Заголовок результата поиска по адресам");
            checkTextBlock(resultAddress.find(addressText),
                    "Адрес результата поиска по адресам");
        }
    }

    /**
     * Проверяем наличие хотя бы одного правильного результата
     * @param text текст запроса
     */
    public void checkResultAddresses(String text) {
        for (WebElementFacade resultAddress : resultSearchAddresses) {
            scrollTo(resultAddress);
            // Находим совпадения
            if (normalize(resultAddress.find(addressTitle).getText()).contains(text)) { // Заголовок
                return;
            }
            if (normalize(resultAddress.find(addressText).getText()).contains(text)) { // Описание
                return;
            }
        }
        Assertions.fail("Не найдено совпадений по запросу");
    }
}