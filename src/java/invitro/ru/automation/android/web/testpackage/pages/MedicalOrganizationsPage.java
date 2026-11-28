package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.android.web.testpackage.data.Checkable;
import invitro.ru.automation.core.DevicePool;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MedicalOrganizationsPage extends MobilePage {

/////////////////////////////////////////////////// Xpath's \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    /**
     * Блок 'Станьте партнером'
     */
    @FindBy(xpath = "//div[contains(@class,'service-home-about--med')]")
    private WebElementFacade partnerBlock;

    /**
     * Локатор кнопки 'Отправить заявку'
     */
    private final By partnerBlockSendButton = By.xpath(".//button[contains(@class, ' popupBtnMainMedical')]/span");

    /**
     * Локатор кнопки 'Антитела при COVID-19'
     */
    private final By partnerBlockAntibodiesButton = By.xpath(".//button[contains(@class, 'popupBtnAntibody')]/span");

    /**
     * Локатор кнопки 'Акции'
     */
    private final By partnerBlockPromoButton = By.xpath(".//a[contains(@class, 'btn-medical-actions')]/span");

    /**
     * Блок 'ИНВИТРО – надежный партнер'
     */
    @FindBy(xpath = "//div[contains(@class, 'content-block--offset-top')]")
    private WebElementFacade reliableBlock;

    /**
     * Локатор блоков со статистикой
     */
    private final By reliableBlockItems = By.xpath(".//div[contains(@class, 'main__items')]/div");

    /**
     * Локатор цифры в статистике
     */
    private final By itemFigures = By.xpath("./span[contains(@class, 'figure')]");

    /**
     * Блок 'более 2000 лабораторных исследований'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[1]")
    private WebElementFacade laboratoryBlock;

    /**
     * Локатор заголовка
     */
    private final By headerLocator = By.xpath(".//h2");

    /**
     * Локатор текста
     */
    private final By laboratoryBlockText = By.xpath(".//div[contains(@class, 'column-wrap')]");

    /**
     * Блок 'Качество подтверждено!'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[2]")
    private WebElementFacade qualityBlock;

    /**
     * Локатор блоков
     */
    private final By itemBlocks = By.xpath(".//div[contains(@class, 'column-half')]");

    /**
     * Локатор текста блоков
     */
    private final By itemsText = By.xpath(".//p");

    /**
     * Локатор заголовка блоков
     */
    private final By itemsTitle = By.xpath(".//span[contains(@class, 'title')]");

    /**
     * Локатор картинки
     */
    private final By imageLocator = By.xpath(".//img");

    /**
     * Блок 'Наше оборудование'
     */
    @FindBy(xpath = "//div[contains(@class, 'container pt0')]")
    private WebElementFacade equipmentBlock;

    /**
     * Блок 'Партнерская программа ИНВИТРО'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[4]")
    private WebElementFacade affiliateBlock;

    /**
     * Блок 'Возможность направлять'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[5]")
    private WebElementFacade networkBlock;

    /**
     * Локатор блоков в блоке 'Возможность направлять'
     */
    private final By networkBlockItems = By.xpath(".//div[contains(@class, 'super-list__item')]");

    /**
     * Блок 'Преимущества сотрудничества'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[6]")
    private WebElementFacade benefitsBlock;

    /**
     * Локатор маркированного списка
     */
    private final By bulletLocator = By.xpath(".//li");

    /**
     * Локатор описания в блоке
     */
    private final By benefitsBlockText = By.xpath(".//div[contains(@class, 'main__text')]");

    /**
     * Блок 'Автоматизируем работу с клиентами'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[8]")
    private WebElementFacade automateBlock;

    /**
     * Локатор блоков
     */
    private final By automateBlockItems = By.xpath(".//div[contains(@class, 'item')]");

    /**
     * Блок 'Личный кабинет корпоративного клиента'
     */
    @FindBy(xpath = "(//div[contains(@class, 'service-home-row')])[9]")
    private WebElementFacade personalBlock;

    /**
     * Блок 'Более 5500+ медучреждений в России'
     */
    @FindBy(xpath = "(//section/div[contains(@class, 'show-block-wrap')])[1]")
    private WebElementFacade medicalBlock;

    /**
     * Блок 'Отзывы'
     */
    @FindBy(xpath = "(//section/div[contains(@class, 'show-block-wrap')])[2]")
    private WebElementFacade feedbackBlock;

    /**
     * Блоки в 'Наше оборудование', 'Более 5500+ медучреждений в России', 'Отзывах'
     */
    private final By companiesBlocks = By.xpath(".//div[contains(@class, 'slick-track')]/div[contains(@class,'slick-slide')]");

    /**
     * Стрелка справо в 'Наше оборудование', 'Более 5500+ медучреждений в России', 'Отзывах'
     */
    private final By arrowNextBlock = By.xpath(".//div[contains(@class, 'btn--next')]");

    /**
     * Кнопка 'Отправить заявку'
     */
    @FindBy(xpath = "//div[@class='service-home-block']/div/div/div/button")
    private WebElementFacade buttonSendRequest;

    /**
     * Форма 'Отправить заявку'
     */
    @FindBy(xpath = "//div[@class='popup-block popup-block--pb70']")
    private WebElementFacade formSendRequest;

    /**
     * Заголовок формы 'Отправить заявку'
     */
    @FindBy(xpath = "//div[@class='popup-block popup-block--pb70']/h2")
    private WebElementFacade headerFormSendRequest;

    /**
     * Кнопка 'Отправить заявку' на форме 'Отправить заявку'
     */
    @FindBy(xpath = "//div[@class='popup-block popup-block--pb70']//button[@class='btn-icon btn-icon--fill js-button-submit']")
    private WebElementFacade buttonOnFormSendRequest;

    /**
     * Кнопка 'Отправить заявку' на форме 'Антитела при Covid-19'
     */
    @FindBy(xpath = "//div[@class='popupAntibody_form-inputs']//button[@value='Отправить заявку']")
    private WebElementFacade buttonOnFormAntiCovid;

    /**
     * Кнопка 'Перезвонить'
     */
    @FindBy(xpath = "//div[@class='subscribe__right']/div/div/button")
    private WebElementFacade buttonCallBack;

    /**
     * Кнопка 'Отправить заявку' на форме 'Перезвонить'
     */
    @FindBy(xpath = "//button[@value='Перезвонить']")
    private WebElementFacade buttonOnFormCallBack;

///////////////////////////////////////////////// Методы \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    /**
     * Проверка отображения блока 'Станьте партнером'
     */
    public void checkBlockPartner() {
        scrollTo(partnerBlock);
        assertElementIsDisplayed(partnerBlock,
                "Блок 'Станьте партнером' не отображается");

        final WebElementFacade sendButton = partnerBlock.find(partnerBlockSendButton);
        assertElementIsDisplayed(sendButton,
                "Кнопка 'Отправить заявку' блока 'Станьте партнером' не отображается");
        Assertions.assertThat(sendButton.isClickable())
                .as("Кнопка 'Отправить заявку' блока 'Станьте партнером' не кликабельна")
                .isTrue();

        final WebElementFacade antibodiesButton = partnerBlock.find(partnerBlockAntibodiesButton);
        assertElementIsDisplayed(antibodiesButton,
                "Кнопка 'Антитела при COVID-19' блока 'Станьте партнером' не отображается");
        Assertions.assertThat(antibodiesButton.isClickable())
                .as("Кнопка 'Антитела при COVID-19' блока 'Станьте партнером' не кликабельна")
                .isTrue();

        final WebElementFacade promoButton = partnerBlock.find(partnerBlockPromoButton);
        assertElementIsDisplayed(promoButton,
                "Кнопка 'Акции' блока 'Станьте партнером' не отображается");
        Assertions.assertThat(promoButton.isClickable())
                .as("Кнопка 'Акции' блока 'Станьте партнером' не кликабельна")
                .isTrue();
    }

    /**
     * Проверка отображения блока 'ИНВИТРО - надежный партнер'
     */
    public void checkReliableBlock() {
        scrollTo(reliableBlock);
        assertElementIsDisplayed(reliableBlock,
                "Блок 'ИНВИТРО - надежный партнер' не отображается");

        final List<WebElementFacade> items = reliableBlock.thenFindAll(reliableBlockItems);
        for (WebElementFacade item : items) {
            scrollTo(item);
            assertElementIsDisplayed(item,
                    "Один из блоков в статистике 'ИНВИТРО - надежный партнер' не отображается");

            final WebElementFacade figure = item.find(itemFigures);
            assertElementIsDisplayed(figure,
                    "Цифра в одном из блоков 'ИНВИТРО - надежный партнер' не отображается");

            final WebElementFacade title = item.find(itemsTitle);
            assertElementIsDisplayed(title,
                    "Заголовок в одном из блоков 'ИНВИТРО - надежный партнер' не отображается");
            assertTextIsNotBlank(title,
                    "Заголовок в одном из блоков 'ИНВИТРО - надежный партнер' пустой");
        }
    }

    /**
     * Проверка отображения блока 'более 2000 лабораторных исследований'
     */
    public void checkLaboratoryBlock() {
        scrollTo(laboratoryBlock);
        assertElementIsDisplayed(laboratoryBlock,
                "Блок 'более 2000 лабораторных исследований' не отображается");

        final WebElementFacade header = laboratoryBlock.find(headerLocator);
        assertElementIsDisplayed(header,
                "Заголовок блока 'более 2000 лабораторных исследований' не отображается");
        assertTextIsNotBlank(header,
                "Заголовок блока 'более 2000 лабораторных исследований' пустой");

        final WebElementFacade text = laboratoryBlock.find(laboratoryBlockText);
        assertElementIsDisplayed(text,
                "Текст блока 'более 2000 лабораторных исследований' не отображается");
        assertTextIsNotBlank(text,
                "Текст блока 'более 2000 лабораторных исследований' пустой");
    }

    /**
     * Проверка отображения блока 'Качество подтверждено!'
     */
    public void checkQualityBlock() {
        scrollTo(qualityBlock);
        assertElementIsDisplayed(qualityBlock,
                "Блок 'Качество подтверждено!' не отображается");

        final WebElementFacade header = qualityBlock.find(headerLocator);
        assertElementIsDisplayed(header,
                "Заголовок блока 'Партнерская программа ИНВИТРО' не отображается");
        assertTextIsNotBlank(header,
                "Заголовок блока 'Партнерская программа ИНВИТРО' пустой");

        final List<WebElementFacade> elements = qualityBlock.thenFindAll(itemBlocks);
        for (WebElementFacade element : elements) {
            assertElementIsDisplayed(element,
                    "Один из блоков в блоке 'Качество подтверждено!' не отображается");

            final WebElementFacade icon = element.find(imageLocator);
            assertElementIsDisplayed(icon,
                    "Иконка блока не отображается");
            assertIsImageOpened(icon,
                    "Иконка блока не открывается");

            final WebElementFacade title = element.find(itemsTitle);
            assertElementIsDisplayed(title,
                    "Заголовок в блоке не отображается");
            assertTextIsNotBlank(title,
                    "Заголовок в блоке пустой");

            final WebElementFacade text = element.find(itemsText);
            assertElementIsDisplayed(text,
                    "Текст в блоке не отображается");
            assertTextIsNotBlank(text,
                    "Текст блока пустой");
        }
    }

    /**
     * Проверка отображения блока 'Партнерская программа ИНВИТРО'
     */
    public void checkAffiliateBlock() {
        scrollTo(affiliateBlock);
        assertElementIsDisplayed(affiliateBlock,
                "Блок 'Партнерская программа ИНВИТРО' не отображается");

        final WebElementFacade header = affiliateBlock.find(headerLocator);
        assertElementIsDisplayed(header,
                "Заголовок блока 'Партнерская программа ИНВИТРО' не отображается");
        assertTextIsNotBlank(header,
                "Заголовок блока 'Партнерская программа ИНВИТРО' пустой");

        final List<WebElementFacade> elements = affiliateBlock.thenFindAll(itemBlocks);
        for (WebElementFacade element : elements) {
            assertElementIsDisplayed(element,
                    "Один из блоков в блоке 'Партнерская программа ИНВИТРО' не отображается");

            final WebElementFacade icon = element.find(imageLocator);
            assertElementIsDisplayed(icon,
                    "Иконка блока не отображается");
            assertIsImageOpened(icon,
                    "Иконка блока не открывается");

            final WebElementFacade title = element.find(itemsTitle);
            assertElementIsDisplayed(title,
                    "Заголовок в блоке не отображается");
            assertTextIsNotBlank(title,
                    "Заголовок в блоке пустой");

            final WebElementFacade text = element.find(itemsText);
            assertElementIsDisplayed(text,
                    "Текст в блоке не отображается");
            assertTextIsNotBlank(text,
                    "Текст блока пустой");
        }
    }

    /**
     * Проверка отображения блока 'Возможность направлять'
     */
    public void checkPossibilityBlock() {
        scrollTo(networkBlock);
        assertElementIsDisplayed(networkBlock,
                "Блок 'Возможность направлять' не отображается");

        final WebElementFacade header = networkBlock.find(headerLocator);
        assertElementIsDisplayed(header,
                "Заголовок блока 'Возможность направлять' не отображается");
        assertTextIsNotBlank(header,
                "Заголовок блока 'Возможность направлять' пустой");

        final List<WebElementFacade> items = networkBlock.thenFindAll(networkBlockItems);
        for (WebElementFacade item : items) {
            scrollTo(item);
            assertElementIsDisplayed(item,
                    "Один из блоков в блоке 'Возможность направлять' не отображается");

            final WebElementFacade figure = item.find(itemFigures);
            assertElementIsDisplayed(figure,
                    "Цифра в блоке 'Возможность направлять' не отображается");

            final WebElementFacade text = item.find(itemsText);
            assertElementIsDisplayed(text,
                    "Текст в блоке 'Возможность направлять' не отображается");
            assertTextIsNotBlank(text,
                    "Текст в блоке 'Возможность направлять' пустой");
        }
    }

    /**
     * Проверка отображения блока 'Преимущества сотрудничества'
     */
    public void checkBenefitsBlock() {
        scrollTo(benefitsBlock);
        assertElementIsDisplayed(benefitsBlock,
                "Блок 'Преимущества сотрудничества' не отображается");

        final WebElementFacade header = benefitsBlock.find(headerLocator);
        assertElementIsDisplayed(header,
                "Заголовок блока 'Преимущества сотрудничества' не отображается");
        assertTextIsNotBlank(header,
                "Заголовок блока 'Преимущества сотрудничества' пустой");

        final WebElementFacade text = benefitsBlock.find(benefitsBlockText);
        assertElementIsDisplayed(text,
                "Текст блока 'Преимущества сотрудничества' не отображается");
        assertTextIsNotBlank(text,
                "Текст блока 'Преимущества сотрудничества' пустой");

        final List<WebElementFacade> bulletList = benefitsBlock.thenFindAll(bulletLocator);
        for (WebElementFacade element : bulletList) {
            scrollTo(element);
            assertElementIsDisplayed(element,
                    "Один из пунктов маркированного списка блока 'Преимущества сотрудничества' отсутствует");
            assertTextIsNotBlank(element,
                    "Один из пунктов маркированного списка блока 'Преимущества сотрудничества' пустой");
        }
    }

    /**
     * Проверка отображения блока 'Автоматизируем работу с клиентами'
     */
    public void checkAutomateBlock() {
        scrollTo(automateBlock);
        assertElementIsDisplayed(automateBlock,
                "Блок 'Автоматизируем работу с клиентами' не отображается");

        final WebElementFacade header = automateBlock.find(headerLocator);
        assertElementIsDisplayed(header,
                "Заголовок блока 'Автоматизируем работу с клиентами' не отображается");
        assertTextIsNotBlank(header,
                "Заголовок блока 'Автоматизируем работу с клиентами' пустой");

        final List<WebElementFacade> items = automateBlock.thenFindAll(automateBlockItems);
        for (WebElementFacade item : items) {
            scrollTo(item);
            assertElementIsDisplayed(item,
                    "Один из блоков в блоке 'Автоматизируем работу с клиентами' не отображается");

            final WebElementFacade icon = item.find(imageLocator);
            assertElementIsDisplayed(icon,
                    "Иконка блока не отображается");
            assertIsImageOpened(icon,
                    "Иконка блока не открывается");

            final WebElementFacade text = item.find(itemsText);
            assertElementIsDisplayed(text,
                    "Текст в блоке 'Автоматизируем работу с клиентами' не отображается");
            assertTextIsNotBlank(text,
                    "Текст в блоке 'Автоматизируем работу с клиентами' пустой");
        }
    }

    /**
     * Проверка отображения блока 'Личный кабинет корпоративного клиента'
     */
    public void checkLKCorporateClientBlock() {
        scrollTo(personalBlock);
        assertElementIsDisplayed(personalBlock,
                "Блок 'Личный кабинет корпоративного клиента' не отображается");

        final WebElementFacade header = personalBlock.find(headerLocator);
        assertElementIsDisplayed(header,
                "Заголовок блока 'Личный кабинет корпоративного клиента' не отображается");
        assertTextIsNotBlank(header,
                "Заголовок блока 'Личный кабинет корпоративного клиента' пустой");

        final List<WebElementFacade> bulletList = personalBlock.thenFindAll(bulletLocator);
        for (WebElementFacade element : bulletList) {
            scrollTo(element);
            assertElementIsDisplayed(element,
                    "Один из пунктов маркированного списка блока 'Личный кабинет корпоративного клиента' отсутствует");
            assertTextIsNotBlank(element,
                    "Один из пунктов маркированного списка блока 'Личный кабинет корпоративного клиента' пустой");
        }
    }

    /**
     * Проверка слайдера в блоке 'Наше оборудование'
     */
    public void checkEquipmentBlock() {
        scrollTo(equipmentBlock);
        checkSliderCompanies(equipmentBlock.thenFindAll(companiesBlocks), equipmentBlock.find(arrowNextBlock), (block, message) -> {
            WebElementFacade image = block.find(imageLocator);
            checkImageBlock(image, message);
        });
    }

    /**
     * Проверка слайдера в блоке 'Более 5500+ медучреждений в России и странах СНГ сотрудничают с ИНВИТРО'
     */
    public void checkMedicalBlock() {
        scrollTo(medicalBlock);
        checkSliderCompanies(medicalBlock.thenFindAll(companiesBlocks), medicalBlock.find(arrowNextBlock), (block, message) -> {
            WebElementFacade image = block.find(imageLocator);
            checkImageBlock(image, message);
        });
    }

    private void checkSliderCompanies(List<WebElementFacade> allBlocksEquipment, WebElementFacade buttonNext, Checkable checkMethod) {
        if (allBlocksEquipment.size() > 0) {
            final WebElementFacade parentBlock = allBlocksEquipment.get(0).find(By.xpath("./../.."));
            for (int i = 0; i < allBlocksEquipment.size(); i++) {
                final WebElementFacade block = allBlocksEquipment.get(i);
                if (!block.isDisplayed()) {
                    if (DevicePool.isIos) {
                        specialJSClick(buttonNext);
                    }
                    if (DevicePool.isAndroid) {
                        actionClick(buttonNext);
                    }
                    waitEndSlidingRight(parentBlock, block);
                }
                checkMethod.check(block, "Блок №" + i);
            }
        }
    }

    /**
     * Проверка слайдера в блоке 'Отзывах'
     */
    public void checkFeedbackBlock() {
        scrollTo(feedbackBlock);
        checkSliderCompanies(feedbackBlock.thenFindAll(companiesBlocks), feedbackBlock.find(arrowNextBlock), this::checkTextBlock);
    }

    /**
     * Проверка кнопки 'Отправить заявку'
     */
    public void clickOnButtonSendRequest() {
        scrollTo(buttonSendRequest);
        Assertions.assertThat(isElementDisplayed(buttonSendRequest))
                .as("Кнопка 'Отправить заявку' не отображается")
                .isTrue();
        clickOn(buttonSendRequest);
    }

    /**
     * Проверка формы 'Отправить заявку'
     */
    public void checkFormSendRequest() {
        assertElementIsDisplayed(formSendRequest,
                "Форма 'Отправить заявку' не отображается");
    }

    /**
     * Проверка заголовка формы 'Отправить заявку'
     */
    public void checkHeaderFormSendRequest() {
        assertElementIsDisplayed(headerFormSendRequest,
                "Заголовок формы 'Отправить заявку' не отображается");
        assertTextIsNotBlank(headerFormSendRequest,
                "Заголовок формы 'Отправить заявку' пустой");
    }

    /**
     * Проверка кнопки на форме 'Отправить заявку'
     */
    public void checkButtonOnFormSendRequest() {
        assertElementIsDisplayed(buttonOnFormSendRequest,
                "Кнопка 'Отправить заявку' на форме 'Отправить заявку' не отображается");
    }

    /**
     * Проверка кнопки на форме 'Антитела при Covid-19'
     */
    public void checkButtonFormAntiCovid() {
        assertElementIsDisplayed(buttonOnFormAntiCovid,
                "Кнопка 'Отправить заявку' на форме 'Антитела при Covid-19' не отображается");
        Assertions.assertThat(buttonOnFormAntiCovid.isClickable())
                .as("Кнопка 'Отправить заявку' на форме 'Антитела при Covid-19' не кликабельна")
                .isTrue();
    }

    /**
     * Проверка кнопки 'Перезвонить'
     */
    public void clickOnButtonCallBack() {
        scrollTo(buttonCallBack);
        assertElementIsDisplayed(buttonCallBack,
                "Кнопка 'Перезвонить' не отображается");
        clickOn(buttonCallBack);
    }

    /**
     * Проверка кнопки на форме 'Перезвонить'
     */
    public void checkButtonOnFormCallBack() {
        assertElementIsDisplayed(buttonOnFormCallBack,
                "Кнопка 'Отправить заявку' на форме 'Перезвонить' не отображается");
        Assertions.assertThat(buttonOnFormCallBack.isClickable())
                .as("Кнопка Отправить заявку не кликабельна")
                .isTrue();
    }
}