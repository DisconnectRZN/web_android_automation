package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MedicalServicesPage extends MobilePage {

    //----------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Баннер страницы 'Библиотека'
     */
    @FindBy(xpath = "//img[contains(@class,'main-slider__img--mobile')]")
    private WebElementFacade banner;

    /**
     * Локатор элементов списка услуг
     */
    private final By listServicesLocator = By.xpath("//div[@class='pagination-items']//div[@class='result-item__row']");

    /**
     * Локатор текста об услуге
     */
    private final By textServiceLocator = By.xpath("./div[contains(@class, 'col--lg')]");

    /**
     * Локатор кнопки 'Записаться на услугу'
     */
    private final By buttonServiceLocator = By.xpath("./div/a[@class='btn-icon']");

    /**
     * Локатор цены услуги
     */
    private final By priceServiceLocator = By.xpath("./div/span[@class='result-item__price']");

    /**
     * Кнопка 'Записаться' на услугу
     */
    @FindBys({@FindBy(xpath = "//div[@class='pagination-items']//div[@class='result-item__row']//div/a[contains(@class, 'btn-icon')]")})
    private List<WebElementFacade> buttonService;

    /**
     * Форма 'Записаться на услугу'
     */
    @FindBy(xpath = "//form[contains(@name, 'SIMPLE_FORM_13')]/..")
    private WebElementFacade formSignup;

    /**
     * Кнопка крестик на форме
     */
    @FindBy(xpath = "//button[contains(@title, 'Close')]")
    private WebElementFacade closePopup;

    /**
     * Локатор заголовка формы 'Записаться на услугу'
     */
    private final By titleService = By.xpath(".//h2[contains(text(), 'Записаться на диагностику')]");


    /**
     * Поле ввода даты и времени записи в поп-апе
     */
    @FindBy(xpath = "//input[@id='dateAndTimeDiagnostic']")
    private WebElementFacade dateTimeInput;

    /**
     * Поле ввода желаемой даты в поле 'Желаемая дата приёма'
     */
    @FindBy(xpath = "//input[@id='datecallback']")
    private WebElementFacade dateCallbackInput;

    /**
     * Заголовок 'Дата и время приема'
     */
    private final By dateAndTimeHeading = By.xpath("//div[contains(@class,'doctor_request_time')]/label");

    /**
     * Заголовок 'Желаемая дата приёма'
     */
    @FindBy(xpath = "//div[contains(@class,'doctor_request_callback')]/label")
    private WebElementFacade dateHeading;

    /**
     * Плашка выбора даты и времени
     */
    @FindBy(xpath = "//div[contains(@class,'xdsoft_datetimepicker')]")
    private WebElementFacade dateTimePicker;

    /**
     * Список дней, доступных для записи в поп-апе
     */
    @FindBys({@FindBy(xpath = "//td[contains(@class, 'xdsoft_date') and not(contains(@class, 'disabled'))]")})
    private List<WebElementFacade> daysListLocator;

    /**
     * Локатор списка времени, доступного для записи в поп-апе
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'xdsoft_time') and @data-hour]")})
    private List<WebElementFacade> timeListLocator;

    /**
     * Локатор адреса на форме 'Записаться на услугу'
     */
    private final By addressLocator = By.xpath(".//div[contains(@class, 'adress_of_appoint')]");

    /**
     * Локатор блока стоимости на форме 'Записаться на услугу'
     */
    private final By priceBlockLocator = By.xpath(".//div[contains(@class, 'price_cell_in_appoint_popup')]");

    /**
     * Локатор стоимости на форме 'Записаться на услугу'
     */
    private final By priceOnFormLocator = By.xpath(".//span[contains(@class, 'price')]");

    /**
     * Локатор кнопки 'Записаться' на форме
     */
    private final By buttonOnFormLocator = By.xpath(".//input[@name='web_form_submit']");

    /**
     * Локатор блока с чекбоксом на форме 'Записаться на услугу'
     */
    private final By agreementLocator = By.xpath(".//div[contains(@class, 'checkbox')]");

    /**
     * Локатор чекбокса на форме 'Записаться на услугу'
     */
    private final By checkboxLocator = By.xpath(".//span[contains(@class, 'checkbox__item')]");

    /**
     * Локатор ссылки на условия персональных данных
     */
    private final By linkConditionLocator = By.xpath(".//a");

    /**
     * Заголовок формы 'Записаться на услугу'
     */
    @FindBy(xpath = "//form[contains(@name, 'SIMPLE_FORM_13')]/../div[contains(text(), 'Запись на услугу')]")
    private WebElementFacade title;

    /**
     * Локатор поля 'Название услуги' формы 'Записаться на диагностику'
     */
    private final By nameFieldDiagnostics = By.xpath(".//input[contains(@name, 'form_text_64')]");

    /**
     * Локатор кнопки 'Записаться' формы 'Записаться на диагностику'
     */
    private final By buttonDiagnostics = By.xpath(".//input[contains(@class, 'popupDiagnosticButton')]");

    //-------------------------------------------- Исполняемый код ---------------------------------------------------//

    /**
     * Проверка списка услуг
     *
     * @param isCheckButtons положение чек-бокса указывающее на проверку наличия кнопок 'Записаться'
     */
    public void checkListServices(boolean isCheckButtons) {
        List<WebElementFacade> listServices = findAll(listServicesLocator);
        Assertions.assertThat(listServices.size())
                .as("Количество элементов списка равно нулю")
                .isPositive();

        List<Integer> list = new ArrayList<>();
        for (WebElementFacade service : listServices) {
            scrollTo(service);
            WebElementFacade textService = service.find(textServiceLocator);
            assertElementIsDisplayed(textService,
                    "Описание услуги не отображается");
            assertTextIsNotBlank(textService,
                    "Описание услуги не содержит текста");

            // Если чек-бокс активен и по указанному пути доступна кнопка
            if (isCheckButtons && isElementPresent(service,buttonServiceLocator)) {
                WebElementFacade buttonService = service.find(buttonServiceLocator);
                assertElementIsDisplayed(buttonService,
                        "Кнопка записи на услугу не отображается");
                Assertions.assertThat(normalize(buttonService.getText()))
                        .as("Текст кнопки не тот, что ожидался")
                        .isEqualTo("Записаться");
                // Добавляем переменную в список, чтобы отслеживать наличие кнопок 'Записаться' на странице
                list.add(1);
            }

            WebElementFacade priceService = service.find(priceServiceLocator);
            Assertions.assertThat(normalize(priceService.getText()))
                    .as("Цена не соответствует шаблону")
                    .containsPattern("^[\\d ]* руб$");
        }

//        if (isCheckButtons) {
//            Assertions.assertThat(list.size())
//                    .as("В списке услуг нет ни одной услуги с кнопкой 'Записаться'")
//                    .isPositive();
//        }
    }

    /**
     * Прокликивание всех элементов меню
     */
    public void clickAndCheckAllMenuItems() {
        List<String> sideBarMenuItems = getSideBarMenuItems();
        for (String sideBarMenuItem : sideBarMenuItems) {
            clickOnPageMenuElement(sideBarMenuItem);
            checkListServices(false);
        }
    }

    /**
     * Проверка баннера
     */
    public void checkBanner() {
        scrollTo(banner);
        assertElementIsDisplayed(banner,
                "Баннер не отображается");
        assertIsImageOpened(banner,
                "Баннер не открывается");
    }

    /**
     * Открытие поп-апа с услугой
     */
    public void clickOnSignUpMedServicePage() {
        boolean isService;
        int i = 1;
        do {
            if (isElementDisplayed(formSignup)) {
                clickOn(closePopup);
//                waitABit(2000);
            }
            randomClick(buttonService);
//            waitABit(3000);
            try {
                isService = !formSignup.find(titleService).isDisplayed();
            } catch (NoSuchElementException exception){
                isService = true;
            }
            if (10 < i++) {
                Assertions.fail(
                        "Кнопка 'Записаться' была нажата 10 раз, но поп-ап записи так и не появился");
            }
        } while (isService);

        assertElementIsDisplayed(formSignup,
                "Форма 'Записаться на мед.услугу' не отображается");
    }

    public void checkDateTimeInput() {
        if (isElementPresent(dateAndTimeHeading) && find(dateAndTimeHeading).isDisplayed()) {
            scrollTo(find(dateAndTimeHeading));
            dateTimeInput.click();
            dateTimePicker.withTimeoutOf(60, ChronoUnit.SECONDS).waitUntilVisible();
            clickFewTimes(daysListLocator);
            clickFewTimes(timeListLocator);
        } else {
            assertElementIsDisplayed(dateCallbackInput,
                    "Поле ввода даты не отображается");
            scrollTo(dateCallbackInput);
            dateCallbackInput.click();
            dateCallbackInput.sendKeys("12.12.2000");
            actionClick(dateHeading);
            Assertions.assertThat(dateCallbackInput.getValue())
                    .as("В поле ввода даты содержится не та дата")
                    .isEqualTo("12.12.2000");
        }
    }

    private void clickFewTimes(List<WebElementFacade> xpath) {
        Random random = new Random();
        int i;
        i = -1;
        do {
            i++;
            final WebElementFacade time = xpath.get(random.nextInt(xpath.size()));
            try {
                clickOn(time);
                break;
            } catch (Exception ignored) {
            }
        } while (i < 3);
    }

    /**
     * Проверка адреса приёма для выбранной мед.услуги
     */
    public void checkAddressMedService() {
        WebElementFacade address = formSignup.find(addressLocator);
        assertElementIsDisplayed(address,
                "Адрес на форме 'Записаться на услугу' не отображается");
    }

    /**
     * Проверка блока с ценой мед.услуги
     */
    public void checkPriceBlockOnForm() {
        WebElementFacade priceBlock = formSignup.find(priceBlockLocator);
        assertElementIsDisplayed(priceBlock,
                "Блок стоимости мед.услуги на форме записи не отображается");

        WebElementFacade price = priceBlock.find(priceOnFormLocator);
        assertElementIsDisplayed(price,
                "Стоимость мед.услуги на форме записи не отображается");
    }

    /**
     * Проверка кнопки 'Записаться' до нажатия на чекбокс
     */
    public void checkButtonBeforeClick() {
        WebElementFacade button = formSignup.find(buttonOnFormLocator);
        assertElementIsDisplayed(button,
                "Кнопка 'Записаться' не отображается на форме 'Записаться на услугу'");

        Assertions.assertThat(button.isDisabled())
                .as("Кнопка 'Записаться' доступна на форме 'Записаться на услугу'")
                .isTrue();
    }

    /**
     * Проверка чекбокса согласия на обработку персональных данных
     */
    public void checkCheckBoxAgreement() {
        WebElementFacade agreementBlock = formSignup.find(agreementLocator);
        assertElementIsDisplayed(agreementBlock,
                "Блок с чекбоском и условиями персональных данных не отображается");

        WebElementFacade checkbox = agreementBlock.find(checkboxLocator);
        scrollTo(checkbox);
        assertElementIsDisplayed(checkbox,
                "Чекбокс на форме 'Записаться на услугу' не отображается");
        clickOn(checkbox);
//        waitABit(2000);

        Assertions.assertThat((agreementBlock).getAttribute("class"))
                .as("Галочка в чекбоксе не проставилась на форме 'Записаться на услугу'")
                .contains("success");

        WebElementFacade link = agreementBlock.find(linkConditionLocator);
        checkLinkInAnotherWindow(link);
    }

    /**
     * Проверка кнопки 'Записаться' после нажатия на чекбокс
     */
    public void checkButtonAfterClick() {
        WebElementFacade button = formSignup.find(buttonOnFormLocator);
        assertElementIsDisplayed(button,
                "Кнопка 'Записаться' не отображается на форме 'Записаться на услугу'");

        Assertions.assertThat(button.isClickable())
                .as("Кнопка 'Записаться' недоступна на форме 'Записаться на услугу'")
                .isTrue();
    }

    /**
     * Открытие поп-апа с диагностикой
     */
    public void clickOnSignUpDiagnosticsPage() {
        List<WebElementFacade> buttons = buttonService;
        do {
            if (isElementDisplayed(formSignup)) {
                clickOn(closePopup);
//                waitABit(2000);
            }
            randomClick(buttons);
//            waitABit(5000);
        } while (isElementDisplayed(title));

        assertElementIsDisplayed(formSignup,
                "Форма 'Записаться на мед.услугу' не отображается");
    }

    /**
     * Проверка поля 'Название услуги'
     */
    public void checkNameServiceField() {
        WebElementFacade nameField = formSignup.find(nameFieldDiagnostics);
        assertElementIsDisplayed(nameField,
                "Поле 'Название услуги' не отображается на форме 'Запись на диагностику'");

        Assertions.assertThat(nameField.getAttribute("value"))
                .as("Поле 'Название услуги' пустое")
                .isNotEmpty();
    }

    /**
     * Проверка кнопки 'Записаться' на форме диагностики
     */
    public void checkButtonOnDiagnosticsForm() {
        WebElementFacade button = formSignup.find(buttonDiagnostics);
        assertElementIsDisplayed(button,
                "Кнопка 'Записаться' не отображается на форме 'Записаться на диагностику'");

        Assertions.assertThat(button.isClickable())
                .as("Кнопка 'Записаться' недоступна на форме 'Записаться на диагностику'")
                .isTrue();
    }
}