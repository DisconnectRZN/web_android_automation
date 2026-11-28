package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class SanEpidAuditPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Блок 'Производственный контроль для бизнеса'
     */
    @FindBy(xpath = "//div[contains(@class, 'service-home-block')]")
    private WebElementFacade sanauditMainBlock;

    /**
     * Заголовки блока 'Производственный контроль для бизнеса'
     */
    private final By headersSanaudit = By.xpath(".//h2");

    /**
     * Описание блока 'Производственный контроль для бизнеса'
     */
    private final By descriptionsSanaudit = By.xpath(".//p");

    /**
     * Фото блока 'Производственный контроль для бизнеса'
     */
    private final By imageLocator = By.xpath(".//img");

    /**
     * Кнопка 'Заказать звонок' блока 'Производственный контроль для бизнеса'
     */
    private final By callButtonSanaudit = By.xpath(".//input[contains(@value, 'Заказать звонок')]");

    /**
     * Ссылка 'Производственный контроль'
     */
    @FindBy(xpath = "//a[contains(@class,'-production_control')]")
    private WebElementFacade productionControlLink;

    /**
     * Блок 'Санэпидбезопасность'
     */
    @FindBys({@FindBy(xpath = "//a[contains(@class, 'link-name')]/..")})
    private List<WebElementFacade> sanauditSecurity;

    /**
     * Заголовки блоков
     */
    private final By securityHeader = By.xpath(".//span[contains(@class, 'title')]");

    /**
     * Описание блоков
     */
    private final By securityText = By.xpath(".//p");

    /**
     * Кнопка 'Подробнее'
     */
    private final By securityMoreLink = By.xpath(".//div[contains(@class, 'result-item__tags')]");

    /**
     * Блок 'Комплексный подход'
     */
    @FindBy(xpath = "//p[contains(@class, 'service-home-banner__sub-title subtitle_sanaudit')]/..")
    private WebElementFacade integratedApproachBlock;

    /**
     * Блок 'Соблюдение рекомендаций РОСПОТРЕБНАДЗОРа при COVID-19'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'directions__item vertical-center')]//a[contains(@class, 'link result-item__tag')]")})
    private List<WebElementFacade> recommendationsBlock;

    /**
     * Блок 'Преимущества для вашего бизнеса'
     */
    @FindBy(xpath = "//h2[contains(text(),'Преимущества для вашего бизнеса')]/../following-sibling::div")
    private WebElementFacade advantagesBlock;

    /**
     * Все блоки 'Преимущества для вашего бизнеса'
     */
    private final By advantagesAllBlocks = By.xpath(".//div[contains(@class,'directions__item')]");

    /**
     * Заголовок блоков
     */
    private final By advantagesTitle = By.xpath(".//span");

    /**
     * Блок 'Оставьте заявку'
     */
    @FindBy(xpath = "//div[contains(@class, 'form-limin-width')]/..")
    private WebElementFacade requestSanaudit;

    /**
     * Заголовок блока 'Оставьте заявку'
     */
    private final By requestTitle = By.xpath(".//p[contains(@class, 'title')]");

    /**
     * Описание блока 'Оставьте заявку'
     */
    private final By requestText = By.xpath(".//p/following-sibling::p");

    /**
     * Блок 'Кому подходит'
     */
    @FindBy(xpath = "//h2[contains(text(),'Кому подходит')]/../following-sibling::div")
    private WebElementFacade suitableBlock;

    /**
     * Текст с галочкой в блоке 'Оставьте заявку'
     */
    private final By suitableAllTicks = By.xpath(".//li");

    /**
     * Три блока в 'Оставьте заявку'
     */
    private final By suitableAllThreeBlocks = By.xpath(".//div[contains(@class,'directions__item')]");

    /**
     * Блок 'Наша цель'
     */
    @FindBy(xpath = "//h2[contains(text(),'цель')]/../..")
    private WebElementFacade ourGoalBlock;

    /**
     * Блок 'Контакты
     */
    @FindBy(xpath = "//h2[contains(text(),'Контакты')]/../..")
    private WebElementFacade contactsBlock;

    /**
     * Блоки с изображениями
     */
    @FindBys({@FindBy(xpath = "//div[@class='directions__item']")})
    private List<WebElementFacade> blocksWithImages;

    /**
     * Блок 'Наши тарифы'
     */
    @FindBy(xpath = "(//div[contains(@class,'service-home-row')])[5]")
    private WebElementFacade blockOurTariffs;

    /**
     * Информация о правах
     */
    @FindBy(xpath = "//p[@class='mb0']")
    private WebElementFacade copyrights;

    /**
     * Условия обучения
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'directions--three')]//div[contains(@class,'directions__item')]")})
    private List<WebElementFacade> conditionsOfStudy;

    /**
     * Имя курса
     */
    @FindBy(xpath = "//p[contains(text(),'Курс')]")
    private WebElementFacade courseName;

    /**
     * Заголовок 'Для кого'
     */
    @FindBy(xpath = "(//div[@class='article article--p0 article--mb0'])[1]")
    private WebElementFacade forWhomHeader;

    /**
     * Текст 'Для кого'
     */
    @FindBy(xpath = "(//div[@class='article article--p0 article--mb0'])[1]/..//div[contains(@class,'wrap')]")
    private WebElementFacade forWhomText;

    /**
     * Информация об аккредитации программы
     */
    @FindBy(xpath = "(//p[@class='service-home-banner__sub-title'])[2]")
    private WebElementFacade accreditationInfo;

    /**
     * Блоки 'Знать/Уметь' на странице Обучение сотрудников
     */
    @FindBys({@FindBy(xpath = "(//div[@class='service-home-answer'])[position()>2]")})
    private List<WebElementFacade> whatShouldItems;

    /**
     * Контент меню на странице 'Проверено INVITRO'
     */
    @FindBys(@FindBy(xpath = "//a[contains(@class, 'top-content-menu')]"))
    private List<WebElementFacade> contentMenuItems;

    /**
     * Контент наверху страницы 'Проверено Invitro'
     */
    @FindBy(xpath = "//div[@class='main-block']")
    private WebElementFacade topContent;

    /**
     * Название тарифа на странице 'Проверено Invitro'
     */
    @FindBy(xpath = "//div[@class='banner-support__right']")
    private WebElementFacade tariffName;

    /**
     * Круг с информацией на странице 'Проверено Invitro'
     */
    @FindBy(xpath = "//div[@class='banner-support__circle']")
    private WebElementFacade circle;

    /**
     * Изображение фона описания тарифа на странице 'Проверено Invitro'
     */
    @FindBy(xpath = "//img[@class='banner-support__background-image']")
    private WebElementFacade backgroundImage;

    /**
     * Кнопка Подключить на странице 'Проверено Invitro'
     */
    @FindBy(xpath = "//div[@class='banner-support__button']")
    private WebElementFacade connectButton;

    /**
     * Поп-ап подключиться
     */
    @FindBy(xpath = "//div[@id='popupFormConnectPromo']")
    private WebElementFacade connectPopUp;

    /**
     * Кнопка 'Далее'
     */
    @FindBy(xpath = "//form[contains(@id,'Promo')]//a[contains(@class,'js-button-next')]")
    private WebElementFacade nextBtn;

    /**
     * Вторая часть формы
     */
    @FindBy(xpath = "(//div[contains(@class, 'connect-tariff-form__step_hide')])[1]")
    private WebElementFacade secondPartForm;

    /**
     * Локатор описания чекбокса
     */
    private final By checkboxDescriptionLocator = By.xpath(".//label[@class='connect-tariff-form__label']");

    /**
     * Кнопка 'Подключить' (финальная)
     */
    @FindBy(xpath = "//a[@id='buttonpopupFormConnectPromo']")
    private WebElementFacade finalButton;

    /**
     * Локатор кнопки предыдущая форма
     */
    private final By prevButtonLocator = By.xpath("//a[contains(@class,'js-button-prev')]");

    /**
     * Кнопка закрытия поп-апа
     */
    @FindBy(xpath = "//button[@title='Close (Esc)']")
    private WebElementFacade closePopUpButton;

    /**
     * Преимущества сервиса
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'advantages__item advantages__item')]")})
    private List<WebElementFacade> advantages;

    /**
     * Блок 'Для кого наш сервис'
     */
    @FindBy(xpath = "//div[@class='for-whom__inner']")
    private WebElementFacade forWhomServiceBlock;

    /**
     * Локатор заголовка блока 'Для кого наш сервис'
     */
    private final By forWhomServiceTitleLocator = By.xpath(".//div[contains(@class,'title')]");

    /**
     * Локатор пункта 'Для кого наш сервис'
     */
    private final By forWhomServicePointLocator = By.xpath(".//li[contains(@class,'point')]");

    /**
     * Локатор блока с видео 'Для кого наш сервис'
     */
    private final By forWhomServiceVideoLocator = By.xpath(".//div[contains(@class,'video')]");

    /**
     * Верхняя часть блока 'Компания ИНВИТРО владеет экспертизой...'
     */
    @FindBy(xpath = "//div[contains(@class, 'app-services__item-first')]")
    private WebElementFacade companyHasExpertiseHeader;

    /**
     * Список блока 'Компания ИНВИТРО владеет экспертизой...'
     */
    @FindBys({@FindBy(xpath = "//div[@class='app-services__item']")})
    private List<WebElementFacade> companyHasExpertiseItems;

    /**
     * Нижняя часть блока 'Компания ИНВИТРО владеет экспертизой...'
     */
    @FindBy(xpath = "//div[contains(@class, 'app-services__item-last')]")
    private WebElementFacade companyHasExpertiseBottom;

    /**
     * Заголовок блока 'Тарифы'
     */
    @FindBy(xpath = "//div[@class='tariffs__head']")
    private WebElementFacade tariffsHead;

    /**
     * Тарифы
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'tariffs__item_')]")})
    private List<WebElementFacade> tariffsItems;

    /**
     * Заголовок 'Часто задаваемые вопросы'
     */
    @FindBy(xpath = "//h2[@class='questions__title']")
    private WebElementFacade questionsHeader;

    /**
     * Вопросы
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'quest-accord__item')]")})
    private List<WebElementFacade> questions;

    /**
     * Локатор вопроса
     */
    private final By questionLocator = By.xpath("./div[contains(@class,'header')]");

    /**
     * Локатор ответа
     */
    private final By answerLocator = By.xpath("./div[contains(@class,'answer')]");

    /**
     * Блоки 'Остались вопросы?'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'callback__inner content-container')]/div")})
    private List<WebElementFacade> callbackBlocks;

    /**
     * Первая часть футера
     */
    @FindBy(xpath = "//div[contains(@class, 'footer__top-left')]")
    private WebElementFacade leftFooter;

    /**
     * Вторая часть футера с документами
     */
    @FindBy(xpath = "//div[contains(@class, 'footer__top-right')]")
    private WebElementFacade rightFooter;

    @FindBys({@FindBy(xpath = "//a[contains(@class, 'footer__docs-item')]")})
    private List<WebElementFacade> documentsFooter;

    @FindBy(xpath = "//div[@class='footer__download-app']")
    private WebElementFacade footerDownloadApp;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка блока 'Производственный контроль для бизнеса'
     */
    public void checkSanepidauditBlock() {
        scrollTo(sanauditMainBlock);
        if (isElementDisplayed(sanauditMainBlock)) {
            List<WebElementFacade> headers = sanauditMainBlock.thenFindAll(headersSanaudit);
            for (WebElementFacade header : headers) {
                scrollTo(header);
                checkTextBlock(header,
                        "Заголовок блока 'Производственный контроль для бизнеса'");
            }
            List<WebElementFacade> texts = sanauditMainBlock.thenFindAll(descriptionsSanaudit);
            for (WebElementFacade text : texts) {
                checkTextBlock(text,
                        "Текст блока 'Производственный контроль для бизнеса'");
            }
        } else {
            Assertions.fail("Блок 'Производственный контроль для бизнеса' не отображается");
        }
    }

    /**
     * Проверка фото блока 'Производственный контроль для бизнеса'
     */
    public void checkSanepidauditPhoto() {
        checkImageBlock(sanauditMainBlock.find(imageLocator),
                "Фото блока 'Производственный контроль для бизнеса'");
    }

    /**
     * Проверка кнопки 'Заказать звонок'
     */
    public void checkSanauditCallBack() {
        final WebElementFacade button = sanauditMainBlock.find(callButtonSanaudit);
        scrollTo(button);
        checkSendRequestButton(button);
    }

    /**
     * Проверка блока 'Санэпидбезопасность'
     */
    public void checkSanauditSecurityBlock() {
        if (sanauditSecurity.size() == 4) {
            for (WebElementFacade block : sanauditSecurity) {
                final WebElementFacade header = block.find(securityHeader);
                assertElementIsDisplayed(block,
                        "Не отображается блок " + header.getText());
                checkTextBlock(header,
                        "Заголовок не отображается в блоке " + header.getText());
                checkTextBlock(block.find(securityText),
                        "Описание не отображается в блоке " + header.getText());
                checkButton(block.find(securityMoreLink),
                        "Кнопка 'Подробнее' не отображается в блоке " + header.getText());
            }
        } else {
            Assertions.fail("В блоке 'Санэпидбезопасность' количество блоков " +
                    "не соответствует ожидаемому (равному 4)");
        }
    }

    /**
     * Проверка блока 'Комплексный подход'
     */
    public void checkSanauditIntegratedApproach() {
        scrollTo(integratedApproachBlock);
        if (isElementDisplayed(integratedApproachBlock)) {
            checkSendRequestButton(integratedApproachBlock.find(callButtonSanaudit));
        } else {
            Assertions.fail("Блок 'Комплексный подход' не отображается");
        }
    }

    /**
     * Проверка ссылок в блоке 'Соблюдение рекомендаций РОСПОТРЕБНАДЗОРа при COVID-19'
     */
    public void checkSanauditRecommendations() {
        for (WebElementFacade link : recommendationsBlock) {
            scrollTo(link);
            checkTextBlock(link,
                    "Ссылка в блоке 'Соблюдение рекомендаций РОСПОТРЕБНАДЗОРа при COVID-19'");
        }
    }

    /**
     * Проверка блока 'Преимущества для вашего бизнеса'
     */
    public void checkSanauditAdvantages() {
        scrollTo(advantagesBlock);
        if (isElementDisplayed(advantagesBlock)) {
            List<WebElementFacade> allBlocks = advantagesBlock.thenFindAll(advantagesAllBlocks);
            for (WebElementFacade block : allBlocks) {
                scrollTo(block);
                final WebElementFacade title = block.find(advantagesTitle);
                assertElementIsDisplayed(block,
                        "Не отображается блок " + title.getText());
                checkTextBlock(title,
                        "Заголовок не отображается в блоке " + title.getText());
                checkImageBlock(block.find(imageLocator),
                        "Иконка не отображается в блоке " + title.getText());
                checkTextBlock(block.find(descriptionsSanaudit),
                        "Описание не отображается в блоке " + title.getText());
            }
        }
    }

    /**
     * Проверка блока 'Оставьте заявку'
     */
    public void checkSanauditRequest() {
        scrollTo(requestSanaudit);
        if (isElementDisplayed(requestSanaudit)) {
            checkTextBlock(requestSanaudit.find(requestTitle),
                    "Заголовок блока 'Оставьте заявку' не отображается");
            checkTextBlock(requestSanaudit.find(requestText),
                    "Описание блока 'Оставьте заявку' не отображается");
            checkSendRequestButton(requestSanaudit.find(callButtonSanaudit));
        } else {
            Assertions.fail("Блок 'Оставьте заявку' не отображается");
        }
    }

    /**
     * Проверка блока 'Кому подходит'
     */
    public void checkSanauditSuitable() {
        scrollTo(suitableBlock);
        if (isElementDisplayed(suitableBlock)) {
            // Проверка текста с галочкой
            final List<WebElementFacade> texts = suitableBlock.thenFindAll(suitableAllTicks);
            for (WebElementFacade text : texts) {
                checkTextBlock(text,
                        "Один из текстов в блоке 'Кому подходит'");
            }
            // Проверка трех блоков с иконками и текстом
            final List<WebElementFacade> blocks = suitableBlock.thenFindAll(suitableAllThreeBlocks);
            for (WebElementFacade block : blocks) {
                WebElementFacade title = block.find(advantagesTitle);

                assertElementIsDisplayed(block,
                        "Не отображается блок " + title.getText());
                checkTextBlock(title,
                        "Заголовок не отображается в блоке " + title.getText());
                checkImageBlock(block.find(imageLocator),
                        "Иконка не отображается в блоке " + title.getText());
                checkTextBlock(block.find(descriptionsSanaudit),
                        "Описание не отображается в блоке " + title.getText());
            }
        }
    }

    /**
     * Проверка блока 'Наша цель'
     */
    public void checkSanauditOurGoal() {
        scrollTo(ourGoalBlock);
        checkTextBlock(ourGoalBlock,
                "Блок 'Наша цель'");
    }

    /**
     * Проверка блока 'Контакты'
     */
    public void checkSanauditContacts() {
        scrollTo(contactsBlock);
        checkTextBlock(contactsBlock,
                "Блок 'Контакты'");
    }

    /**
     * Проверка блоков с изображениями
     */
    public void checkSEAOurCare() {
        for (WebElementFacade blockWithImage : blocksWithImages) {
            checkTextBlock(blockWithImage,
                    "Текст блока с картинкой");
            checkImageBlock(blockWithImage.find(imageLocator),
                    "Изображение блока");
        }
    }

    /**
     * Переход на страницу 'Производственный контроль'
     */
    public void openProductionControl() {
        scrollTo(productionControlLink);
        checkTextBlock(productionControlLink,
                "'Производственный контроль'");
        productionControlLink.click();
    }

    /**
     * Проверка блока 'Наши тарифы'
     */
    public void checkOurTariffs() {
        scrollTo(blockOurTariffs);
        checkTextBlock(blockOurTariffs,
                "Блок 'Наши тарифы'");
    }

    /**
     * Проверка блока с информацией о правах
     */
    public void checkCopyrights() {
        scrollTo(copyrights);
        checkTextBlock(copyrights,
                "Блок с информацией о правах");
    }

    /**
     * Проверка условий обучения
     */
    public void checkConditionsOfStudy() {
        scrollTo(courseName);
        checkTextBlock(courseName,
                "Наименование курса");
        for (WebElementFacade condition : conditionsOfStudy) {
            scrollTo(condition);
            checkTextBlock(condition,
                    "Условие курса");
            checkImageBlock(condition.find(imageLocator),
                    "Изображение условия");
        }
    }

    /**
     * Проверить блок 'Для кого'
     */
    public void checkBlockForWhom() {
        scrollTo(forWhomHeader);
        checkTextBlock(forWhomHeader,
                "Заголовок 'Для кого'");
        checkTextBlock(forWhomText,
                "Текст 'Для кого'");
    }

    /**
     * Проверить заголовок 'Программа аккредитована...'
     */
    public void checkAccreditation() {
        scrollTo(accreditationInfo);
        checkTextBlock(accreditationInfo,
                "Заголовок 'Программа аккредитована'");
    }

    /**
     * Проверить блок 'Знать/Уметь'
     */
    public void checkBlockBeAbleAndKnow() {
        for (WebElementFacade whatShould : whatShouldItems) {
            scrollTo(whatShould);
            checkTextBlock(whatShould,
                    "Текст блока 'Знать/Уметь'");
        }
    }

    /**
     * Возвращает пункты контент меню
     * @return Список строк пункт контент меню
     */
    public List<String> getContentMenuItems() {
        List<String> result = new ArrayList<>();
        for (WebElementFacade contentMenuItem : contentMenuItems) {
            result.add(contentMenuItem.getText());
        }
        return result;
    }

    /**
     * Проверка верхнего блока
     */
    public void checkTopBlockDescrInstrument() {
        scrollTo(topContent);
        checkTextBlock(topContent,
                "Верхний блок");
        checkImageBlock(topContent.find(imageLocator),
                "Изображение верхнего блока");
    }

    /**
     * Проверка блока с названием тарифа
     */
    public void checkTariffName() {
        scrollTo(backgroundImage);
        checkImageBlock(backgroundImage,
                "Фон блока с названием тарифа");
        checkTextBlock(tariffName,
                "Название тарифа");
        checkTextBlock(circle,
                "Круг с информацией");
        checkButton(connectButton,
                "Кнопка 'Подключить'");
    }

    /**
     * Клик по кнопке 'Подключить'
     */
    public void pressConnectBtn() {
        scrollTo(connectButton);
        connectButton.click();
        connectPopUp.withTimeoutOf(10, ChronoUnit.SECONDS).waitUntilVisible();
    }

    /**
     * Нажать 'Далее' на первой части формы подключения тарифа
     */
    public void pressNextOnConnectTariffForm() {
//        scrollTo(nextBtn);
        hideKeyboard();
        checkTextBlock(nextBtn,
                "Кнопка 'Далее'");
        nextBtn.click();
        secondPartForm.withTimeoutOf(10, ChronoUnit.SECONDS).waitUntilVisible();
    }

    /**
     * Проверить чекбоксы на второй части формы подключения тарифа
     */
    public void checkCheckboxes() {
        final List<WebElementFacade> checkboxDescriptions = secondPartForm.thenFindAll(checkboxDescriptionLocator);
        for (WebElementFacade checkboxDescription : checkboxDescriptions) {
            checkTextBlock(checkboxDescription,
                    "Текст у чекбокса");
            final List<WebElementFacade> links = checkboxDescription.thenFindAll(By.xpath(".//a"));
            links.forEach(this::checkLinkInAnotherWindow);
        }
    }

    /**
     * Проверка кнопок на второй части формы подключения тарифа
     */
    public void checkButtonsSecondPart() {
        checkButton(finalButton,
                "Кнопка 'Подключить'");
        final WebElementFacade prevButton = secondPartForm.find(prevButtonLocator);
        checkButton(prevButton,
                "Кнопка 'Назад'");
        clickOn(prevButton);
        nextBtn.withTimeoutOf(10, ChronoUnit.SECONDS).waitUntilVisible();
    }

    /**
     * Закрыть поп-ап подключения тарифа
     */
    public void closePopUp() {
        checkButton(closePopUpButton,
                "Кнопка закрытия поп-апа");
        closePopUpButton.click();
    }

    /**
     * Проверяет статистические данные на странице
     */
    public void checkStatisticData() {
        for (WebElementFacade advantage : advantages) {
            scrollTo(advantage);
            checkTextBlock(advantage,
                    "Статистический блок");
            checkImageBlock(advantage.find(imageLocator),
                    "Изображение");
        }
    }

    /**
     * Проверить блок 'Для кого наш сервис'
     */
    public void checkForWhomService() {
        scrollTo(forWhomServiceBlock);
        final WebElementFacade forWhomServiceTitle = this.forWhomServiceBlock.find(forWhomServiceTitleLocator);
        checkTextBlock(forWhomServiceTitle,
                "Заголовок 'Для кого наш сервис'");

        final List<WebElementFacade> forWhomServicePoints = forWhomServiceBlock.thenFindAll(forWhomServicePointLocator);
        for (WebElementFacade forWhomServicePoint : forWhomServicePoints) {
            checkTextBlock(forWhomServicePoint,
                    "Пункт списка");
            checkImageBlock(forWhomServicePoint.find(imageLocator),
                    "Изображение");
        }
        assertElementIsDisplayed(forWhomServiceBlock.find(forWhomServiceVideoLocator),
                "Блок с видео не отображается");
    }

    /**
     * Проверка блока 'Компания ИНВИТРО владеет экспертизой...'
     */
    public void checkCompanyHasExpertise() {
        scrollTo(companyHasExpertiseHeader);
        checkTextBlock(companyHasExpertiseHeader,
                "Верхняя часть блока 'Компания ИНВИТРО владеет экспертизой...'");
        for (WebElementFacade item : companyHasExpertiseItems) {
            scrollTo(item);
            checkTextBlock(item,
                    "Пункт блока 'Компания ИНВИТРО владеет экспертизой...'");
            checkImageBlock(item.find(imageLocator),
                    "Изображение пункта блока 'Компания ИНВИТРО владеет экспертизой...'");
        }
        checkTextBlock(companyHasExpertiseBottom,
                "Верхняя часть блока 'Компания ИНВИТРО владеет экспертизой...'");
    }

    /**
     * Проверка блока 'Тарифы'
     */
    public void checkBlockTariffs() {
        scrollTo(tariffsHead);
        checkTextBlock(tariffsHead,
                "Заголовок блока 'Тарифы'");
        for (WebElementFacade tariff : tariffsItems) {
            checkTextBlock(tariff,
                    "Тариф");
        }
    }

    /**
     * Проверка блока 'Часто задаваемые вопросы'
     */
    public void checkBlockFAQ() {
        scrollTo(questionsHeader);
        checkTextBlock(questionsHeader,
                "Заголовок 'Часто задаваемые вопросы'");
        for (WebElementFacade question : questions) {
            final WebElementFacade questionHeader = question.find(questionLocator);
            scrollTo(questionHeader);
            checkTextBlock(questionHeader,
                    "Вопрос");

            final WebElementFacade answer = question.find(answerLocator);
            Assertions.assertThat(answer.isDisplayed())
                    .as("Ответ отображается")
                    .isFalse();

            questionHeader.click();
            withTimeoutOf(2, ChronoUnit.SECONDS)
                    .doWait()
                    .withMessage("Ответ не открылся")
                    .until(driver->!answer.getText().isEmpty());
            checkTextBlock(answer,
                    "Ответ");

            questionHeader.click();
            answer.waitUntilNotVisible();
        }
    }

    /**
     * Проверка блоков 'Остались вопросы?'
     */
    public void checkCallbackBlocks() {
        for (WebElementFacade callback : callbackBlocks) {
            scrollTo(callback);
            checkTextBlock(callback,
                    "Блок 'Остались вопросы?'");
        }
    }

    public void checkFooter() {
        scrollTo(leftFooter);
        checkTextBlock(leftFooter,
                "Блок футера с адресом");
        checkTextBlock(rightFooter,
                "Блок футера с документами");
        for (WebElementFacade document : documentsFooter) {
            scrollTo(document);
            checkTextBlock(document,
                    "Ссылка на документ");
            checkLinkInAnotherWindow(document);
        }
        scrollTo(footerDownloadApp);
        checkTextBlock(footerDownloadApp,
                "Блок футера с ссылками на приложения");
        final List<WebElementFacade> images = footerDownloadApp.thenFindAll(imageLocator);
        for (WebElementFacade image : images) {
            final WebElementFacade imageStyle = image.find(By.xpath("./.."));
            if (imageStyle.getAttribute("style") == null) {
                checkImageBlock(image,
                        "Изображение со ссылкой");
                return;
            } else if (!imageStyle.getAttribute("style").contains("display: none")) {
                checkImageBlock(image,
                        "Изображение со ссылкой");
                return;
            }
        }
        Assertions.fail("Ни одна з иконок для скачиваний не отображается");
    }
}