package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class PromotionsPage extends MobilePage {

//----------------------------------------------- Общие локаторы -----------------------------------------------------//

    private final By imageLocator = By.xpath(".//img");

    private final By headerLocator = By.xpath(".//h2");

    private final By textLocator = By.xpath(".//p/..");

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Все акции на странице
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'actions__item') and not(contains(@data-entity, 'row'))]")})
    private List<WebElementFacade> promotionsList;

    @FindBys({@FindBy(xpath = "//div[contains(@class, 'actions__item') and not(contains(@data-entity, 'row'))]/a[contains(@href, '/ak/') and position() mod 2=1]")})
    private List<WebElementFacade> listPromotionLinks;

    @FindBys({@FindBy(xpath = "//div[contains(@class, 'actions__item') and not(contains(@data-entity, 'row'))]/a[contains(@href, '/l/') and position() mod 2=1]")})
    private List<WebElementFacade> listLandingsLinks;

    /**
     * Локатор даты окончания акции
     */
    private final By dateFinishLocator = By.xpath("./div[contains(@class, 'actions__date-finish')]");

    /**
     * Локатор кнопки 'Подробнее'
     */
    private final By moreButtonPromotionLocator = By.xpath("./a[contains(@class, 'btn btn--full')]");

    /**
     * Блок с баннером
     */
    @FindBy(xpath = "//div[contains(@class, 'banner-menu__img-container')]")
    private WebElementFacade bannerBlock;

    /**
     * Блок с текстом под баннером
     */
    @FindBy(xpath = "//div[contains(@class, 'banner-menu__text-container')]")
    private WebElementFacade bannerTextBlock;

    /**
     * Блок с условиями акции
     */
    @FindBy(xpath = "//div[contains(@id, 'price-block')]//div[contains(@class, 'price-block__inner')]")
    private WebElementFacade promotionTerms;

    /**
     * Локатор даты проведения акции
     */
    private final By dateRangeLocator = By.xpath(".//div[contains(@class, 'date-range')]");

    /**
     * Локатор ссылки на условия акции
     */
    private final By linkTermsLocator = By.xpath(".//div[contains(@class, 'terms')]/a");

    /**
     * Два блока с картинками
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'empty-products')]")})
    private List<WebElementFacade> blocksWithImages;

    /**
     * Блок с контактами
     */
    @FindBy(xpath = "//div[contains(@id, 'contacts')]")
    private WebElementFacade contactsBlock;

    /**
     * Локатор заголовка
     */
    private final By contactsTitle = By.xpath("./div[contains(@class, 'title')]");

    /**
     * Локатор номера телефона
     */
    private final By contactsPhone = By.xpath("./a[contains(@class, 'phone')]");

    /**
     * Локатор текста
     */
    private final By contactsText = By.xpath("./div[contains(@class, 'text')]");

    /**
     * Блок 'Принять участие в акции'
     */
    @FindBy(xpath = "//div[contains(@class, 'steps-container__inner')]/div[contains(@class, 'steps')]")
    private WebElementFacade stepsPromotions;

    /**
     * Локатор шагов
     */
    private final By stepsItem = By.xpath(".//div[contains(@class, 'item')]");

    /**
     * Локатор цифры
     */
    private final By numberStepLocator = By.xpath(".//div[contains(@class, 'img') and not(contains(@class, 'wrap'))]");

    /**
     * Локатор текста рядом с цифрой
     */
    private final By textStepLocator = By.xpath(".//div[contains(@class, 'base')]");

    /**
     * Локатор кнопки
     */
    private final By stepsButton = By.xpath(".//a");

    /**
     * Заголовок на странице лендинга
     */
    private final By headerLanding = By.xpath("//div[contains(@class, 'title')]/h1");

    /**
     * Содержимое на странице лендинга
     */
    @FindBy(xpath = "//section[contains(@data-section, 'main')]")
    private WebElementFacade landingPage;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка списка акций на странице
     */
    public void checkAtLeastOnePromotion() {
        Assertions.assertThat(promotionsList.size())
                .as("На странице не найдено ни одной акции")
                .isPositive();
    }

    /**
     * Проверка картинок у баннеров
     */
    public void checkPromotionsBlock() {
        for (WebElementFacade promotion : promotionsList) {
            scrollTo(promotion);
            checkImageBlock(promotion.find(imageLocator),
                    "Картинка акции");
            assertElementIsDisplayed(promotion.find(dateFinishLocator),
                    "Дата окончания акции не отображается");
            checkButton(promotion.find(moreButtonPromotionLocator),
                    "Кнопка 'Подробнее' в блоке с акцией");
        }
    }

    /**
     * Переход на детальную страницу рандомной акции
     */
    public void clickRandomPromotion() {
        int i;
        for (i = 0; i < 10; i++) {
            randomClick(listPromotionLinks);
            String link = getDriver().getCurrentUrl();
            if (link.contains("/ak/")) {
                break;
            } else {
                getDriver().navigate().back();
            }
        }
        Assertions.assertThat(i)
                .as("Не удалось перейти на детальную страницу акций. Количество попыток: " + i)
                .isLessThan(10);
    }

    /**
     * Проверка баннера на детальной странице акции
     */
    public void checkBanner() {
        scrollTo(bannerBlock);
        assertElementIsDisplayed(bannerBlock,
                "Блок с баннером на детальной странице акции не отображается");
        checkImageBlock(bannerBlock.find(imageLocator),
                "Баннер на детальной странице акции");
    }

    /**
     * Проверка текста под баннером
     */
    public void checkTextUnderBanner() {
        scrollTo(bannerTextBlock);
        checkTextBlock(bannerTextBlock.find(headerLocator),
                "Заголовок под баннером на детальной странице акции");
        checkTextBlock(bannerTextBlock.find(textLocator),
                "Текст под баннером на детальной странице акции");
    }

    /**
     * Проверка блока с условиями акции
     */
    public void checkPromotionTerms() {
        scrollTo(promotionTerms);
        assertElementIsDisplayed(promotionTerms,
                "Блок с условиями акции не отображается");

        final WebElementFacade dateRange = promotionTerms.find(dateRangeLocator);
        assertElementIsDisplayed(dateRange,
                "Сроки проведения акции не отображаются");
        Assertions.assertThat(normalize(dateRange.getText()))
                .as("Сроки проведения акции не соответствуют ожидаемому шаблону")
                .containsPattern("^\\d{2}.\\d{2}.\\d{4} - \\d{2}.\\d{2}.\\d{4}$");

        assertElementIsDisplayed(promotionTerms.find(linkTermsLocator),
                "Ссылка на условия акции не отображается");
    }

    /**
     * Проверка блоков с изображениями
     */
    public void checkAllBlocksWithImage() {
        for (WebElementFacade block : blocksWithImages) {
            scrollTo(block);
            assertElementIsDisplayed(block,
                    "Один из блоков с картинками не отображается");

            final WebElementFacade header = block.find(headerLocator);
            scrollTo(header);
            checkTextBlock(header,
                    "Заголовок блока с картинками");

            final List<WebElementFacade> images = block.thenFindAll(imageLocator);
            for (WebElementFacade image : images) {
                scrollTo(image);
                checkImageBlock(image,
                        "Картинка блока");
            }

            final List<WebElementFacade> texts = block.thenFindAll(textLocator);
            for (WebElementFacade text : texts) {
                scrollTo(text);
                checkTextBlock(text,
                        "Текст блока");
            }
        }
    }

    /**
     * Проверка блока 'Мы всегда на связи'
     */
    public void checkContactsBlock() {
        scrollTo(contactsBlock);
        assertElementIsDisplayed(contactsBlock,
                "Блок 'Мы всегда на связи' не отображается");
        checkTextBlock(contactsBlock.find(contactsTitle),
                "Заголовок блока 'Мы всегда на связи'");
        checkTextBlock(contactsBlock.find(contactsPhone),
                "Телефон в блоке 'Мы всегда на связи'");
        checkTextBlock(contactsBlock.find(contactsText),
                "Текст в блоке 'Мы всегда на связи'");
    }

    /**
     * Проверка блока 'Принять участие в акции - это просто'
     */
    public void checkBlockTakePartInPromotion() {
        scrollTo(stepsPromotions);
        assertElementIsDisplayed(stepsPromotions,
                "Блок 'Принять участие в акции - это просто' не отображается");
        checkTextBlock(stepsPromotions.find(headerLocator),
                "Заголовок блока 'Принять участие в акции - это просто'");

        final List<WebElementFacade> steps = stepsPromotions.thenFindAll(stepsItem);
        for (WebElementFacade step : steps) {
            assertElementIsDisplayed(step,
                    "Шаги в блоке 'Принять участие в акции - это просто' не отображается");
            assertElementIsDisplayed(step.find(numberStepLocator),
                    "Цифра шага в блоке 'Принять участие в акции - это просто' не отображается");
            checkTextBlock(step.find(textStepLocator),
                    "Текст шага в блоке 'Принять участие в акции - это просто'");
        }
        checkButton(stepsPromotions.find(stepsButton),
                "Кнопка 'Выбрать медицинский офис'");
    }

    /**
     * Переход на детальную страницу рандомного лендинга
     */
    public void clickRandomLanding() {
        int i;
        for (i = 0; i < 10; i++) {
            randomClick(listLandingsLinks);
            waitForLoadStarted();
            waitForLoadCompleted();
            String link = getDriver().getCurrentUrl();
            if (link.contains("/l/")) {
                break;
            } else {
                getDriver().navigate().back();
                waitForLoadStarted();
                waitForLoadCompleted();
            }
        }
        Assertions.assertThat(i)
                .as("Не удалось перейти на детальную страницу лендинга. Количество попыток: " + i)
                .isLessThan(10);
    }

    /**
     * Проверка заголовка лендинга, если он существует на странице
     */
    public void checkHeaderLanding() {
        if (!find(headerLanding).getText().isEmpty()) {
            checkTextBlock(find(headerLanding),
                    "Заголовок лендинга");
        }
    }

    /**
     * Проверка страницы лендинга
     */
    public void checkLandingPage() {
        checkTextBlock(landingPage,
                "Содержимое лендинга");
    }
}