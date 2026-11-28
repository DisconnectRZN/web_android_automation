package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.core.DevicePool;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.temporal.ChronoUnit;
import java.util.List;

public class ForDoctorsPage extends MobilePage {

//----------------------------------------------------- Локаторы -----------------------------------------------------//

    /**
     * Блок вопрос от врача
     */
    private By questionsLocator = By.xpath("//div[contains(@class, 'services__item--inner services-ask')]");

    /**
     * Локатор кнопки вопроса
     */
    private final By buttonMoreLocator = By.xpath(".//button[contains(@class, 'btn')]");

    /**
     * Локатор изображения вопроса
     */
    private final By imageLocator = By.xpath(".//img[@class='services__img']");

    /**
     * Блок инструкции по правилам сбора БМ для МБ исследований
     */
    @FindBy(xpath = "//div[@class='services__item--inner']")
    private WebElementFacade instructions;

    /**
     * Локатор изображений
     */
    private final By imageInstructionsLocator = By.xpath(".//img");

    /**
     * Баннер на странице
     */
    @FindBy(xpath = "//img[contains(@class,'main-slider__img--mobile')]")
    private WebElementFacade banner;

    /**
     * Кнопка 'Подробнее' в блоке 'Вопрос от врача'
     */
    @FindBy(xpath = "//div[@class='services-ask__btn-wrap']//a")
    private WebElementFacade moreBtn;

    /**
     * Текст на странице 'Вопрос от врача'
     */
    @FindBy(xpath = "//div[@class='detail']")
    private WebElementFacade details;

    /**
     * Поле ввода 'Тема вопроса' на странице 'Вопрос от врача'
     */
    @FindBy(xpath = "//div[@class='ask-question__topic form__select']")
    private WebElementFacade themesInput;

    /**
     * Все темы вопроса в выпадающем списке
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'form__select')]//ul[@class='ss__list']/li[@class='ss__item']")})
    private List<WebElementFacade> themesSelect;

    /**
     * Пункт 'Все вопросы (без категории)' в выпадающем списке
     */
    private final By activeThemeLocator = By.xpath("//div[contains(@class,'form__select')]//div[@class='ss__select']/span");

    /**
     * Чекбокс 'Я согласен с условиями обработки персональных данных'
     */
    @FindBy(xpath = "//div[@class='checkbox checkbox--agree _success']")
    private WebElementFacade checkboxAgreementPDP;

    /**
     * Ссылка на условия обработки персональных данных
     */
    private final By linkLocator = By.xpath(".//a");

    /**
     * Кнопка 'Отправить'
     */
    @FindBy(xpath = "//div[@class='ask-question__submit-wrap']//input[@name='web_form_submit']")
    private WebElementFacade submitButton;

//---------------------------------------------- Исполняемый код -----------------------------------------------------//

    /**
     * Проверка блока 'Вопрос от врача'
     */
    public void checkQuestionsBlocks() {
        List<WebElementFacade> questions = findAll(questionsLocator);
        for (int i = 0; i < questions.size(); i++) {
            WebElementFacade question = questions.get(i);
            scrollTo(question);
            checkTextBlock(question,
                    "Текст блока");
            checkButton(question.find(buttonMoreLocator),
                    "Текст блока");
            checkImageBlock(question.find(imageLocator),
                    "Изображение ");
            questions = findAll(questionsLocator);
        }
    }

    /**
     * Проверка блока 'Инструкции по правилам сбора БМ для МБ исследований'
     */
    public void checkInstructions() {
        scrollTo(instructions);
        checkTextBlock(instructions,
                "Блок 'Инструкции по правилам сбора БМ для МБ исследований'");
        checkImageBlock(instructions.find(imageInstructionsLocator),
                "Изображение в блоке 'Инструкции по правилам сбора БМ для МБ исследований'");
    }

    /**
     * Проверка баннера на странице
     */
    public void checkVisibleBanner() {
        scrollTo(banner);
        checkImageBlock(banner,
                "Баннер");
    }

    /**
     * Клик по кнопке 'Подробнее' в блоке 'Вопрос от врача'
     */
    public void clickMoreInDoctorQuestion() {
        checkButton(moreBtn,
                "Кнопка 'Подробнее' в блоке 'Вопрос от врача'");
        scrollTo(moreBtn);
        moreBtn.click();
    }

    /**
     * Проверка текста на странице
     */
    public void checkDetails() {
        scrollTo(details);
        checkTextBlock(details,
                "Текст на странице");
    }

    public void checkThemeInput(String theme) {
        scrollTo(themesInput);
        if (DevicePool.isIos) {
            specialJSClick(themesInput);
        }
        if (DevicePool.isAndroid) {
            actionClick(themesInput);
        }
        withTimeoutOf(2, ChronoUnit.SECONDS).doWait().until(webDriver -> themesInput.find(By.xpath("./div")).getAttribute("class").contains("ss__block--open"));
        for (WebElementFacade theme_ : themesSelect) {
            if (normalize(theme_.getText()).equals(theme)) {
                scrollTo(theme_);
                theme_.click();
            }
        }
        Assertions.assertThat(normalize(find(activeThemeLocator).getText()))
                .as("В поле 'Тема вопроса' выбрано значение отличное от ожидаемого")
                .isEqualTo(theme);
    }

    public void checkProcessingPersonalData() {
        checkLinkInAnotherWindow(checkboxAgreementPDP.find(linkLocator));
    }

    /**
     * Проверка кнопки 'Отправить'
     */
    public void checkButtonSend() {
        scrollTo(submitButton);
        checkButton(submitButton,
                "Кнопка 'Отправить' не отображается");
    }
}