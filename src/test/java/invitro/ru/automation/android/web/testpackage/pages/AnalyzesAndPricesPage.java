package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.core.DevicePool;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AnalyzesAndPricesPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Текст "Стоимость анализов указана без учета взятия биоматериала"
     */
    @FindBy(xpath = "//div[@class='side-bar__description row']/span")
    private WebElementFacade costAnalyzesText;

    /**
     * Иконка пробирки у текста "Стоимость анализов указана без учета взятия биоматериала"
     */
    @FindBy(xpath = "//div[@class='side-bar__description row']/img")
    private WebElementFacade costAnalyzesImg;

    /**
     * Кнопка 'Показать ещё' в списке анализов
     */
    @FindBy(xpath = "//div[contains(@class,'btn-icon btn-icon--fill ripple')]")
    private WebElementFacade showMoreButton;

    /**
     * Блок со списком анализов
     */
    @FindBy(xpath = "//div[@class='result-list__wrap']")
    private WebElementFacade listAnalyzes;

    /**
     * Кнопка 'Корзина'
     */
    @FindBy(xpath = "//div[@class='invitro_header-cart']/div/a")
    private WebElementFacade goToBasketButton;

    /**
     * Информационный блок анализа на детальной странице
     */
    @FindBy(xpath = "//div[@class='info-block__inner']")
    private WebElementFacade blockInfoBlockAnalyze;

    /**
     * Локатор вкладок на детальной странице анализов
     */
    private final By tabsListLocator = By.xpath("//div[@class='slick-list draggable']//div[contains(@class,'slick-slide') and @data-slick-index>=0]//button");

    /**
     * Название анализа на детальной странице
     */
    private final By nameLocator = By.xpath("//h1");

    /**
     * Кнопка 'В корзину' на детальной странице
     */
    private final By buttonLocator = By.xpath("//div[contains(@class,'ripple')]/a");

    /**
     * Список отображаемых анализов
     */
    @FindBys({@FindBy(xpath = "//div[@class='pagination-items']//div[@class='show-block-wrap' and not(@data-section-id)]")})
    private List<WebElementFacade> analyzesList;

    /**
     * Локатор кнопки добавления в корзину
     */
    final By addAnalyseToBasketButtonLocator = By.xpath(".//div[contains(@class, 'add_basket')]/a");

    /**
     * Индекс выбранного анализа
     */
    private int analyzeIndex;

    /**
     * Итоговая стоимость анализа
     */
    @FindBy(xpath = "//span[contains(@class,'info-block__price--total')]")
    private WebElementFacade totalPrice;

    /**
     * Итоговая сумма в корзине
     */
    @FindBy(xpath = "//div[contains(@class, 'cartCosts')]//div[contains(@class, 'cartCostPositionCost')]")
    private WebElementFacade totalBasketPrice;

    /**
     * Кнопка очистки корзины
     */
    @FindBy(xpath = "//button[contains(@class, 'cartClear')]")
    private WebElementFacade clearBasket;

    /**
     * Локатор списка анализов в корзине
     */
    private final By listBasketLocator = By.xpath("//li[@class='basket-list__item']");

    /**
     * Логотип INVITRO
     */
    @FindBy(xpath = "//div[contains(@class, 'HeaderMiddle_start__')]/a")
    private WebElementFacade invitroLogo;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка отображения блока с текстом 'Стоимость анализов указана без учета взятия биоматериала'
     */
    public void checkVisibleCostText() {
        scrollTo(costAnalyzesText);
        checkTextBlock(costAnalyzesText,
                "Блок 'Стоимость анализов указана без учета взятия биоматериала'");
        checkImageBlock(costAnalyzesImg,
                "Иконка пробирки");
    }

    /**
     * Проверка отображения кнопки 'Показать ещё'
     */
    public void checkVisibleLoadMoreButton() {
        scrollTo(showMoreButton);
        assertElementIsDisplayed(showMoreButton,
                "Кнопка 'Показать ещё' не отображается");
        Assertions.assertThat(showMoreButton.getText())
                .as("Текст кнопки 'Показать ещё' не тот, что ожидался")
                .isEqualTo("Показать еще");
    }

    /**
     * Клик по рандомному анализу
     */
    public void openRandomAnalyze() {
        scrollTo(listAnalyzes);
        List<WebElementFacade> analyzes = findAll(By
                .xpath("//div[@class='pagination-items']//div[@class='result-item__title']//a"));
        // костыль, так как продукт 1654 на lk3-test некорректно добавляется в корзину
        for (int i = 0; i < 10; i++) {
            WebElementFacade element = rndAnalysis(analyzes);
            if (!getDefaultUrl().contains("www-stage") ||
                    !element.getText().contains("Пред- и поствакцинальные антитела.")) {
                String name = element.getText();
                clickOn(element);
                waitForLoadStarted();
                waitForLoadCompleted();
                waitLoading(By.xpath("//h1"),10);
                checkHeadlineVisible(name);
                return;
            }
        }
        Assert.fail("После 10 попыток, рандомный анализ так и не выбран");
    }

    /**
     * Метод берет рандомный анализ из списка и возвращает его
     * @param analysis список анализов
     * @return выозвращает рандомный анализ из списка
     */
    private WebElementFacade rndAnalysis(List<WebElementFacade> analysis) {
        final WebElementFacade rndAnalysis = analysis.get((int) (Math.random() * analysis.size()));
        scrollTo(rndAnalysis);
        return rndAnalysis;
    }

    /**
     * Проверяет блок с информацией на детальной странице анализа
     */
    public void checkInfoBlockVisible() {
        scrollTo(blockInfoBlockAnalyze);
        checkTextBlock(blockInfoBlockAnalyze,
                "Блок с информацией об анализе");
    }

    /**
     * Проверяет отображения списка вкладок
     */
    public void checkBlockWithTabsVisible() {
        final List<WebElementFacade> allButtonsInfoBlock = findAll(tabsListLocator);
        for (WebElementFacade block :
                allButtonsInfoBlock) {
            scrollTo(block);
            assertElementIsDisplayed(block,
                    "Вкладка не отображается");
        }
    }

    /**
     * Добавляет анализ в корзину, переходит в неё и сверяет цену
     */
    public void checkAddingAnalysisIntoBasket() {
        checkTextBlock(totalPrice,
                "Итоговая цена анализа");
        String analysePrice = normalize(totalPrice.getText()).replaceAll("[^0-9]", "");
        checkTextBlock(find(nameLocator),
                "Имя анализа");

        WebElementFacade addToBasket = find(buttonLocator);
        scrollTo(addToBasket);
        checkButton(addToBasket,
                "Кнопка 'Добавить в корзину'");

        clickOn(addToBasket);
        addToBasket = find(buttonLocator);
        addToBasket.withTimeoutOf(6, ChronoUnit.SECONDS).waitUntilVisible();
        clickOn(goToBasketButton);
        waitLoading(totalBasketPrice,10);
        scrollTo(totalBasketPrice);
        String priceInBasket = normalize(totalBasketPrice.getText()).replaceAll("[^0-9]", "");

        Assertions.assertThat(priceInBasket)
                .as("Цена в корзине оказалась другой")
                .isEqualTo(analysePrice);
    }

    /**
     * Очищает корзину и проверяет, очистилась ли корзина
     */
    public void removeAnalysisInBasket() {
        scrollTo(invitroLogo);
        checkButton(clearBasket,
                "Кнопка 'Очистить корзину'");
        clickOn(clearBasket);
        Assertions.assertThat(findAll(listBasketLocator).size())
                .as("Корзина не очистилась")
                .isZero();
    }

    /**
     * Проверяет отображение блока со списком анализов
     */
    public void checkAnalyzesBlock() {
        scrollTo(listAnalyzes);
        assertElementIsDisplayed(listAnalyzes,
                "Блок со списком анализов не отображается");
    }

    /**
     * Проверка наличие вкладок на детальной странице анализа
     */
    public List<String> getAnalyzesMenuItems() {
        List<WebElementFacade> sideBarMenuElements = findAll(tabsListLocator);
        List<String> result = new ArrayList<>();
        for (WebElementFacade element : sideBarMenuElements) {
            if (element.isDisplayed()) {
                result.add(normalize(element.getText()));
            }
        }
        return result;
    }

    /**
     * Клик по вкладке на детальной странице анализа
     *
     * @param menuName Название вкладки
     */
    public void clickOnAnalyzesMenu(String menuName) {
        List<WebElementFacade> sideBarMenuElements = findAll(tabsListLocator);
        for (WebElementFacade element : sideBarMenuElements) {
            scrollTo(element);
            if (element.isDisplayed() && normalize(element.getText()).equals(menuName)) {
                element.click();
                return;
            }
        }
        Assert.fail("Не найден видимый пункт меню " + menuName);
    }

    /**
     * Проверка видимости и текста кнопки добавления в корзину
     *
     * @param buttonText Текст, который ожидается в кнопке добавления в корзину
     */
    public void checkVisibleAddAnalyseToBasket(String buttonText) {
        final WebElementFacade button = analyzesList.get(analyzeIndex).find(addAnalyseToBasketButtonLocator);
        scrollTo(button);
        assertElementIsDisplayed(button, "Кнопка добавления в корзину");
        Assertions.assertThat(button.getText())
                .as("Кнопка содержит отличный от требуемого текст")
                .isEqualTo(buttonText);
    }

    /**
     * Клик по кнопке добавления в корзину
     */
    public void clickAddAnalyseToBasket() {
        final WebElementFacade button = analyzesList.get(analyzeIndex).find(addAnalyseToBasketButtonLocator);
        clickOn(button);
    }

    /**
     * Выбор и запоминание рандомного анализа
     */
    public void selectRandomAnalyse() {
        Random rnd = new Random();
        final List<WebElementFacade> analyzesMenuItems = analyzesList;
        analyzeIndex = rnd.nextInt(analyzesMenuItems.size());
        scrollTo(analyzesMenuItems.get(analyzeIndex));
    }

    /**
     * Проверка открытия корзины (проверяется логотип)
     */
    public void checkBasketOpened() {
        assertElementIsDisplayed(invitroLogo, "Логотип Инвитро в корзине не отображается");
    }
}
