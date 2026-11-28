package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.jetbrains.annotations.NotNull;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CheckupPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Иконки пунктов меню
     */
    @FindBys({@FindBy(xpath = "//ul[@class='side-bar__list']//img")})
    private List<WebElementFacade> menuIconsCheckup;//Иконки меню раздела Комплексные обследования

    /**
     * Локатор баннеров на странице списка чекапов
     */
    private final By bannersCheckup = By.xpath("//img[contains(@class, 'main-slider__img small') and contains(@class, 'mobile')]");

    /**
     * Локатор кнопок переключения банеров чекапов
     */
    private final By selectCheckup = By.xpath("//div[@class='main-slider__dots']//button");

    /**
     * Локатор для проверки скрытости банера
     */
    private final By checkupHideElement =
            By.xpath("./ancestor::div[@class='slick-slide' or contains(@class,'slick-slide ')]");

    /**
     * Локатор списка чекапов на странице
     */
    private final By checkupDescriptionsPath = By.xpath("//div[@class='pagination-items']/div");

    /**
     * Локатор заголовка чекапа
     */
    private final By checkupHeaderPath = By.xpath(".//a[@class='result-item__title']");

    /**
     * Локатор числовой информации чекапа
     */
    private final By checkupResultNumbersPath = By.xpath(
            ".//div[@class='checkup-result__info']/div/div[@class='checkup-result__info-number']");

    /**
     * Локатор текстовой информации у чекапа
     */
    private final By checkupInfoTextLocator = By.xpath(
            ".//div[@class='checkup-result__info']/div/div[@class='checkup-result__info-text']");

    /**
     * Локатор стоимости чекапа
     */
    private final By checkupPricePath = By.xpath(".//span[@class='result-item__price']"); //Цена чекапа

    /**
     * Локатор кнопок записаться у чекапов
     */
    private final By checkupButtonPath = By.xpath(".//a[@class='btn-icon']"); //Кнопка Записаться чекапа

    /**
     * Кнопка записаться на детальной странице чекапа
     */
    @FindBy(xpath = "//div[@class='info-block__section--total']//button")
    private WebElementFacade buttonMakeAppointmentCheckup;

    /**
     * Форма записи на чекап
     */
    @FindBys({@FindBy(xpath = "//form[@id='requestCheckup']/div[@class='form__row']/div/input")})
    private List<WebElementFacade> mandatoryInputs;

    /**
     * Заголовок на форме записи
     */
    @FindBy(xpath = "//div[@class='popup-block popup-block--pb70']//div[@class='h2']")
    private WebElementFacade headerRecordToCheckup;

    /**
     * Кнопка записи на чекап
     */
    @FindBy(xpath = "//div[@class='popup-block popup-block--pb70']//input[@type='submit']")
    private WebElementFacade buttonRecordToCheckup;

    /**
     * Информационный блок чекапа
     */
    @FindBy(xpath = "//div[@class='article__slider']")////информационный блок чекапа
    private WebElementFacade infoBlockCheckup;

    /**
     * Заголовок информации на детальной странице
     */
    @FindBys({@FindBy(xpath = "//div[@class='info-block__inner']/div/span[@class='info-block__title']")})
    private List<WebElementFacade> headersInfoBlockCheckup;

    /**
     * Информация на детальной странице чекапа
     */
    @FindBys({@FindBy(xpath = "//div[@class='info-block__inner']/div/span[@class='info-block__span']")})
    private List<WebElementFacade> headerTextsInfoBlockCheckup;

    /**
     * Кнопка вправо на детальной странице чекапа
     */
    @FindBy(xpath = "//button[@aria-label='Next']")
    private WebElementFacade buttonNextTab;

    /**
     * Локатор заголовка вкладки на детальной странице чекапа
     */
    private final By tabTextCheckupLocator = By.xpath("//div[contains(@class,'slick-slide') and @aria-hidden='false']/div[1]//*[@class='article__slider-title']");

    /**
     * Локатор первого уровня пунктов меню
     */
    private final By firstLevelCheckupPath = By.xpath("//ul[@class='side-bar__list']/li");

    /**
     * Локатор второго уровня пунктов меню
     */
    private final By secondLevelCheckupPath = By.xpath(".//ul[@class='side-bar-second__list']//li//a");

    /**
     * Список ссылок чекапов
     */
    @FindBys({@FindBy(xpath = "//a[@class='result-item__title']")})
    private List<WebElementFacade> allCheckupsOnPage;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка отображение иконок в блоке меню
     */
    public void checkVisibleIconsInMenu() {
        Assertions.assertThat(menuIconsCheckup.size())
                .as("Количество иконок должно быть равно 2")
                .isEqualTo(2);

        for (WebElementFacade element : menuIconsCheckup) {
            checkImageBlock(element,
                    "Иконка пункта меню");
        }
    }

    /**
     * Проверка отображение баннеров
     */
    public void checkVisibleCheckupBanner() {
        List<WebElementFacade> checkupBanners = findAll(bannersCheckup);
        for (WebElementFacade element : checkupBanners) {
            assertIsImageOpened(element,
                    "Баннер не отображается");
        }
    }

    /**
     * Клик на баннеры и проверка ошибки 404
     */
    public void pressBannerAndWaiting404() {
        List<WebElementFacade> checkupBanners = findAll(bannersCheckup);
        List<WebElementFacade> checkupButtons = findAll(selectCheckup);
        Assertions.assertThat(checkupBanners.size())
                .as("Количество баннеров не равно количеству кнопок")
                .isEqualTo(checkupButtons.size());

        for (int i = 1; i < checkupButtons.size(); i++) {
            final WebElementFacade banner = checkupBanners.get(i);
            scrollTo(banner);
            checkupButtons.get(i).click();
//            waitABit(1000);
            WebElementFacade bannerShower = banner.find(checkupHideElement).waitUntilVisible();
            scrollTo(bannerShower);
            checkLinkInAnotherWindow(banner.find(By.xpath("..")));
        }
        for (WebElementFacade checkupBanner : checkupBanners) {
            assertIsImageOpened(checkupBanner,
                    "Банер проверки не открывается " + checkupBanner.toString());
        }
    }

    /**
     * Открытие поп-апа записи на рандомный анализ в списке
     */
    public void clickMakeAppointment() {
        List<WebElementFacade> allButtonsRecord = findAll(checkupButtonPath);
        int count = allButtonsRecord.size();
        int random_number = (int) (Math.random() * count);
        scrollTo(allButtonsRecord.get(random_number));
        allButtonsRecord.get(random_number).click();
    }

    /**
     * Клика на кнопку 'Записаться' на детальной странице чекапа
     */
    public void clickMakeAppointmentOnCheckup() {
        scrollTo(buttonMakeAppointmentCheckup);
        clickOn(buttonMakeAppointmentCheckup);
    }

    /**
     * Проверка подсветки красным обязательных полей при клике на кнопку записаться
     */
    public void checkMandatoryFieldsOnMakingAppointmentForm() {
        scrollTo(buttonRecordToCheckup);
        clickOn(buttonRecordToCheckup); // Здесь баг WEB-8161
        for (WebElementFacade element : mandatoryInputs) {
            scrollTo(element);
            assertElementIsDisplayed(element, "Поле ввода не отображается");
            if (normalize(element.getAttribute("value")).equals("")) {
                withTimeoutOf(5, ChronoUnit.SECONDS)
                        .doWait()
                        .withMessage("Обязательное поле должно быть подсвечено")
                        .until(driver ->
                                element.getCssValue("border-top-color").equals("rgba(255, 0, 0, 1)"));
            } else {
                withTimeoutOf(5, ChronoUnit.SECONDS)
                        .doWait()
                        .withMessage("Обязательное поле должно быть подсвечено")
                        .until(driver ->
                                !element.getCssValue("border-top-color").equals("rgba(255, 0, 0, 1)"));
            }
        }
    }

    /**
     * Проверка видимость заголовка формы записи
     */
    public void checkVisibleHeader() {
        checkTextBlock(headerRecordToCheckup,
                "Заголовок формы записи");
        Assertions.assertThat(normalize(headerRecordToCheckup.getText()))
                .as("Заголовок окна не тот, что ожидался")
                .isEqualTo("Вы можете записаться на эту программу online");
    }

    /**
     * Проверка кнопки 'Записать' на форме записи
     */
    public void checkVisibleButtonMakeAppointment() {
        checkButton(buttonRecordToCheckup,
                "Кнопка 'Записать'");
    }

    /**
     * Клика по рандомному чекапу
     */
    public void clickRandomCheckup() {
        int count = allCheckupsOnPage.size();
        int random_number = (int) (Math.random() * count);
        scrollTo(allCheckupsOnPage.get(random_number));
        allCheckupsOnPage.get(random_number).click();
    }

    /**
     * Проверка отображение информационного блока при раскрытии чекапа
     */
    public void checkVisibleInformationCheckup() {
        scrollTo(infoBlockCheckup);
        assertElementIsDisplayed(infoBlockCheckup,
                "Информационный блок не отображается");
    }

    /**
     * Проверка отображения блока информации про анализ при раскрытии чекапа
     */
    public void checkVisibleMakingAppointmentCheckup() {
        for (WebElementFacade header :
                headersInfoBlockCheckup) {
            scrollTo(header);
            assertElementIsDisplayed(header,
                    "Заголовок информации не отображается");
            assertTextIsNotBlank(header,
                    "Текст заголовка пустой");
        }

        for (WebElementFacade element : headerTextsInfoBlockCheckup) {
            scrollTo(element);
            assertElementIsDisplayed(element,
                    "Текст информации не отображается");
            assertTextIsNotBlank(element,
                    "Текст информации пустой");
        }
    }

    /**
     * Переход по вкладкам и проверяет, что там не пусто
     */
    public void clickTabsAndCheckNotClear() {
        WebElementFacade tabTextCheckup = find(tabTextCheckupLocator);
        scrollTo(tabTextCheckup);
        assertElementIsDisplayed(tabTextCheckup,
                "Вкладка не отображается");
        String textTab = normalize(tabTextCheckup.getText());
        assertTextIsNotBlank(tabTextCheckup,
                "Текст вкладки пустой");
        clickOn(buttonNextTab); //переключение на следующую вкладку
        tabTextCheckup = find(tabTextCheckupLocator);
        Assertions.assertThat(normalize(tabTextCheckup.getText()))
                .as("Текст вкладки не поменялся")
                .isNotEqualTo(textTab);
//        assertTextIsNotBlank(tabTextCheckup,
//                "Текст вкладки пустой");
        final WebElementFacade finalTabTextCheckup = tabTextCheckup;
        withTimeoutOf(1, ChronoUnit.SECONDS).doWait().until(webDriver -> !finalTabTextCheckup.getText().isEmpty());
    }

    /**
     * Проверка всех разделов чекапов
     */
    public void checkVisibleAtLeastOneCheckupEverySection() {
        List<WebElementFacade> firstLevelCheckups = findAll(firstLevelCheckupPath);
        for (int i = 0; i < firstLevelCheckups.size(); i++) {
            WebElementFacade firstLevelCheckup = firstLevelCheckups.get(i);
            firstLevelCheckup.click();
//            waitABit(5000);
            firstLevelCheckups = findAll(firstLevelCheckupPath);
            firstLevelCheckup = firstLevelCheckups.get(i);
            List<WebElementFacade> secondLevelCheckups =
                    firstLevelCheckup.thenFindAll(secondLevelCheckupPath);

            if (secondLevelCheckups.size() > 0) {
                if (!secondLevelCheckups.get(0).isDisplayed()) {
                    firstLevelCheckup.click();
                    secondLevelCheckups.get(0).waitUntilVisible();
                }
                secondLevelCheckups = firstLevelCheckup.thenFindAll(secondLevelCheckupPath);

                for (int j = 0; j < secondLevelCheckups.size(); j++) {
                    WebElementFacade secondLevelCheckup = secondLevelCheckups.get(j);
                    secondLevelCheckup.click();
                    waitForLoadStarted();
                    waitForLoadCompleted();
                    firstLevelCheckups = findAll(firstLevelCheckupPath);
                    firstLevelCheckup = firstLevelCheckups.get(i);
                    secondLevelCheckups = firstLevelCheckup.thenFindAll(secondLevelCheckupPath);
                    secondLevelCheckup = secondLevelCheckups.get(j);
                    checkCheckups(secondLevelCheckup.getText());
                }
            } else {
                checkCheckups(firstLevelCheckup.getText());
            }
            firstLevelCheckups = findAll(firstLevelCheckupPath);
        }
    }

    /**
     * Проверка чекапа
     *
     * @param checkupSiteName название чекапа (для лога)
     */
    private void checkCheckups(String checkupSiteName) {
        List<WebElementFacade> checkupDescriptions = findAll(checkupDescriptionsPath);
        Assertions.assertThat(checkupDescriptions.size())
                .as("В разделе: '" + checkupSiteName +
                        "' нет чекапов. раздел не должен отображаться")
                .isPositive();
        for (WebElementFacade checkup : checkupDescriptions) {
            scrollTo(checkup);

            WebElementFacade checkupHeader = checkup.find(checkupHeaderPath);
            Assertions.assertThat(checkupHeader.isDisplayed())
                    .as("В чекапе не отображается заголовок")
                    .isTrue();
            assertTextIsNotBlank(checkupHeader,
                    "В заголовке чекапа нет текста");

            List<WebElementFacade> checkupResults = checkup.thenFindAll(checkupResultNumbersPath);
            for (WebElementFacade element : checkupResults) {
                scrollTo(element);
                Assertions.assertThat(normalize(element.getText()))
                        .as("Значение не соответствует шаблону")
                        .containsPattern("^\\d+[+]?$");
                assertElementIsDisplayed(element,
                        "Числовая информация не отображается");
            }

            checkupResults = checkup.thenFindAll(checkupInfoTextLocator);
            for (WebElementFacade element : checkupResults) {
                scrollTo(element);
                assertTextIsNotBlank(element,
                        "Блок с текстовой информацией пустой");
                assertElementIsDisplayed(element,
                        "Текстовая информация не отображается");
            }

            WebElementFacade checkupPrice = checkup.find(checkupPricePath);
            Assertions.assertThat(checkupPrice.isDisplayed())
                    .as("В чекапе не отображается цена")
                    .isTrue();
            Assertions.assertThat(checkupPrice.getText())
                    .as("Цена чекапа не содержит 'руб'")
                    .containsPattern("^\\d* \\d* руб$");

            WebElementFacade checkupButton = checkup.find(checkupButtonPath);
            Assertions.assertThat(checkupButton.isDisplayed())
                    .as("В чекапе не отображается кнопка 'Записаться'")
                    .isTrue();
            Assertions.assertThat(checkupButton.getText())
                    .as("Цена чекапа не содержит 'руб'")
                    .isEqualTo("Записаться");
        }
    }
}