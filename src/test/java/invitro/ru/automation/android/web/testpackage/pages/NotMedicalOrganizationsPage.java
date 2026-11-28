package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.core.DevicePool;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import java.util.List;


public class NotMedicalOrganizationsPage extends MobilePage {

//----------------------------------------------- Общие локаторы -----------------------------------------------------//

    private final By imageLocator = By.xpath(".//img");

    private final By headerLocator = By.xpath(".//h2");

    private final By textLocator = By.xpath(".//p");

    private final By bulletLocator = By.xpath(".//li");

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Блок 'Вниманию HR-директоров и руководителей компаний'
     */
    @FindBy(xpath = "//div[contains(@class, 'service-home-block')]")
    private WebElementFacade hrBlock;

    /**
     * Локатор баннера блока 'Вниманию HR-директоров и руководителей компаний'
     */
    private final By hrBockBanner = By.xpath(".//div[contains(@class, 'banner')]/img");

    /**
     * Блок 'Гарантии качества ИНВИТРО'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[1]")
    private WebElementFacade qualityAssuranceBlock;

    /**
     * Локатор описания блока
     */
    private final By blockText = By.xpath(".//div[contains(@class, 'text')]");

    /**
     * Блок 'Что вы приобретаете'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[2]")
    private WebElementFacade asquireBlock;

    /**
     * Блок 'Заинтересовала программа'
     */
    @FindBy(xpath = "//div[contains(@class, 'subscribe__program-int')]")
    private WebElementFacade interestProgramBlock;

    /**
     * Локатор заголовка блока
     */
    private final By blockTitle = By.xpath(".//div[contains(@class, 'title')]");

    /**
     * Локатор кнопки блока 'Заинтересовала программа'
     */
    private final By interestProgramBlockButton = By.xpath(".//button[contains(@class, 'popupBtnMain')]");

    /**
     * Блок 'Выберите удобную схему сотрудничества'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[3]")
    private WebElementFacade cooperationSchemeBlock;

    /**
     * Локатор блоков с цифрами
     */
    private final By cooperationSchemeBlockSteps = By.xpath(".//span[contains(@class, 'figure')]/..");

    /**
     * Блок 'Хранение биоматериала в лаборатори'
     */
    @FindBy(xpath = "(//div[contains(@class, 'list-actuials content-block')])")
    private WebElementFacade storageBiomaterialBlock;

    /**
     * Блок 'День здоровья'
     */
    @FindBy(xpath = "//div[@class='health-day__content']")
    private WebElementFacade healthyDayBlock;

    /**
     * Локатор кнопки в блоке
     */
    private final By healthyDayBlockButton = By.xpath(".//div[contains(@class,'button')]/a");

    /**
     * Блок 'Нам доверяют своих сотрудников компании'
     */
    @FindBy(xpath = "//section[contains(@class, 'side-slider--blocks')]")
    private WebElementFacade trustEmployeesBlock;

    /**
     * Локатор стрелки вправо
     */
    private final By arrowRightLocator = By.xpath(".//div[contains(@class,'side-nav__btn--next')]");

    /**
     * Блок 'Остались вопросы'
     */
    @FindBy(xpath = "(//div[contains(@class, 'subscribe__inner')])[2]")
    private WebElementFacade questionsBlock;

    /**
     * Локатор кнопки
     */
    private final By questionsBlockButton = By.xpath(".//div[contains(@class, 'subscribe__right')]//button");

    /**
     * Кнопка 'Отправить заявку'
     */
    @FindBy(xpath = "//div[@class='service-home-block']/div/div/div/button")
    private WebElementFacade buttonSendRequest;

    /**
     * Форма 'Отправить заявку'
     */
    @FindBy(xpath = "//div[contains(@class, 'popup-block--pb70 popupNonMedicalRequest')]/form")
    private WebElementFacade formSendRequest;

    /**
     * Локатор кнопки на форме
     */
    private final By buttonOnForm = By.xpath(".//input[contains(@class, 'submit')]");

    /**
     * Форма 'Перезвонить'
     */
    @FindBy(xpath = "//div[@class='popup-block popup-block--pb70']")
    private WebElementFacade formCallBack;

    /**
     * Кнопка 'Антитела при Covid-19'
     */
    @FindBy(xpath = "//button[contains(@class, 'popupBtnAntibody')]")
    private WebElementFacade antiCovidButton;

    /**
     * Форма 'Антитела при Covid-19'
     */
    @FindBy(xpath = "//form[contains(@name, 'ANTIBODY_COVID')]")
    private WebElementFacade formAntiCovid;

    /**
     * Локатор ссылки на документ в попапе
     */
    private final By formAntiCovidLink = By.xpath(".//a");

    /**
     * Локатор ссылки на документ в попапе
     */
    private final By formAntiCovidButton = By.xpath(".//button");

    /**
     * Локатор текст на форме 'Антитела при Covid-19'
     */
    private final By formAntiCovidText = By.xpath(".//div[contains(@class, 'attention')]");

    /**
     * Кнопка 'Крестик' на формах 'Отправить заявку', 'Перезвонить', 'Антитела при Covid-19'
     */
    @FindBy(xpath = "//button[contains(@title, 'Close (Esc)')]")
    private WebElementFacade closeButtonOnForm;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка блока 'Вниманию HR-директоров и руководителей компаний'
     */
    public void checkBlockPartnerNOT() {
        scrollTo(hrBlock);
        assertElementIsDisplayed(hrBlock,
                "Блок 'Вниманию HR-директоров и руководителей компаний' не отображается");
        checkImageBlock(hrBlock.find(hrBockBanner),
                "Баннер блока 'Вниманию HR-директоров и руководителей компаний'");

        final List<WebElementFacade> texts = hrBlock.thenFindAll(textLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Один из текстов блока 'Вниманию HR-директоров и руководителей компаний'");
        }
    }

    /**
     * Проверка блока 'Гарантии качества ИНВИТРО'
     */
    public void checkReliableBlockNOT() {
        scrollTo(qualityAssuranceBlock);
        assertElementIsDisplayed(qualityAssuranceBlock,
                "Блок 'Гарантии качества ИНВИТРО' не отображается");
        checkTextBlock(qualityAssuranceBlock.find(headerLocator),
                "Заголовк блока 'Гарантии качества ИНВИТРО'");
        checkTextBlock(qualityAssuranceBlock.find(blockText),
                "Описание блока 'Гарантии качества ИНВИТРО'");

        final List<WebElementFacade> bulletText = qualityAssuranceBlock.thenFindAll(bulletLocator);
        for (WebElementFacade text : bulletText) {
            scrollTo(text);
            checkTextBlock(text,
                    "Один из текстов маркированного списка");
        }
    }

    /**
     * Проверка блока 'Что вы приобретаете'
     */
    public void checkLaboratoryBlockNOT() {
        scrollTo(asquireBlock);
        assertElementIsDisplayed(asquireBlock,
                "Блок 'Что вы приобретаете' не отображается");
        checkTextBlock(asquireBlock.find(headerLocator),
                "Заголовк блока 'Что вы приобретаете'");
        assertElementIsDisplayed(asquireBlock.find(blockText),
                "Описание блока 'Что вы приобретаете'");;

        final List<WebElementFacade> bulletText = asquireBlock.thenFindAll(bulletLocator);
        for (WebElementFacade text : bulletText) {
            checkTextBlock(text,
                    "Один из текстов маркированного списка");
        }
    }

    /**
     * Проверка блока 'Заинтересовала программа'
     */
    public void checkDiscoverBlockNOT() {
        scrollTo(interestProgramBlock);
        assertElementIsDisplayed(interestProgramBlock,
                "Блок 'Заинтересовала программа' не отображается");
        checkTextBlock(interestProgramBlock.find(blockTitle),
                "Заголовк блока 'Заинтересовала программа'");
        checkButton(interestProgramBlock.find(interestProgramBlockButton),
                "Кнопка 'Отправить заявку' в блоке 'Заинтересовала программа'");
    }

    /**
     * Проверка блока 'Выберите удобную схему сотрудничества'
     */
    public void checkNOTAffiliateBlock() {
        scrollTo(cooperationSchemeBlock);
        assertElementIsDisplayed(cooperationSchemeBlock,
                "Блок 'Выберите удобную схему сотрудничества' не отображается");
        checkTextBlock(cooperationSchemeBlock.find(headerLocator),
                "Заголовк блока 'Выберите удобную схему сотрудничества'");

        final List<WebElementFacade> steps = cooperationSchemeBlock.thenFindAll(cooperationSchemeBlockSteps);
        for (WebElementFacade step : steps) {
            checkTextBlock(step,
                    "Один из шагов маркированного списка");
        }

        final List<WebElementFacade> bulletText = cooperationSchemeBlock.thenFindAll(bulletLocator);
        for (WebElementFacade text : bulletText) {
            scrollTo(text);
            checkTextBlock(text,
                    "Один из текстов маркированного списка");
        }
    }

    /**
     * Проверка блока 'Хранение биоматериала в лаборатори'
     */
    public void checkNOTBenefitsBlock() {
        assertElementIsDisplayed(storageBiomaterialBlock,
                "Блок 'Хранение биоматериала в лаборатори' не отображается");

        final List<WebElementFacade> bulletText = storageBiomaterialBlock.thenFindAll(bulletLocator);
        for (WebElementFacade text : bulletText) {
            checkTextBlock(text,
                    "Один из текстов маркированного списка");
        }
    }

    /**
     * Проверка блока 'День здоровья'
     */
    public void checkHealthyDayBlock() {
        scrollTo(healthyDayBlock);
        assertElementIsDisplayed(healthyDayBlock,
                "Блок 'День здоровья' не отображается");
        checkTextBlock(healthyDayBlock.find(blockTitle),
                "Заголовк блока 'День здоровья' не отображается");
        checkButton(healthyDayBlock.find(healthyDayBlockButton),
                "Кнопка 'Подробнее' в блоке 'День здоровья'");

        final List<WebElementFacade> images = healthyDayBlock.thenFindAll(imageLocator);
        for (WebElementFacade image : images) {
            checkImageBlock(image,
                    "Картинка блока 'День здоровья'");
        }
    }

    /**
     * Проверка блока 'Нам доверяют своих сотрудников компании'
     */
    public void checkNOTEquipmentBlock() {
        scrollTo(trustEmployeesBlock);
        assertElementIsDisplayed(trustEmployeesBlock,
                "Блок 'Нам доверяют своих сотрудников компании' не отображается");
        checkTextBlock(trustEmployeesBlock.find(headerLocator),
                "Заголовк блока 'Нам доверяют своих сотрудников компании'");

        final List<WebElementFacade> images = trustEmployeesBlock.thenFindAll(imageLocator);
        for (WebElementFacade image : images) {
            checkImageBlock(image,
                    "Изображение в блоке 'Нам доверяют своих сотрудников компании'");

            WebElementFacade arrowRight = trustEmployeesBlock.find(arrowRightLocator);
            if (!arrowRight.hasClass("slick-disabled")) {
                arrowRight.click();
//                waitABit(1000);
            }
        }
    }

    /**
     * Проверка блока 'Остались вопросы'
     */
    public void checkNOTQuestionsBlock() {
        scrollTo(questionsBlock);
        assertElementIsDisplayed(questionsBlock,
                "Блок 'Остались вопросы' не отображается");
        checkTextBlock(questionsBlock.find(blockTitle),
                "Заголовк блока 'Остались вопросы'");
        checkButton(questionsBlock.find(questionsBlockButton),
                "Кнопка 'Перезвонить' в блоке 'Остались вопросы'");
    }

    /**
     * Проверка кнопки 'Отправить заявку'
     */
    public void clickButtonSendRequest() {
        scrollTo(buttonSendRequest);
        checkButton(buttonSendRequest,
                "Кнопка 'Отправить заявку'");
        clickOn(buttonSendRequest);
//        waitABit(5000);
    }

    /**
     * Проверка формы 'Отправить заявку'
     */
    public void checkFormSendRequest() {
        assertElementIsDisplayed(formSendRequest,
                "Форма 'Отправить заявку' не отображается");
        checkTextBlock(formSendRequest.find(headerLocator),
                "Заголовок формы 'Отправить заявку'");
    }

    /**
     * Проверка кнопки на форме 'Отправить заявку'
     */
    public void checkButtonOnFormSendRequest() {
        checkButton(formSendRequest.find(buttonOnForm),
                "Кнопка 'Отправить заявку' на форме 'Отправить заявку'");
    }

    /**
     * Проверка кнопки 'Крестик'
     */
    public void checkCloseFormSendRequest() {
        checkButtonWithoutText(closeButtonOnForm,
                "Кнопка 'Крестик' на форме");
        clickOn(closeButtonOnForm);
    }

    /**
     * Проверка кнопки 'Перезвонить'
     */
    public void clickButtonCallBack() {
        final WebElementFacade button = questionsBlock.find(questionsBlockButton);
        scrollTo(button);
        checkButton(button,
                "Кнопка 'Перезвонить' в блоке 'Остались вопросы'");
//        if (DevicePool.isAndroid) {
            clickOn(button);
//        }
//        if (DevicePool.isIos) {
//            jsClick(button);
//        }
//        waitABit(3000);
    }

    /**
     * Проверка формы 'Перезвонить'
     * @param headerTxt Заголовок, который ожидается
     */
    public void checkHeaderFormCallBack(String headerTxt) {
        assertElementIsDisplayed(formCallBack,
                "Форма 'Перезвонить' не отображается");

        final WebElementFacade header = formCallBack.find(headerLocator);
        checkTextBlock(header,
                "Заголовк формы 'Перезвонить'");
        Assertions.assertThat(normalize(header.getText()))
                .as("Заголовок формы 'Перезвонить' не тот, что ожидался")
                .isEqualTo(headerTxt);
    }

    /**
     * Проверка кнопки на форме 'Перезвонить'
     */
    public void checkButtonOnFormCallBack() {
        checkButton(formCallBack.find(buttonOnForm),
                "Кнопка 'Отправить заявку' на форме 'Перезвонить'");
    }

    /**
     * Проверка кнопки 'Антитела при Covid-19'
     */
    public void clickButtonAntiCovid() {
        scrollTo(antiCovidButton);
        checkButton(antiCovidButton,
                "Кнопка 'Антитела при Covid-19'");
        clickOn(antiCovidButton);
//        waitABit(3000);
    }

    /**
     * Проверка формы 'Антитела при Covid-19'
     */
    public void checkFormAntiCovid() {
        assertElementIsDisplayed(formAntiCovid,
                "Форма 'Антитела при Covid-19' не отображается");
    }

    /**
     * Проверка кнопки на форме 'Антитела при Covid-19'
     */
    public void checkFormAntiCovidButtonSubmit() {
        assertElementIsDisplayed(formAntiCovid,
                "Форма 'Антитела при Covid-19' не отображается");
        checkButton(formAntiCovid.find(formAntiCovidButton),
                "Кнопка 'Отправить заявку' на форме 'Антитела при Covid-19'");
    }

    /**
     * Проверка открытия документа 'Коммерческое предложение'
     */
    public void checkCommercialOnFormAntiCovid() {
        final WebElementFacade documentLink = formAntiCovid.find(formAntiCovidLink);
        assertElementIsDisplayed(documentLink,
                "Ссылка 'Скачать коммерческое предложение' не отображается");
        Assertions.assertThat(documentLink.getAttribute("href"))
                .as("Ссылка 'Скачать коммерческое предложение' отсутствует в коде")
                .contains("/upload/medical/");
    }

    /**
     * Проверка текста на форме 'Антитела при Covid-19'
     */
    public void checkTextOnFormAntiCovid() {
        checkTextBlock(formAntiCovid.find(formAntiCovidText),
                "Текст рядом с кнопкой 'Отправить заявку'");
    }

    /**
     * Проверка формы 'Перезвонить'
     */
    public void checkFormCallBack() {
        assertElementIsDisplayed(formCallBack,
                "Форма 'Перезвонить' не отображается");
    }
}