package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.android.web.testpackage.data.SavedData;
import invitro.ru.automation.core.DevicePool;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.jetbrains.annotations.NotNull;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AppointmentDoctorPage extends MobilePage {

    /**
     * Заголовок меню страницы
     */
    @FindBy(xpath = "//div[@class='side-bar__title']")
    private WebElementFacade doctorsListSpecializesHeader;

    /**
     * Карточки врачей в общем списке
     */
    @FindBys({@FindBy(xpath = "//div[contains(@data-entity,'items-row')]/div[not(contains(@class, 'hide'))]/div")})
    private List<WebElementFacade> doctorsList;

    /**
     * Локатор кнопки "Показать еще"
     */
    private final By showMoreButtonLocator = By.xpath("//div[contains(@class, 'btn-icon btn-icon--fill ripple')]");

    /**
     * Кнопка фильтра 'Показать'
     */
    @FindBy(xpath = "//input[@id='set_filter']")
    private WebElementFacade setFilterInput;

    /**
     * Кнопка фильтра 'Сбросить'
     */
    @FindBy(xpath = "//input[@id='del_filter']")
    private WebElementFacade resetFilterInput;

    private final By specializationsLocator = By.xpath("//ul[@class='side-bar__list']//a");

    /**
     * Заголовок страницы
     */
    @FindBy(xpath = "//h1")
    private WebElementFacade headerDoctorLink;

    /**
     * Блок 'Образование'
     */
    @FindBy(xpath = "//div[@class='article']")
    private WebElementFacade educationDoctor;

    /**
     * Блок 'Оказываемые услуги'
     */
    @FindBy(xpath = "//div[@class='article article--mb0']//h2")
    private WebElementFacade servicesDoctorHeader;

    /**
     * Блок списка оказываемых услуг
     */
    @FindBys({@FindBy(xpath = "//div[@class='doctors__table-row']")})
    private List<WebElementFacade> servicesDoctor;

    /**
     * Фотография врача
     */
    @FindBy(xpath = "//div[@class='info-block__image']/img")
    private WebElementFacade imageDoctor;

    /**
     * Адрес приема врача
     */
    @FindBy(xpath = "//li[@class='info-block__radio adress_of_appoint']/span")
    private WebElementFacade addressAppointment;

    /**
     * Врачебный стаж
     */
    @FindBy(xpath = "(//span[@class='info-block__title'])[2]/following-sibling::span")
    private WebElementFacade experience;

    /**
     * Заголовок 'Запись к врачу' на форме записи на приём
     */
    @FindBy(xpath = "//div[@id='popupEnroll']/div[@class='h2']")
    private WebElementFacade headerFormRecord;

    /**
     * Заголовок выпадающего списка 'Услуги на форме записи к врачу'
     */
    @FindBy(xpath = "//label[@for='specialisation']")
    private WebElementFacade specializationLabel;

    /**
     * Выпадающий список 'Услуги на форме записи к врачу'
     */
    @FindBy(xpath = "//select[@id='specialisation']")
    private WebElementFacade specializationSelect;

    /**
     * Заголовок чекбокса согласия с услугами на форме записи к врачу
     */
    @FindBy(xpath = "//label[@for='agree_dc_appoint']") //элемент согласия
    private WebElementFacade agreeDCAppointLabel;

    /**
     * Чекбокса согласия с услугами на форме записи к врачу
     */
    @FindBy(xpath = "//label[@for='agree_dc_appoint']//span[@class='checkbox__item']")
    private WebElementFacade agreeDCAppointInput;

    /**
     * Кнопка 'Записаться' на форме записи к врачу
     */
    @FindBy(xpath = "//button[@class='btn-icon btn-icon--fill ripple js-button-submit']")
    private WebElementFacade recordToTheDoctorButton;

    /**
     * Радиобаттоны блока 'Фильтр'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'center radio')]/label/span[1]")})
    private List<WebElementFacade> radioButtons;

    /**
     * Названия радибаттонов блока 'Фильтр'
     */
    private final By radioButtonsHeading = By.xpath("./../span[2]");

    /**
     * Чек-бокс блока 'Фильтр'
     */
    @FindBy(xpath = "//label[contains(@for,'arrFilter')]/span[contains(@class,'checkbox__item')]")
    private WebElementFacade checkBox;

    /**
     * Название чек-бокса блока 'Фильтр'
     */
    private final By headingCheckBox = By.xpath("./following-sibling::span");


    /**
     * Заголовки полей блока 'Фильтр'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'line-first') or contains(@class,'line-second')]//span[contains(@class,'settings__label')]")})
    private List<WebElementFacade> headingFieldNames;

    /**
     * Поля ввода блока 'Фильтр'
     */
    @FindBys({@FindBy(xpath = "//input[contains(@class,'doctor-filter-settings__input')]")})
    private List<WebElementFacade> filterFields;

    /**
     * Кнопка 'Фильтр'
     */
    private final By buttonFilterLocator = By.xpath("//button[contains(@class,'doctor-filter__btn')]");

    /**
     * Блок 'Пол' в блоке 'Фильтр'
     */
    private final By openedBlockFilter = By.xpath("//div[contains(@class,'line-first')]");

    /**
     * Кнопка "Показать еще"
     */
    @FindBy(xpath = "//span[contains(text(),'Показать еще')]")
    private WebElementFacade buttonShowMore;

    /**
     * Список отображаемых карточек врачей
     */
    @FindBys({@FindBy(xpath = "//div[@class='doctor-list__inner']/div[contains(@class, 'doctor-list-item')]")})
    private List<WebElementFacade> doctorsCardList;

    /**
     * Цена первичного приема на карточке врача
     */
    private final By cardPrice = By.xpath(".//span[contains(text(),'Первичный прием')]/following-sibling::span");

    /**
     * Врачебный стаж на карточке врача
     */
    private final By cardYears = By.xpath(".//span[contains(text(),'Врачебный стаж')]/following-sibling::span");

    /**
     * Список всех разделов левого меню
     */
    private final By menuElementsList = By.xpath("//li[contains(@class,'side-bar')]/a");

    /**
     * Локатор списка ссылок-заголовков врачей
     */
    private final By doctorsListLocator = By.xpath("//div[@class='doctor-list__inner']//span[@class='doctors-item__name']/a");

    /**
     * Заголовок 'Ограничения' на детальной странице врача
     */
    @FindBy(xpath = "//h2[contains(text(),'Ограничения')]")
    private WebElementFacade headingLimitation;

    /**
     * Список всех ограничений в блоке 'Ограничения' на детальной странице врача
     */
    private final By blockLimitation = By.xpath("//h2[contains(text(),'Ограничения')]/../p");

    /**
     * Заголовки в каждом ограничении
     */
    private final By blockLimitationHeading = By.xpath("./b");

    /**
     * Блок 'Первичный прием' над кнопкой 'Записаться'
     */
    @FindBy(xpath = "//span[contains(text(),'Первичный прием')]/..")
    private WebElementFacade blockPrimaryReception;

    /**
     * Цена первичного приема
     */
    @FindBy(xpath = "//span[contains(text(),'Первичный прием')]/../span[2]")
    private WebElementFacade pricePrimaryReception;

    /**
     * Блок 'Повторный прием' над кнопкой 'Записаться'
     */
    @FindBy(xpath = "//span[contains(text(),'Повторный прием')]/..")
    private WebElementFacade blockRepeatedReception;

    /**
     * Цена повторного приема
     */
    @FindBy(xpath = "//span[contains(text(),'Повторный прием')]/../span[2]")
    private WebElementFacade priceRepeatedReception;

    /**
     * Кнопка 'Записаться' на детальной странице врача
     */
    @FindBy(xpath = "//a[contains(@class,'btn-icon--fill ripple doctor')]")
    private WebElementFacade buttonSignUp;

    /**
     * ФИО врача на детальной странице в заголовке
     */
    @FindBy(xpath = "//div[contains(@class,'title-block')]/h1")
    private WebElementFacade detailPageHeadingName;

    /**
     * Поп-ап с выбором адреса обслуживания врачом
     */
    @FindBy(xpath = "//div[contains(@class,'btn-next')]/../..")
    private WebElementFacade blockPopUpChooseMO;

    /**
     * Кнопка "Далее" в поп-апе, когда у врача несколько МО
     */
    @FindBy(xpath = "//div[contains(@class,'btn-next')]")
    private WebElementFacade buttonNext;

    /**
     * Ошибка 'Дата рождения должна быть больше 1900 года.'
     */
    @FindBy(xpath = "//div[contains(@class,'popup-enroll-error')]//div[contains(@class,'enroll-error__container')]")
    private WebElementFacade errorDate;

    /**
     * Описание ошибки в поп-апе ошибки
     */
    private final By errorDescription = By.xpath(".//div[contains(@class,'enroll-error__text')]");

    /**
     * Кнопка 'Понятно' в поп-апе ошибки
     */
    private final By errorButton = By.xpath(".//a");

    /**
     * Чек-бокс 'Согласен с условиями предоставления услуг'
     */
    @FindBy(xpath = "//label[contains(@for,'agree_dc_appoint')]//span[contains(@class,'checkbox__item')]")
    private WebElementFacade checkBoxTermsOfService;

    /**
     * Ссылка на 'Условия предоставления услуг'
     */
    @FindBy(xpath = "//a[contains(text(),'условиями предоставления услуг')]")
    private WebElementFacade linkTermsOfService;

    /**
     * Выпадающий список 'Услуга' в поп-апе
     */
    @FindBy(xpath = "//div[contains(@class,'specialisation')]//div[contains(@class,'ss__block')]")
    private WebElementFacade buttonListSpecialisation;

    /**
     * Блок записи к врачу (поп-ап)
     */
    @FindBy(xpath = "//div[@class='doctor-appointment__popup-header']//span")
    private WebElementFacade blockSignUp;

    /**
     * Крестик, чтобы закрыть поп-ап
     */
    private final By closePopUp = By.xpath("//div[contains(@class,'mfp-close_custom-appointment')]");

    /**
     * Список в выпадающем списке 'Услуга' в поп-апе
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'ss__block ss__block--open')]//li[contains(@class,'ss__item')]")})

    List<WebElementFacade> elementSpecialisation;

    /**
     * Ошибка 'Расписание недоступно'
     */
    @FindBy(xpath = "(//div[contains(@class,'enroll-error__container')])[1]")
    private WebElementFacade blockErrorSchedule;

    /**
     * Блок 'Стоимость услуги' в поп-апе
     */
    @FindBy(xpath = "//div[contains(@class,'price_cell_in_appoint_popup')]")
    private WebElementFacade blockServiceCost;

    /**
     * Цена в блоке 'Стоимость услуги' в поп-апе
     */
    private final By pricePopUp = By.xpath("//span[contains(@class,'price')]");

    /**
     * Поле ввода 'Дата и время приёма' в поп-апе
     */
    @FindBy(xpath = "//input[contains(@id,'dateAndTime')]")
    private WebElementFacade inputDateAndTime;

    /**
     * Поле с датами и временем в поп-апе
     */
    @FindBy(xpath = "//div[contains(@class,'xdsoft_datetimepicker')]")
    private WebElementFacade gridDateAndTime;

    /**
     * Кнопки 'Записаться' на разводящей странице врачей
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'doctor-list__inner') and not(contains(@class,'hide'))]//a[contains(@class,'btn')]")})
    private List<WebElementFacade> buttonsSignUpMain;

    /**
     * Текст с номерами шагов на форме
     */
    @FindBy(xpath = "//div[@class='doctor-appointment__footer-steps']")
    private WebElementFacade numberOfSteps;

    /**
     * Даты, активные для выбранного врача
     */
    private By activeDatesLocator = By.xpath("//div[contains(@class, 'scroll-wrapper')]//div[contains(@class, 'doctor-appointment__date-time-section doctor-appointment__date')]/a[contains(@class, 'date-time-item')]");

    /**
     * Временной отрезок (поля - утром, днем, вечером)
     */
    @FindBys({@FindBy(xpath
            = "//div[contains(@class, 'scroll-wrapper')]//div[contains(@class, 'doctor-appointment__period')]//a[contains(@class, 'date-time-item')]")})
    private List<WebElementFacade> activeTimePeriod;

    /**
     * Список времени, зависящее от времени суток
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'scroll-wrapper')]//div[contains(@class, 'doctor-appointment__date-time-section doctor-appointment__time') and not(contains(@class,'hidden'))]/a")})
    List<WebElementFacade> activeTimeElements;


    /**
     * Блок с текстом ошибки (если отсутствует время для записи)
     */
    @FindBy(xpath = "//div[contains(@class, 'scroll-wrapper')]//div[contains(@class,'date-time-section_not-found')]//span")
    private WebElementFacade notFoundText;

    /**
     * Блок с текстом ошибки (если расписание недоступно для выбранного врача)
     */
    private final By errorText =
            By.xpath("//div[contains(@class,'scroll-wrapper')]//div[contains(@class, 'doctor-appointment__date-time_error')]/div[contains(@class, 'text')]");

    /**
     * Крестик в поп-апе
     */
    @FindBy(xpath = "//div[contains(@class, 'mfp-close mfp-close_custom-appointment')]")
    private WebElementFacade closePopup;

    /**
     * Кнопка 'Продолжить' в поп-апе
     */
    private final By signUpPopUpButtonNext = By.xpath(".//span[contains(text(), 'Продолжить')]");

    /**
     * Карточки с МО, активные для выбранного врача
     */
    @FindBys({@FindBy(xpath
            = "//div[@class='doctor-appointment']//div[contains(@class,'doctor-appointment__address-item') and not(contains(@class,'inactive')) and (@data-office-id)]")})
    private List<WebElementFacade> activeCardsMO;

    /**
     * Поп-ап записи к врачу (левая часть)
     */
    @FindBy(xpath = "//div[contains(@class, 'doctor-appointment__popup')]")
    private WebElementFacade blockSignUpLeft;

    /**
     * Заголовок в поп-апе
     */
    private final By titlePopUp = By.xpath(".//div[contains(@class,'doctor-appointment__title')]");

    /**
     * Услуги, активные для выбранного врача
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'loaded')]//li[contains(@class,'doctor-appointment__services-item') and not(contains(@class,'inactive'))]")})
    private List<WebElementFacade> activeServices;

    private final By activePopUpItemLocator = By.xpath("//div[contains(@class,'content-container')]//div[@class='doctor-appointment__title']");

    /**
     * Заголовок формы записи к врачу
     */
    private final By headerFormLocator = By.xpath("//div[@class='doctor-appointment__content-container']//div[@class='doctor-appointment__title']");

    /**
     * Поле с выбором даты рождения
     */
    private final WebElementFacade monthPicker = find(By.xpath("(//div[@class='xdsoft_datepicker active'])[2]"));

    /////////////////////////////////////////////Методы страницы Анализы\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    /**
     * Проверяет отображение блока с фильтрами
     */
    public void checkFilterToTheDoctor() {
        final WebElementFacade filterButton = find(buttonFilterLocator);
        assertElementIsDisplayed(filterButton, "Кнопка 'Фильтр' не отображается");
        assertTextIsNotBlank(filterButton, "Кнопка 'Фильтр' не имеет текста");
    }

    /**
     * Проверяет отображение списка врачей
     */
    public void checkDoctorsBlockVisible() {
        By doctorSpecialization = By.xpath(".//div/div/span[@class='doctor-item__text']");
        By doctorName = By.xpath(".//div/div/span[@class='doctors-item__name']");
        By doctorDescription = By.xpath(".//div/div/div/div/span[contains(@class,'doctor-list-item__')]");
        By buttonRecord = By.xpath(".//div/div/a[contains(@class, 'btn')]");
        for (WebElementFacade doctorElement : doctorsList) {

            WebElementFacade element = doctorElement.find(doctorSpecialization);
            assertElementIsDisplayed(element,
                    "Специализация врача не отображается");
            assertTextIsNotBlank(element,
                    "Специализация врача пустая");

            element = doctorElement.find(doctorName);
            assertElementIsDisplayed(element,
                    "Имя врача не отображается");
            assertTextIsNotBlank(element,
                    "Имя врача пустое");

            element = doctorElement.find(doctorDescription);
            assertElementIsDisplayed(element,
                    "Описание врача не отображается");
            assertTextIsNotBlank(element,
                    "Описание врача пустое");

            element = doctorElement.find(buttonRecord);
            assertElementIsDisplayed(element,
                    "Кнопка 'Записаться' не отображается");
            Assertions.assertThat(element.getText())
                    .as("Текст кнопки 'Записаться' неверный")
                    .isEqualTo("Записаться");
        }
    }

    /**
     * Прокликивает все разделы врачей и проверяет, что количество врачей не меньше 1
     */
    public void clickAllDoctorsSectionAndCheckNotEmpty() {
        List<WebElementFacade> specializations = findAll(specializationsLocator);
        for (int i = 0; i < specializations.size(); i++) {
            clickOn(doctorsListSpecializesHeader);
            WebElementFacade element = specializations.get(i);
            scrollTo(element);
            String name = element.getText();
            jsClick(element);
            waitForLoadCompleted();
            checkPageLoad();
            withTimeoutOf(15, ChronoUnit.SECONDS)
                    .waitForCondition()
                    .withMessage("В разделе: '" + name + "' нет врачей. Раздел не должен отображаться")
                    .until(driver-> !findAll(doctorsListLocator).isEmpty());
            specializations = findAll(specializationsLocator);
            if (DevicePool.isIos){
                waitABit(5000);
            }
        }
    }

    /**
     * Кликает на кнопку 'Показать ещё', пока она отображается
     */
    public void clickShowMoreWhileDisplayed() {
        while (element(showMoreButtonLocator).isPresent() && element(showMoreButtonLocator).isDisplayed()) {
            scrollTo(element(showMoreButtonLocator));
            clickOn(element(showMoreButtonLocator));
        }
    }

    /**
     * Открывает рандомного врача
     */
    public void clickRandomDoctor() {
        randomClick(doctorsListLocator);
    }

    /**
     * Открывает фильтр врачей
     */
    public void openFilter() {
        final WebElementFacade filterButton = find(buttonFilterLocator);
        scrollTo(filterButton);
        checkTextBlock(filterButton,
                "Кнопка 'Фильтр'");
        jsClick(filterButton);
    }

    /**
     * Проверяет и кликает на кнопку 'Показать' фильтра врачей
     */
    public void checkButtonShowVisible() {
        scrollTo(setFilterInput);
        assertElementIsDisplayed(setFilterInput,
                "Кнопка 'Показать' не отображается");
        Assertions.assertThat(setFilterInput.isClickable())
                .as("Кнопка не кликабельна")
                .isTrue();
        setFilterInput.click();
    }

    /**
     * Проверяет и кликает на кнопку 'Сбросить' на фильтре врачей
     */
    public void checkButtonResetVisible() {
        assertElementIsDisplayed(resetFilterInput,
                "Кнопка 'Сбросить' не отображается");
        Assertions.assertThat(resetFilterInput.isClickable())
                .as("Кнопка не кликабельна")
                .isTrue();
        resetFilterInput.click();
    }

    /**
     * Проверяет заголовок врача
     */
    public void checkDoctorHeaderVisible() {
        assertElementIsDisplayed(headerDoctorLink,
                "Заголовок врача не отображается");
        assertTextIsNotBlank(headerDoctorLink,
                "Заголовок врача не содержит текста");
    }


    /**
     * Проверка что открылся правильный поп-ап с ошибкой
     *
     * @param text текст ошибки не правильной даты
     */
    public void checkErrorDate(String text) {
        assertElementIsDisplayed(errorDate,
                "Поп-ап с ошибкой '" + text + "' не отображается");
        Assertions.assertThat(errorDate.find(errorDescription).containsText(text))
                .as("Не верный текст ошибки")
                .isTrue();
//        waitABit(2000);
    }

    /**
     * Проверяет отображение блока 'Образование'
     */
    public void checkDescriptionDoctorVisible() {
        scrollTo(educationDoctor);
        assertElementIsDisplayed(educationDoctor,
                "Блок 'Образование врача' не отображается");
        assertTextIsNotBlank(educationDoctor,
                "Текст 'Образование врача' пустой");
    }

    /**
     * Проверяет список оказываемых услуг
     */
    public void checkListServicesVisible() {
        By leftPart = By.xpath(".//div[contains(@class, 'left')]");
        By rightPart = By.xpath(".//div[contains(@class, 'right')]");
        scrollTo(servicesDoctorHeader);
        assertElementIsDisplayed(servicesDoctorHeader,
                "Заголовок 'Оказываемые услуги' не отображается");

        Assertions.assertThat(normalize(servicesDoctorHeader.getText()))
                .as("Заголовок не тот, что ожидался")
                .isEqualTo("Оказываемые услуги");
        Assertions.assertThat(servicesDoctor.size())
                .as("Количество оказываемых услуг врачем должно быть больше 0")
                .isPositive();

        for (WebElementFacade serviceElement :
                servicesDoctor) {
            WebElementFacade element = serviceElement.find(leftPart);
            assertTextIsNotBlank(element,
                    "Услуга врача не содержит текста");
            assertElementIsDisplayed(element,
                    "Услуга врача не отображается");

            element = serviceElement.find(rightPart);
            assertTextIsNotBlank(element,
                    "Стоимость услуги врача не содержит текста");
            assertElementIsDisplayed(element,
                    "Стоимость услуги врача не отображается");
        }
    }

    /**
     * Проверяет фотографию врача
     */
    public void checkImageDoctorVisible() {
        scrollTo(imageDoctor);
        assertElementIsDisplayed(imageDoctor,
                "Изображение врача не отображается");
        assertIsImageOpened(imageDoctor,
                "Изображение врача не открывается");
    }

    /**
     * Проверяет адрес приема врача
     */
    public void checkAddressAppointmentDoctorVisible() {
        scrollTo(addressAppointment);
        assertElementIsDisplayed(addressAppointment,
                "Адрес приема врача не отображается");
        assertTextIsNotBlank(addressAppointment,
                "Адрес приема врача не содержит текста");
    }

    /**
     * Проверяет отображение врачебного стажа
     */
    public void checkMedicalExperienceDoctorVisible() {
        scrollTo(experience);
        assertElementIsDisplayed(experience,
                "Врачебный стаж не отображается");
        assertTextIsNotBlank(experience,
                "Врачебный стаж не содержит текста");
    }

    /**
     * Проверяет заголовок формы записи к врачу
     */
    public void checkHeaderVisibleOnFormRecord() {
        assertElementIsDisplayed(headerFormRecord,
                "Заголовок формы записи к врачу не отображается");
        Assertions.assertThat(headerFormRecord.getText())
                .as("Блок текста не содержит заголовка")
                .contains("Запись к врачу");
    }

    /**
     * Проверяет блок 'Услуги' на форме записи к врачу
     */
    public void checkServicesVisibleOnFormRecord() {
        scrollTo(specializationLabel);
        assertElementIsDisplayed(specializationLabel,
                "Специализация врача не отображается");
        Assertions.assertThat(normalize(specializationLabel.getText()))
                .as("Текст заголовка не тот, что ожидался")
                .isEqualTo("Услуга");
        List<WebElementFacade> specializations = specializationSelect.thenFindAll(By.xpath(".//option"));
        Assertions.assertThat(specializations.size())
                .as("Количество услуг должно быть больше 1")
                .isGreaterThan(1);
        Random rnd = new Random();
        int rndSpecialization = (int) (rnd.nextDouble() * (specializations.size() - 1));
        specializationSelect.selectByIndex(rndSpecialization);
    }

    /**
     * Проверяет чекбокс согласий на форме записи к врачу
     */
    public void checkAgreementVisibleOnFormRecord() {
        scrollTo(agreeDCAppointLabel);
        assertElementIsDisplayed(agreeDCAppointLabel,
                "Согласия не отображаются");
        Assertions.assertThat(normalize(agreeDCAppointLabel.getText()))
                .as("Текст чекбокса согласия с условиями не соответствует ожидаемому")
                .isEqualTo("Согласен с условиями предоставления услуг");
        assertElementIsDisplayed(agreeDCAppointInput,
                "Чекбокс согласий не отображается");
    }

    /**
     * Проверяет кнопку 'Записаться' на форме записи к врачу
     */
    public void checkSignUpButtonVisibleOnFormRecord() {
        scrollTo(recordToTheDoctorButton);
        assertElementIsDisplayed(recordToTheDoctorButton,
                "Кнопка 'Записаться' не отображается");
        Assertions.assertThat(recordToTheDoctorButton.getText())
                .as("Текст кнопки не тот, что ожидался")
                .isEqualTo("Записаться");
    }

    /**
     * Проверить чекбокс и радиобаттоны фильтра врачей
     *
     * @param radioButtonsNames Названия радиобаттонов, которые ищутся в фильтре
     */
    public void checkRadioButtons(List<String> radioButtonsNames) {
        // Собираем массив из названий радиобаттонов
        List<String> allNameCheckBox = new ArrayList<>();
        for (WebElementFacade checkBoxElement : radioButtons) {
            assertElementIsDisplayed(checkBoxElement, "Один из чек-боксов не отображается");
            WebElementFacade heading = checkBoxElement.find(radioButtonsHeading);
            assertElementIsDisplayed(heading,
                    "В названии чек-бокса " + heading.getText() + " не отображается");
            allNameCheckBox.add(normalize(heading.getText()));
        }

        Assertions.assertThat(allNameCheckBox)
                .as("Список названий чек-боксов не соответствует ожидаемому")
                .containsExactlyInAnyOrderElementsOf(radioButtonsNames);

        if (checkBox.isDisplayed()) {
            WebElementFacade headingElement = checkBox.find(headingCheckBox);
            Assertions.assertThat(headingElement.getText())
                    .as("Список названий чек-боксов не соответствует ожидаемому")
                    .isEqualTo("Врач для детей");
        } else {
            Assert.fail("На кнопке 'Фильтр' не отображается чек-бокс 'Врач для детей'");
        }
    }

    /**
     * Проверить отображение заголовков полей блока 'Фильтр'
     */
    public void checkHeadingFieldNames(List<String> fieldNames) {
        List<String> headingNames = new ArrayList<>();
        for (WebElementFacade element : headingFieldNames) {
            assertElementIsDisplayed(element,
                    "Заголовок " + element.getText() + " не отображается");
            headingNames.add(normalize(element.getText()));
        }
        Assertions.assertThat(headingNames)
                .as("Заголовки полей не совпадают")
                .containsExactlyInAnyOrderElementsOf(fieldNames);
    }

    /**
     * Проверка отображения полей блока 'Фильтр'
     */
    public void checkFieldsFilter() {
        for (WebElementFacade field : filterFields) {
            assertElementIsDisplayed(field,
                    "Одно из полей не отображается");
        }
    }


    /**
     * Метод изменения параметров фильтра во врачах
     */
    public void editFieldsFilter() {
        for (int i = 0; i < filterFields.size(); i++) {
            WebElementFacade element = filterFields.get(i);
            String valueOld = element.getAttribute("value");
            if (i == 0) {
                sendKeysInInput(element, "1000", valueOld);
            }
            if (i == 2) {
                sendKeysInInput(element, "30", valueOld);
            }
        }
    }

    /**
     * Метод чистит поле фильтра и вставляет новые данные
     * Относится к методу editFieldsFilter()
     */
    private void sendKeysInInput(@NotNull WebElementFacade element, String str, String valueOld) {
        element.clear();
        element.sendKeys(str);
        String valueNew = element.getAttribute("value");
        Assertions.assertThat(valueOld)
                .as("Значения в поле не изменились")
                .isNotEqualTo(valueNew);
    }

    /**
     * Клик по кнопке 'Показать еще' до тех пор, пока она отображается
     */
    public void clickShowMore() {
        if (isElementDisplayed(buttonShowMore)) {
            while (isElementDisplayed(buttonShowMore)) {
                scrollTo(buttonShowMore);
                clickOn(buttonShowMore);
//                waitABit(4000);
                if (!isElementDisplayed(buttonShowMore)) {
                    break;
                }
            }
        }
    }

    /**
     * Проверка отображения блока 'Фильтр' после нажатия на кнопку
     */
    public void checkFilterOpenedBlock() {
        assertElementIsDisplayed(find(openedBlockFilter),
                "После нажатия на кнопку 'Фильтр' блок с критериями не отобразился");
    }

    /**
     * Проверка работы фильтра
     */
    public void checkFilterDoctors() {
        // Создаем массив из значений в полях
        List<Integer> massive = new ArrayList<>();
        // Заполняем массив ArrayList значениями полей
        for (WebElementFacade field : filterFields) {
            int valueField = Integer.parseInt(field.getAttribute("value"));
            massive.add(valueField);
        }
        clickShowMore();

        // Проверяем каждую карточку врача
        for (WebElementFacade doctorCard : doctorsCardList) {
            scrollTo(doctorCard);

            // Находим на карточке значения цены первого приема и берем только цифровые значения
            int valuePrice = Integer.parseInt(doctorCard.find(cardPrice).getText()
                    .replaceAll("[^\\d]", ""));
            // Проверяем что значение цены первичного приема на карточке врача в промежутке указанного фильтром
            Assertions.assertThat(valuePrice)
                    .as("Цена первичного приема не входит в установленную в фильтре")
                    .isBetween(massive.get(0), massive.get(1));

            // Находим на карточке значения врачебного стажа первого приема и берем только цифровые значения
            int valueYear = Integer.parseInt(doctorCard.find(cardYears).getText()
                    .replaceAll("[^\\d]", ""));

            // Проверяем что значения врачебного стажа на карточке врача в промежутке указанного фильтром
            Assertions.assertThat(valueYear)
                    .as("Врачебный стаж не входит в установленную в фильтре")
                    .isBetween(massive.get(2), massive.get(3));
        }
    }

    /**
     * Проверяет что значения в полях фильтра стали по умолчанию
     */
    public void checkFilterReset() {
        // Создаем массив из значений в полях
        List<String> massive = new ArrayList<>();
        // Заполняем массив ArrayList значениями полей
        for (WebElementFacade field : filterFields) {
            massive.add(field.getAttribute("value"));
        }

        Assertions.assertThat(massive.get(0))
                .as("Первое поле не сбросило значение по умолчанию")
                .contains("0");
        Assertions.assertThat(massive.get(1))
                .as("Второе поле не сбросило значение по умолчанию")
                .contains("7000");
        Assertions.assertThat(massive.get(2))
                .as("Третье поле не сбросило значение по умолчанию")
                .contains("0");
        Assertions.assertThat(massive.get(3))
                .as("Четвертое поле не сбросило значение по умолчанию")
                .contains("50");
    }


    /**
     * Проверка что количество карточек врачей стало больше 10 (первоначальное значение)
     */
    public void checkDoctorsCardList() {
        List<WebElementFacade> massive = doctorsCardList;
        int count = massive.size();
        Assertions.assertThat(count)
                .as("Количество отображаемых карточек врачей меньше ожидаемого")
                .isGreaterThan(10);
    }

    public void clickShowMoreButton() {
        WebElementFacade showMoreButton = find(showMoreButtonLocator);
        scrollTo(showMoreButton);
        assertElementIsDisplayed(showMoreButton,
                "Кнопка 'Показать ещё' не отображается");
        showMoreButton.click();
    }

    /**
     * Перейти в случайный раздел страницы
     */
    public void clickRandomSection() {
        String s;
        do {
            randomClick(menuElementsList);
            waitForLoadStarted();
            waitForLoadCompleted();
//            waitABit(10000);
            s = find(By.xpath("//li[@class='side-bar__items side-bar__items--active']")).getText();
        } while (s.matches("^Врач-эндоскопист|Все врачи$"));
    }

    /**
     * Кликнуть по врачу с именем {@code doctor}
     *
     * @param doctor Имя врача, по которому необходимо кликнуть
     */
    public void clickDoctor(String doctor) {
        final List<WebElementFacade> doctorsList = findAll(doctorsListLocator);
        for (WebElementFacade doctorElement : doctorsList) {
            if (doctorElement.getText().equals(doctor)) {
                doctorElement.click();
                return;
            }
        }
        Assertions.fail("Врач с именем '%s' не найден", doctor);
    }

    /**
     * Проверка заголовка и текста блока 'Ограничения'
     */
    public void checkLimitation() {
        assertElementIsDisplayed(headingLimitation,
                "Заголовок блока 'Ограничения' не отображается");
        Assertions.assertThat(headingLimitation.containsOnlyText("Ограничения"))
                .as("Заголовок блока 'Ограничения' содержит другое название")
                .isTrue();
        List<WebElementFacade> elements = findAll(blockLimitation);
        // Проверяем каждое ограничение на содержание описания
        for (WebElementFacade element : elements) {

            // Получаем текст всего ограничения полностью
            String fullLimitation = element.getText();
            // Находим заголовок ограничения
            String headLimitation = element.find(blockLimitationHeading).getText();
            // Убираем заголовок
            String descriptionLimitation = fullLimitation.replace(headLimitation, "");
            // Проверяем, что описание не пустое
            assertTextIsNotBlank(descriptionLimitation,
                    "У ограничения '" + headLimitation + "' не отображается описание");
        }
    }

    /**
     * Проверка блока 'Первичный прием' и отображения цены в нем
     */
    public void checkPrimaryReception() {
        assertElementIsDisplayed(blockPrimaryReception,
                "Блок 'Первичный прием' не отображается");
        assertTextIsNotBlank(pricePrimaryReception,
                "В блоке 'Первичный прием' не указана цена");
    }

    /**
     * Проверка блока 'Повторный прием' и отображения цены в нем
     */
    public void checkRepeatedReception() {
        assertElementIsDisplayed(blockRepeatedReception,
                "Блок 'Повторный прием' не отображается");
        assertTextIsNotBlank(priceRepeatedReception,
                "В блоке 'Повторный прием' не указана цена");
    }


    /**
     * Нажимает на кнопку записаться
     */
    public void clickButtonSignUp() {
        SavedData.nameDoctor = normalize(detailPageHeadingName.getText());
        scrollTo(buttonSignUp);
        assertElementIsDisplayed(buttonSignUp,
                "Кнопка 'Записаться' не отображается");
        clickOn(buttonSignUp);
//        waitABit(2000);

        if (isElementDisplayed(blockPopUpChooseMO)) {
            clickOn(buttonNext);
//            waitABit(2000);
        }
    }

    /**
     * Клик по кнопке 'Понятно' в поп-апе с ошибкой
     */
    public void clickErrorButton() {
        WebElementFacade button = errorDate.find(errorButton);
        assertElementIsDisplayed(button,
                "Кнопка 'Понятно' не отображается");
        actionClick(button);
//        waitABit(2000);
    }

    /**
     * Проверка чек-бокса 'Согласен с условиями предоставления услуг'
     */
    public void checkTermsOfService() {
        Assertions.assertThat(checkBoxTermsOfService.isClickable()) // Проверяем что чек-бокс кликабелен
                .as("Чекбокс 'Согласен с условиями предоставления услуг' не кликабелен")
                .isTrue();
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        String beforeClick = (String) js.executeScript("return window.getComputedStyle(arguments[0],':before')" +
                ".getPropertyValue('background-image')", checkBoxTermsOfService);
        Assertions.assertThat(beforeClick.contains("icon-check.svg")) // Проверяем, что галочки нет
                .as("Чекбокс 'Согласен с условиями предоставления услуг' активен")
                .isNotEqualTo(true);

        clickOn(checkBoxTermsOfService); // Кликаем по чек-боксу
//        waitABit(2000);

        String afterClick = (String) js.executeScript("return window.getComputedStyle(arguments[0],':before')" +
                ".getPropertyValue('background-image')", checkBoxTermsOfService);
        Assertions.assertThat(afterClick) // Проверяем, что галочка есть
                .as("Чекбокс 'Согласен с условиями предоставления услуг' не стал активным")
                .contains("icon-check.svg");
    }

    /**
     * Проверка открытия ссылки на условия предоставления услуг
     */
    public void checkTermsOfServiceLink() {
        checkLinkInAnotherWindow(linkTermsOfService);
    }

    /**
     * Закрыть поп-ап
     */
    public void closeBlockSignUp() {
        clickOn(blockSignUp.find(closePopUp));
//        waitABit(5000);
        Assertions.assertThat(isElementDisplayed(blockSignUp))
                .as("Форма 'Запись к врачу' все еще отображается")
                .isFalse();
    }

    /**
     * Нажимает на кнопку 'Записаться' у рандомной карточки врача на разводящей странице
     */
    public void clickRandomButtonSignUpMain() {
        randomClick(buttonsSignUpMain);
//        waitABit(2000);
        // Проверяем, открылся ли поп-ап выбора МО и нажимает кнопку 'Далее'
        if (isElementDisplayed(blockPopUpChooseMO)) {
            clickOn(buttonNext);
//            waitABit(2000);
        }
    }

    /**
     * Проверяет отображение поп-апа 'Запись к врачу'
     */
    public void checkBlockSignUp() {
        assertElementIsDisplayed(blockSignUp,
                "Форма 'Запись к врачу' не отображается");
    }

    /**
     * Выбирает первую услугу в списке
     */
    public void chooseRandomService() {
        int counter = 1;
        do {
            if (isElementDisplayed(blockErrorSchedule)) {
                clickOn(blockErrorSchedule.find(errorButton));
//                waitABit(2000);
                closeBlockSignUp();
//                waitABit(2000);
            }
            Assertions.assertThat(counter++)
                    .as("После 10 попыток выбрать услугу не удалось")
                    .isLessThan(10);
            clickRandomButtonSignUpMain();
            checkBlockSignUp();
            assertElementIsDisplayed(buttonListSpecialisation,
                    "Кнопка с выпадающим списком 'Услуга' не отображается в поп-апе");
            actionClick(buttonListSpecialisation);
            Assertions.assertThat(normalize(buttonListSpecialisation
                    .withTimeoutOf(10, ChronoUnit.SECONDS).waitUntilVisible()
                    .getAttribute("class")))
                    .as("Выпадающий список 'Услуга' не раскрылся")
                    .contains("ss__block--open");
            clickOn(elementSpecialisation.get(1));
//            waitABit(15000);
        } while (isElementDisplayed(blockErrorSchedule));
    }

    /**
     * Проверка отображения стоимости услуги
     */
    public void checkBlockServiceCost() {
        assertElementIsDisplayed(blockServiceCost,
                "Блок 'Стоимость услуги' не отображается");
        assertTextIsNotBlank((WebElementFacade) blockServiceCost.find(pricePopUp),
                "В блоке 'Стоимость услуги' не отображается цена");
    }

    /**
     * Клик по полю 'Дата и время приёма'
     */
    public void clickBlockDateAndTime() {
        assertElementIsDisplayed(inputDateAndTime,
                "Поле ввода 'Дата и время приёма' не отображается");
        actionClick(inputDateAndTime);
//        waitABit(2000);
    }

    /**
     * Проверка отображения поп-апа 'Дата и время приёма'
     */
    public void checkDateAndTimeGrid() {
        if (isElementDisplayed(blockSignUp)) {
            assertElementIsDisplayed(gridDateAndTime,
                    "Поле с датами и временем в поп-апе не отображается");
        } else {
            Assertions.assertThat(isElementDisplayed(gridDateAndTime))
                    .as("Поле с датами и временем отображается, хотя поп-ап закрыт")
                    .isFalse();
        }
    }

    /**
     * Выбор МО из списка
     */
    public void checkBlockSignUpChooseMO() {
        randomClick(activeCardsMO);

        //посчитаем, сколько активных карточек после нажатия
        int i = 0;
        for (WebElementFacade card : activeCardsMO) {
            if (card.getAttribute("class").contains("active")) {
                i++;
            }
        }
        //проверяем, что активная карточка должна быть одна
        Assertions.assertThat(i).as("Активных карточек МО в поп-апе 'Запись к врачу' не равно 1").isEqualTo(1);
    }

    /**
     * Проверка заголовка и правого меню поп-апа 'Запись к врачу'
     *
     * @param menuName Название меню справа
     */
    public void checkBlockSignUpCheckTab(String menuName) {
        //заголовок
        WebElementFacade titleLeft = blockSignUpLeft.find(titlePopUp);
//        scrollTo(titleLeft);
        assertElementIsDisplayed(titleLeft,
                "Заголовк в поп-апе 'Запись к врачу' не отображается");
        Assertions.assertThat(normalize(titleLeft.getText()))
                .as("Заголовк в поп-апе 'Запись к врачу' не соответствует ожидаемому: должно быть " + menuName)
                .isEqualTo(normalize(menuName));

        //меню справа

        Assertions.assertThat(normalize(find(activePopUpItemLocator).getText()))
                .as("Выбранный пункт правого меню в поп-апе 'Запись к врачу' не соответствует ожидаемому: должно быть " + menuName)
                .isEqualTo(normalize(menuName));
    }

    /**
     * Выбор случайной даты и время записи
     */
    public void checkBlockSignUpRandomDate() {
        //если расписание недоступно, то ищем другого врача с доступным расписанием
        checkErrorText();
        withTimeoutOf(10, ChronoUnit.SECONDS)
                .waitForCondition()
                .until(driver -> findAll(activeDatesLocator).size() > 0);

        //ищем по датам и периоду блок с временем
        do {
            randomClick(activeDatesLocator);
            randomClick(activeTimePeriod);
        } while (notFoundText.isVisible());

        randomClick(activeTimeElements);
    }

    /**
     * Вспомогательный метод (если расписание недоступно, то ищем другого врача с доступным расписанием)
     */
    public void checkErrorText() {
        WebElementFacade text = find(errorText);
        int a = 0;
        while (isElementDisplayed(text) && a < 9) {
            scrollTo(closePopup);
            clickOn(closePopup); //закрываем поп-ап
            clickRandomSection(); //выбираем раздел
            clickRandomDoctor(); //выбираем врача
            clickButtonSignUp(); //клик по кнопке 'записаться'
            checkBlockSignUp(); //проверяем, что открылся попап
            checkBlockSignUpChooseMO(); //выбираем МО
            clickOnButtonNext(); //жмем 'далее'
            checkBlockSignUpChooseService(); //выбираем услугу
            clickOnButtonNext(); //жмем 'далее'
            text = find(errorText);
            a++;
        }
        Assertions.assertThat(a).as("Сервис расписаний недоступен").isLessThan(9);
    }

    /**
     * Клик по кнопке 'Продолжить'
     */
    public void clickOnButtonNext() {
        //Клик по нопке 'Продолжить'
        WebElementFacade buttonNext = blockSignUpLeft.find(signUpPopUpButtonNext);
        clickOn(buttonNext);
    }

    /**
     * Выбор услуги из списка
     */
    public void checkBlockSignUpChooseService() {
        randomClick(activeServices);

        //посчитаем, сколько активных карточек после нажатия
        int i = 0;
        for (WebElementFacade card : activeServices) {
            if (card.getAttribute("class").contains("active")) {
                i++;
            }
        }
        //проверяем, что активная услуга должна быть одна
        Assertions.assertThat(i).as("Активных услуг в поп-апе 'Запись к врачу' не равно 1").isEqualTo(1);
    }

    /**
     * Клик по кнопке 'Продолжить';
     * Проверка отображения меню справа (предыдущий пункт отметился галочкой)
     */
    public void clickOnButtonNextCheckPreviousPoint() {
        waitPreloader();
        //Кол-во пунктов меню с галочкой
        int beforeClick = Integer.parseInt(String.valueOf(numberOfSteps.getText().replace("Шаг ", "").charAt(0)));

        //Клик по кнопке 'Продолжить'
        WebElementFacade buttonNext = blockSignUpLeft.find(signUpPopUpButtonNext);
        clickOn(buttonNext);
        waitFinishPreloader();

        waitPreloader();

        //Разница значений ДО и ПОСЛЕ клика
        int difference = Integer.parseInt(String.valueOf(numberOfSteps.getText().replace("Шаг ", "").charAt(0))) - beforeClick;

        //Проверяем, что только 1 пункт отметился галочкой
        Assertions.assertThat(difference).as("Предыдущий пункт меню не отметился галочкой").isEqualTo(1);
    }

    protected void waitPreloader() {
        By preloaderLocator = By.xpath("//div[@class='doctor-appointment__preload-overlay']");
        withTimeoutOf(Duration.ofSeconds(60)).doWait().until(driver->!isElementPresent(preloaderLocator));
    }

    private void waitFinishPreloader() {
        withTimeoutOf(40, ChronoUnit.SECONDS)
                .waitForCondition()
                .until(a -> {
                    final By preloaderLocator = By.xpath("//div[@class='doctor-appointment__content-container']//div[@class='doctor-appointment__preload']");
                    try {
                        final WebElementFacade preloader = find(preloaderLocator);
                        if (preloader == null)
                            return true;
                        else {
                            return !preloader.isDisplayed();
                        }
                    } catch (NoSuchElementException e) {
                        return true;
                    }
                });
    }

    public void clickHeaderForm() {
        final WebElementFacade header = find(headerFormLocator);
        scrollTo(header);
        jsClick(header);
        monthPicker.withTimeoutOf(5, ChronoUnit.SECONDS).waitUntilNotVisible();
    }
}