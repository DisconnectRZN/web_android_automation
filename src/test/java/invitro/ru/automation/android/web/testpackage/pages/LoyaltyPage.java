package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class LoyaltyPage extends MobilePage {

//----------------------------------------------------- X'path -------------------------------------------------------//

    /**
     * Блок с баннером и заголовком
     */
    @FindBy(xpath = "//div[contains(@class, 'main_banner_wrap')]")
    private WebElementFacade mainBannerBlock;

    /**
     * Кнопки на баннере
     */
    final private By buttonsBanner = By.xpath(".//div[(contains(@class,'btnBlock')) or (contains(@class,'linkBlock'))]/span");

    /**
     * Локатор заголовка
     */
    final private By headerLocator = By.xpath(".//h1");

    /**
     * Локатор изображения
     */
    final private By imageLocator = By.xpath(".//img");

    /**
     * Локатор изображения на баннере
     */
    final private By imageBanner = By.xpath(".//img[contains(@class,'main')]");

    /**
     * Локатор текста
     */
    final private By descriptionLocator = By.xpath(".//p");

    /**
     * Блок 'Здоровый кэшбэк: просто и выгодно'
     */
    @FindBy(xpath = "//div[contains(@class, 'loyalty_features-wrapper')]")
    private WebElementFacade simpleBlock;

    /**
     * Локатор заголовка в блоке
     */
    final private By titleLocator = By.xpath(".//h3");

    /**
     * Локатор текста в блоке
     */
    final private By textLocator = By.xpath(".//div[contains(@class, 'features_subhead')]");

    /**
     * Локатор блоков
     */
    final private By simpleItems = By.xpath(".//div[contains(@class, 'features_list')]");

    /**
     * Блок 'Как пользоваться программой'
     */
    @FindBy(xpath = "//div[contains(@class, 'how_use_slider')]")
    private WebElementFacade useProgramBlock;

    /**
     * Локатор заголовка в блоке
     */
    final private By captionLocator = By.xpath(".//h2");

    /**
     * Локатор блоков в слайдере в блоке
     */
    final private By sliderLocator = By.xpath(".//div[contains(@class, 'slick-track')]/div[contains(@class, 'slick-slide')]");

    /**
     * Блок 'Новым клиентам Инвитро'
     */
    @FindBy(xpath = "//div[@class= 'for_new_client']")
    private WebElementFacade newClientBlock;

    /**
     * Локатор заголовка в блоке
     */
    final private By headlineLocator = By.xpath(".//h4");

    /**
     * Локатор маркированного списка в блоке
     */
    final private By newClientBlockInfo = By.xpath(".//div[contains(@class, 'graph_block')]/div");

    /**
     * Локатор текста в блоке
     */
    final private By newClientBlockText = By.xpath(".//following-sibling::div[contains(@class,'bg_cold_gray')]/p");

    /**
     * Блок 'Кто ранее пользовался'
     */
    @FindBy(xpath = "//div[contains(@class, ' old_client')]")
    private WebElementFacade oldClientBlock;

    /**
     * Локатор текста в блоке
     */
    final private By oldClientBlockText = By.xpath(".//li");

    /**
     * Блок 'Кто ранее пользовался'
     */
    @FindBy(xpath = "//div[contains(@class, 'how_spend_bonuses')]")
    private WebElementFacade spendBonusesBlock;

    /**
     * Локатор ссылки
     */
    final private By linkLocator = By.xpath(".//a");

    /**
     * Блок 'Кто ранее пользовался'
     */
    @FindBy(xpath = "//div[contains(@class, ' program_rules')]")
    private WebElementFacade programRulesBlock;

    /**
     * Локатор карточек в блоке
     */
    final private By programRulesBlockCards = By.xpath(".//div[contains(@class, 'card')]");

    /**
     * Блок 'Как увеличить кэшбэк?'
     */
    @FindBy(xpath = "//div[contains(@class,'increase_wrap bg_blue')]")
    private WebElementFacade increaseBlock;

    /**
     * Описание блока 'Как увеличить кэшбэк?'
     */
    final private By increaseInfo = By.xpath(".//div[contains(@class,'increase_info')]");

    /**
     * Панели блока 'Как увеличить кэшбэк?'
     */
    final private By increasePanels = By.xpath(".//div[contains(@class,'increase_block')]/div");

    /**
     * Кнопка 'Подробнее' в панели блока 'Как увеличить кэшбэк?'
     */
    final private By moreDetailsButton = By.xpath(".//span[contains(@id,'increase_btn')]");

    /**
     * Блок 'Условия программы кэшбэка по отдельным услугам'
     */
    @FindBy(xpath = "//div[contains(@class,'ds_container services_sep')]")
    private WebElementFacade blockTerms;

    /**
     * Ссылки во втором текстовом блоке
     */
    final private By linkList = By.xpath(".//div[contains(@class,'item')]");

    /**
     * Блок 'Условия программы кэшбэка по пакету «Готовое решение»'
     */
    @FindBy(xpath = "//div[contains(@class,'ds_container ready')]")
    private WebElementFacade blockTermsPocket;

    /**
     * Категории в блоке 'Условия программы кэшбэка по пакету «Готовое решение»'
     */
    final private By categoryList = By.xpath(".//div[@class='ready_info']/div");

    /**
     * Подпункты в категориях
     */
    final private By subCategory = By.xpath(".//div[@class='ready_info_product_block']/div");

    /**
     * Описание в категории
     */
    final private By categoryDesc = By.xpath(".//*[contains(@class,'desc')]");

    /**
     * Блок 'Социальный кэшбек'
     */
    @FindBy(xpath = "//div[@class='cashback_wrap']")
    private WebElementFacade socialCashBack;

    /**
     * Описание в блоке 'Социальный кэшбек'
     */
    final private By socialDescription = By.xpath(".//div[@class='cashback_info']");

    /**
     * Форма в блоке 'Социальный кэшбек'
     */
    final private By socialForm = By.xpath(".//div[contains(@class,'cashback_form')]");

    /**
     * Кнопки с процентами в форме в блоке 'Социальный кэшбек'
     */
    final private By formPercent = By.xpath(".//div[contains(@class,'ds_switch_multy')]/label");

    /**
     * Кнопка 'Отправить' в форме в блоке 'Социальный кэшбек'
     */
    final private By buttonSubmit = By.xpath(".//div[contains(@class,'cashback_btn_submit')]");

    /**
     * Чек-бокс согласия в форме в блоке 'Социальный кэшбек'
     */
    final private By checkboxInput = By.xpath(".//span[contains(@class,'checkbox_input')]");

    /**
     * Поле загрузки документа в форме в блоке 'Социальный кэшбек'
     */
    final private By downloadDoc = By.xpath(".//div[contains(@class,'ds_input_file')]");

//---------------------------------------------- Выполняемый код -----------------------------------------------------//

    /**
     * Проверка блока с баннером и заголовком
     */
    public void checkHealthyCashbackBlock() {
            scrollTo(mainBannerBlock);
            assertElementIsDisplayed(mainBannerBlock,
                    "Блок с баннером и заголовком на странице «Здоровый кэшбэк» не отображается");
            checkTextBlock(mainBannerBlock.find(headerLocator),
                    "Заголовок страницы «Здоровый кэшбэк»");
            checkTextBlock(mainBannerBlock.find(descriptionLocator),
                    "Текст в блоке с баннером страницы «Здоровый кэшбэк»");
            List<WebElementFacade> buttons = mainBannerBlock.thenFindAll(buttonsBanner);
            for (WebElementFacade button : buttons) {
                if (isElementPresent(button,imageLocator)) {
                    checkImageBlock(button.find(imageLocator),"Иконка на кнопке в баннере");
                }
                checkButton(button,"Кнопка на беннере не кликабельна");
                checkTextBlock(button,"Текст на кнопке в баннере");
            }
    }

    /**
     * Проверка блока 'Здоровый кэшбэк: просто и выгодно'
     */
    public void checkSimpleAndProfitableBlock() {
        scrollTo(simpleBlock);
        assertElementIsDisplayed(simpleBlock,
                "Блок 'Здоровый кэшбэк: просто и выгодно' на странице «Здоровый кэшбэк» не отображается");
        checkTextBlock(simpleBlock.find(titleLocator),
                "Заголовок блока 'Здоровый кэшбэк: просто и выгодно'");
        checkTextBlock(simpleBlock.find(textLocator),
                "Текст блока 'Здоровый кэшбэк: просто и выгодно'");

        final List<WebElementFacade> items = simpleBlock.thenFindAll(simpleItems);
        for (WebElementFacade item : items) {
            assertElementIsDisplayed(item,
                    "Блок блока 'Здоровый кэшбэк: просто и выгодно' не отображается");
            checkImageBlock(item.find(imageLocator),
                    "Иконка в одном из блоков");

            final List<WebElementFacade> texts = item.thenFindAll(descriptionLocator);
            for (WebElementFacade txt : texts) {
                checkTextBlock(txt,
                        "Текст в одном из блоков");
            }
        }
    }

    /**
     * Проверка блока 'Как пользоваться программой'
     */
    public void checkHowUseProgramBlock() {
        scrollTo(useProgramBlock);
        assertElementIsDisplayed(useProgramBlock,
                "Блок 'Как пользоваться программой' на странице «Здоровый кэшбэк» не отображается");
        checkTextBlock(useProgramBlock.find(captionLocator),
                "Заголовок блока 'Как пользоваться программой'");

        int i = 1;
        final List<WebElementFacade> itemsSlider = useProgramBlock.thenFindAll(sliderLocator);
        for (WebElementFacade item : itemsSlider) {
//            assertElementIsDisplayed(item,
//                    "Блок в блоке 'Как пользоваться программой' не отображается");
            WebElementFacade image = item.find(imageLocator);
            scrollTo(image);
            checkImageBlock(image,
                    "Иконка в одном из блоков");
            checkTextBlock(item.find(descriptionLocator),
                    "Текст в одном из блоков");
            if (i == 1) {
                swipeLeft();
                i++;
            }
        }
    }

    /**
     * Проверка блока 'Новым клиентам Инвитро'
     */
    public void checkNewClientBlock() {
        scrollTo(newClientBlock);
        assertElementIsDisplayed(newClientBlock,
                "Блок 'Новым клиентам Инвитро' на странице «Здоровый кэшбэк» не отображается");
        final WebElementFacade title = newClientBlock.find(headlineLocator);
        checkTextBlock(title,"Заголовок блока 'Новым клиентам Инвитро'");
        final List<WebElementFacade> bulletedList = newClientBlock.thenFindAll(newClientBlockInfo);
        for (WebElementFacade element : bulletedList) {
            checkTextBlock(element,"Текст в маркированном списке блока 'Новым клиентам Инвитро'");
        }
        checkTextBlock(newClientBlock.find(newClientBlockText),"Текст блока 'Новым клиентам Инвитро'");
    }

    /**
     * Проверка блока 'Кто ранее пользовался'
     */
    public void checkWhoUsedBeforeBlock() {
        scrollTo(oldClientBlock);
        assertElementIsDisplayed(oldClientBlock,
                "Блок 'Кто ранее пользовался' на странице «Здоровый кэшбэк» не отображается");
        checkTextBlock(oldClientBlock.find(headlineLocator),
                "Заголовок блока 'Кто ранее пользовался'");

        final List<WebElementFacade> texts = oldClientBlock.thenFindAll(oldClientBlockText);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,"Текст 'Кто ранее пользовался'");
        }
    }

    /**
     * Проверка блока 'Где потратить бонусные рубли'
     */
    public void checkSpendBonusRublesBlock() {
        scrollTo(spendBonusesBlock);
        assertElementIsDisplayed(spendBonusesBlock,
                "Блок 'Где потратить бонусные рубли' на странице «Здоровый кэшбэк» не отображается");
        checkTextBlock(spendBonusesBlock.find(titleLocator),
                "Заголовок блока 'Где потратить бонусные рубли'");

        final List<WebElementFacade> texts = spendBonusesBlock.thenFindAll(descriptionLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Текст 'Где потратить бонусные рубли'");
        }

        final WebElementFacade link = spendBonusesBlock.find(linkLocator);
        assertElementIsDisplayed(link,
                "Ссылка в блоке 'Где потратить бонусные рубли' не отображается");
        Assertions.assertThat(link.getAttribute("href"))
                .as("Ссылка в блоке 'Где потратить бонусные рубли' не содержит ссылки")
                .contains("/upload/");
    }

    /**
     * Проверка блока 'Как увеличить кэшбэк?'
     */
    public void checkHowIncreaseCashback() {
        scrollTo(increaseBlock);
        assertElementIsDisplayed(increaseBlock,
                "Блок 'Как увеличить кэшбэк?' на странице «Здоровый кэшбэк» не отображается");
        checkTextBlock(increaseBlock.find(increaseInfo),
                "Описание в блоке 'Как увеличить кэшбэк?'");

        List<WebElementFacade> panels = increaseBlock.thenFindAll(increasePanels);
        for (WebElementFacade panel : panels) {
            checkPanel(panel);
        }
    }

    /**
     * Проверка панели блока 'Как увеличить кэшбэк?'
     * @param panel локатор панели в блоке
     */
    private void checkPanel(WebElementFacade panel) {
        assertElementIsDisplayed(panel,
                "Панель в блоке 'Как увеличить кэшбэк?' не отображается");
        WebElementFacade head = panel.find(titleLocator);
        WebElementFacade button = panel.find(linkLocator);
        WebElementFacade detailsButton = panel.find(moreDetailsButton);
        checkTextBlock(head,
                "Заголовок в панели");
        List<WebElementFacade> texts = panel.thenFindAll(descriptionLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    String.format("Текст в панели '%s'",head.getText()));
        }
        checkButton(button,
                String.format("Кнопка 'Активировать' в панели %s", head.getText()));
        if (isStageUrl()) {
            Assertions.assertThat(button.getAttribute("href"))
                    .as(String.format("Некорректная ссылка в кнопке 'Активировать' в панели %s", head.getText()))
                    .isEqualTo("https://lk3-test.invitro.ru/loyalty");
        } else {
            Assertions.assertThat(button.getAttribute("href"))
                    .as(String.format("Некорректная ссылка в кнопке 'Активировать' в панели %s", head.getText()))
                    .isEqualTo("https://lk3.invitro.ru/loyalty");
        }
        checkButton(detailsButton,
                String.format("Кнопка 'Подробнее' в панели %s",head.getText()));

    }

    /**
     * Проверка блока 'Условия программы кэшбэка'
     */
    public void checkTermsBlock() {
        scrollTo(blockTerms);
        List<WebElementFacade> desc = blockTerms.thenFindAll(descriptionLocator);
        checkTextBlock(blockTerms.find(titleLocator),
                "Заголовок блока 'Условия программы кэшбэка по отдельным услугам'");
        for (WebElementFacade text : desc) {
            checkTextBlock(text, "Текст в блоке 'Условия программы кэшбэка по отдельным услугам'");
        }
        List<WebElementFacade> links = blockTerms.thenFindAll(linkList);
        for (WebElementFacade link : links) {
            checkTextBlock(link,"Текст в ссылке");
            checkLinkInAnotherWindow(link.find(By.xpath(".//a")));
        }
    }

    /**
     * Проверка блока 'Условия программы кэшбэка по пакету «Готовое решение»'
     */
    public void checkTermsPocket() {
        scrollTo(blockTermsPocket);
        checkTextBlock(blockTermsPocket.find(titleLocator),
                "Заголовок блока 'Условия программы кэшбэка по пакету «Готовое решение»'");
        List<WebElementFacade> category = blockTermsPocket.thenFindAll(categoryList);
        for (WebElementFacade element : category) {
            checkCategory(element);
            List<WebElementFacade> subs = element.thenFindAll(subCategory);
            for (WebElementFacade sub : subs) {
                checkCategory(sub);
            }
            clickOn(element);
//            waitABit(500);
        }
    }

    /**
     * Метод проверки категории
     */
    private void checkCategory(WebElementFacade element) {
        scrollTo(element);
        checkButton(element,
                String.format("Кнопка открытия категории '%s'", element.getText()));
        actionClick(element);
        withTimeoutOf(2, ChronoUnit.SECONDS)
                .doWait()
                .withMessage(String.format("Категория '%s' не раскрылась", element.getText()))
                .until(webDriver -> element.getAttribute("class").contains("active"));
        checkTextBlock(element.find(categoryDesc),
                String.format("Категория '%s'", element.getText()));
    }

    /**
     * Проверка блока 'Социальный кэшбэк'
     */
    public void checkSocialBlock() {
        scrollTo(socialCashBack);
        String s = "в блоке 'Социальный кэшбек'";
        WebElementFacade form = socialCashBack.find(socialForm);
        WebElementFacade button = form.find(buttonSubmit);
        WebElementFacade checkBox = form.find(checkboxInput);

        checkTextBlock(socialCashBack.find(socialDescription),
                String.format("Описание %s",s));
        assertElementIsDisplayed(form,
                String.format("Форма %s не отображается",s));
        List<WebElementFacade> percentButtons = form.thenFindAll(formPercent);
        for (WebElementFacade buttonPercent : percentButtons) {
            checkButton(buttonPercent,"Кнопка переключения процентов");
        }
        scrollTo(checkBox);
        clickOn(checkBox);

        Assertions.assertThat(form.find(downloadDoc).isClickable())
                .as("Поле загрузки документа не кликабельна")
                .isTrue();
        scrollTo(button);
        checkTextBlock(button, "Кнопка 'Отправить'");
        Assertions.assertThat(button.getAttribute("class"))
                .as("Кнопка 'Отправить' доступна, а не должна быть")
                .contains("disable");
    }

    /**
     * Проверка блока 'Правила программы'
     */
    public void checkProgramRulesBlock() {
        scrollTo(programRulesBlock);
        assertElementIsDisplayed(programRulesBlock,
                "Блок 'Правила программы' на странице «Здоровый кэшбэк» не отображается");

        checkTextBlock(programRulesBlock.find(captionLocator),
                "Заголовок блока 'Правила программы'");

        final List<WebElementFacade> cards = programRulesBlock.thenFindAll(programRulesBlockCards);
        for (WebElementFacade card : cards) {
            assertElementIsDisplayed(card,
                     "Карточка в блоке 'Правила программы' не отображается");
            checkTextBlock(card.find(descriptionLocator),
                    "Текст карточки в блоке 'Правила программы'");

            final WebElementFacade linkButton = card.find(linkLocator);
            assertElementIsDisplayed(linkButton,
                    "Ссылка карточки в блоке не отображается");
            Assertions.assertThat(linkButton.getAttribute("href"))
                    .as("Ссылка карточки в блоке не содержит ссылки")
                    .contains("/upload/");

            final List<WebElementFacade> icons = card.thenFindAll(imageLocator);
            for (WebElementFacade icon : icons) {
                checkImageBlock(icon,
                        "Иконка в карточке блока 'Правила программы'");
            }
        }
    }
}