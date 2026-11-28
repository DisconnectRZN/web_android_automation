package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LibraryPage extends MobilePage {

/////////////////////////////////////////////////// Xpath's \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    /**
     * Баннер страницы Библиотека
     */
    @FindBy(xpath = "//div[@class='library-slider-fish']//img")
    private WebElementFacade banner;

    /**
     * Список рекомендованных статей
     */
    @FindBys({@FindBy(xpath = "//div[@class='recommend ripple']")})
    private List<WebElementFacade> recommendsArticles;

    /**
     * Локатор текста рекомендованной статьи
     */
    private final By textRecommendLocator = By.xpath("./div");

    /**
     * Локатор ссылки "Подробнее" рекомендованной статьи
     */
    private final By linkRecommendLocator = By.xpath("./a");
    // Ссылка Подробнее рекомендованной статьи

    /**
     * Заголовок Статьи и переключатель
     */
    @FindBy(xpath = "//div[@class='library-section_title-toggler']")
    private WebElementFacade articlesHeader;

    /**
     * Заголовок Статьи
     */
    private final By titleLocator = By.xpath("./h2");

    /**
     * Переключатель сортировки статей
     */
    private final By togglerLocator = By.xpath("./div[@class='toggler']/button");

    /**
     * Список статей на странице
     */
    private final By listArticlesLocator =
            By.xpath("//div[@class='result-item__col result-item__col--lg']/a");

    /**
     * Локатор для списка букв алфавитного рубрикатора
     */
    private final By listLettersLocator =
            By.xpath("//li[contains(@class, 'alphabet__item')]/a[@href]");

    /**
     * Локатор заголовка страницы
     */
    private final By headerLocator = By.xpath("//div[contains(@class,'title-block')]/h1");

    /**
     * Локатор для блока меню
     */
    private final By sideBarFieldLocator =
            By.xpath("//div[contains(@class,'row')]/div[contains(@class,'side-bar')]");

    /**
     * Локатор для основных пунктов меню
     */
    private final By sideBarMenuItemsLocator =
            By.xpath("//li[contains(@class, 'side-bar-second__items')]/a");

    /**
     * Локатор списка специализаций
     */
    private final By listSpecializationsLocator =
            By.xpath("//div[@class='article article-list-title']/a/h2");

    /**
     * Открытая статья
     */
    @FindBy(xpath = "//article")
    private WebElementFacade article;

    /**
     * Локатор списка новостей
     */
    private final By newsListLocator = By.xpath(
            "//div[contains(@class, 'library_news')]//div[contains(@class,'slick-active')]");

    /**
     * Кнопка Все новости
     */
    @FindBy(xpath = "//div[@class='side-nav__block']//a[@class='btn btn--empty']")
    private WebElementFacade allNewsBtn;

    /**
     * Заголовок Новости
     */
    @FindBy(xpath = "//div[@class='side-nav__block']//h2")
    private WebElementFacade newsHeader;

    /**
     * Кнопка скролл новостей вправо
     */
    @FindBy(xpath = "//div[contains(@class,'side-nav__btn--next')]")
    private WebElementFacade nextNewsBtn;

    /**
     * Кнопка скролл новостей влево
     */
    @FindBy(xpath = "//div[contains(@class,'side-nav__btn--prev')]")
    private WebElementFacade prevNewsBtn;

    /**
     * Текст Поделиться в соцсетях
     */
    @FindBy(xpath = "//div[@class='article-inner__info-wrap']//span")
    private WebElementFacade shareInSocialsTxt;

    /**
     * Кнопки поделиться в соцсетях
     */
    @FindBys({@FindBy(xpath = "//noindex/div[contains(@class, 'socials')]/a")})
    private List<WebElementFacade> shareInSocialsButtons;

    /**
     * Вопрос врачу в статье
     */
    @FindBy(xpath = "//div[@class='library_ask-doctor-question']")
    private WebElementFacade doctorQuestion;

    /**
     * Ответ врача Да в статье
     */
    @FindBy(xpath = "//div[@id='yesDoctor']")
    private WebElementFacade yesAnswerBtn;

    /**
     * Ответ врача Нет в статье
     */
    @FindBy(xpath = "//div[@id='noDoctor']")
    private WebElementFacade noAnswerBtn;

    /**
     * Ответ сайта на нажатие врачом кнопки Нет
     */
    @FindBy(xpath = "//div[@class='library_ask-doctor-paragraph']")
    private WebElementFacade askDoctorAnswer;

    /**
     * Кнопка скрола букв вправо
     */
    private final By btnRightLocator = By.xpath("//button[contains(@class, 'nav-scroller-btn--right active')]");

////////////////////////////////////////////////////// Методы \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    /**
     * Проверка баннера
     */
    public void checkBanner() {
        scrollTo(banner);
        assertElementIsDisplayed(banner,
                "Баннер на странице 'Библиотека' не отображается");
        assertIsImageOpened(banner,
                "Баннер на странице 'Библиотека' не открывается");
    }

    /**
     * Проверка блока рекомендованных статей (которые возле баннера)
     */
    public void checkBlocksRecommendedArticles() {
        for (WebElementFacade article : recommendsArticles) {
            scrollTo(article);
            WebElementFacade textRecommend = article.find(textRecommendLocator);
            assertElementIsDisplayed(textRecommend, "Текст не отображается");
            assertTextIsNotBlank(textRecommend, "Блок текста пустой");

            WebElementFacade linkRecommend = article.find(linkRecommendLocator);
            assertElementIsDisplayed(linkRecommend, "Ссылка Подробнее не отображается");
            Assertions.assertThat(normalize(linkRecommend.getText()))
                    .as("Ссылка не содержит текста Подробнее")
                    .isEqualTo("Подробнее");
        }
    }

    /**
     * Проверка заголовка Статьи
     */
    public void checkHeaderArticles() {
        WebElementFacade header = articlesHeader.find(titleLocator);
        Assertions.assertThat(normalize(header.getText()))
                .as("Текст заголовка не тот, что ожидался")
                .isEqualTo("Статьи");
        assertElementIsDisplayed(header, "Текст статьи не отображается");

        List<WebElementFacade> toggler = articlesHeader.thenFindAll(togglerLocator);
        Assertions.assertThat(toggler.size())
                .as("Количество кнопок переключения не равно 2")
                .isEqualTo(2);
    }

    /**
     * Проверка списка статей
     */
    public void checkListArticles() {
        List<WebElementFacade> listArticles = findAll(listArticlesLocator);
        Assertions.assertThat(listArticles.size())
                .as("Количество статей должно быть больше 0")
                .isPositive();
        for (WebElementFacade article : listArticles) {
            scrollTo(article);
            assertTextIsNotBlank(article, "Текст статьи пустой");
            assertElementIsDisplayed(article, "Текст статьи не отображается");
        }
    }

    /**
     * Возвращает главные элементы меню страницы
     *
     * @return Главные элементы меню страницы
     */
    private List<String> getSideBarMenuMajorItems() {
        find(sideBarFieldLocator).withTimeoutOf(20, ChronoUnit.SECONDS).waitUntilVisible();
        List<WebElementFacade> sideBarMenuElements = findAll(sideBarMenuItemsLocator);
        List<String> result = new ArrayList<>();
        for (WebElementFacade element : sideBarMenuElements) {
            if (element.isDisplayed()) {
                result.add(normalize(element.getText()));
            }
        }
        return result;
    }

    /**
     * Клик и проверка всех пунктов меню
     */
    public void clickAndCheckAllItemsPageMenu() {
        List<String> sideBarMenuItems = getSideBarMenuMajorItems();
        for (String sideBarMenuItem : sideBarMenuItems) {
            int count = 0;
            do {
                Assertions.assertThat(count)
                        .as("Не удалось нажать на пукт " + sideBarMenuItem + " за " + count + " попытки")
                        .isLessThan(3);
                clickOnPageMenuElement(sideBarMenuItem);
                count++;
            } while (!getSideBarMenuItems().contains(sideBarMenuItem));
            final WebElementFacade header = find(headerLocator);
            scrollTo(header);
            assertElementIsDisplayed(header,
                    "Заголовок страницы не отображается");
            Assertions.assertThat(normalize(header.getText()))
                    .as("Заголовок страницы не соответствует ожидаемому")
                    .isEqualTo(sideBarMenuItem);
            checkListArticles();
        }
    }

    /**
     * Кликнуть и проверить случайную букву
     */
    private void clickAndCheckRandomLetter() {
        List<WebElementFacade> allLetters = findAll(listLettersLocator);
        Random rnd = new Random();
        int rndIndex = rnd.nextInt(allLetters.size());
        WebElementFacade rndLetter = allLetters.get(rndIndex);
        scrollTo(rndLetter);
        while (!rndLetter.isEnabled()) {
            rndIndex = rnd.nextInt(allLetters.size());
            rndLetter = allLetters.get(rndIndex);
        }
        rndLetter = allLetters.get(rndIndex);
        final WebElementFacade btnRight = find(btnRightLocator);
        int counter = 0;
        while (btnRight.isVisible() && !rndLetter.isVisible()) {
            jsClick(btnRight);
            if (counter++ > 10) {
                Assert.fail("Не смог перекликать до буквы");
            }
        }
        jsClick(rndLetter);
        waitForLoadStarted();
        waitForLoadCompleted();
        allLetters = findAll(listLettersLocator);
        rndLetter = allLetters.get(rndIndex);
        List<WebElementFacade> listArticles = findAll(listArticlesLocator);
        Assertions.assertThat(listArticles.size())
                .as("Количество статей должно быть больше 0")
                .isPositive();
        for (WebElementFacade article : listArticles) {
            scrollTo(article);
            assertTextIsNotBlank(article, "Наименование статьи пустое");
            assertElementIsDisplayed(article, "Наименование статьи не отображается");
            Assertions.assertThat(article.getText())
                    .as("Наименование статьи не начинается на букву, которая указана в алфавитном рубрикаторе")
                    .startsWith(rndLetter.getText());
        }
    }

    /**
     * Прокликать все пункты меню страницы и проверить случайные буквы статей
     */
    public void clickAllMenuItemsAndCheckRndLetters() {
        List<String> sideBarMenuItems = getSideBarMenuMajorItems();
        for (String sideBarMenuItem : sideBarMenuItems) {
            int count = 0;
            String activeSideBarMenuItem;
            do {
                Assertions.assertThat(count)
                        .as("Не удалось нажать на пункт " + sideBarMenuItem + " за " + count + " попытки")
                        .isLessThan(3);
                clickOnPageMenuElement(sideBarMenuItem);
                count++;
                swipeUp();
                activeSideBarMenuItem = find(By.xpath("//a[contains(@class,'side-bar-second__link--icon active')]")).getText();
            } while (!activeSideBarMenuItem.equals(sideBarMenuItem));
            clickAndCheckRandomLetter();
        }
    }

    /**
     * Кликнуть и проверить случайную букву
     */
    public void clickAndCheckAllItemsPageMenuDoctor() {
        List<WebElementFacade> allLetters = findAll(listLettersLocator);
        Random rnd = new Random();
        int rndIndex = rnd.nextInt(allLetters.size());
        WebElementFacade rndLetter = allLetters.get(rndIndex);
        clickOn(rndLetter);
        allLetters = findAll(listLettersLocator);
        rndLetter = allLetters.get(rndIndex);
        List<WebElementFacade> listSpecializations = findAll(listSpecializationsLocator);
        Assertions.assertThat(listSpecializations.size())
                .as("Количество специализаций должно быть больше 0")
                .isPositive();
        for (WebElementFacade specialization : listSpecializations) {
            scrollTo(specialization);
            assertTextIsNotBlank(specialization, "Текст специализации пустой");
            assertElementIsDisplayed(specialization, "Текст специализации не отображается");
            Assertions.assertThat(specialization.getText())
                    .as("Наименование специализации не начинается на букву, которая указана в алфавитном рубрикаторе")
                    .startsWith(rndLetter.getText());
        }
        clickOn(listSpecializations.get(rnd.nextInt(listSpecializations.size())));
        clickAndCheckRandomLetter();
    }

    /**
     * Открывает случайную статью и проверяет отображение текста
     */
    public void openRndArticleAndCheckText() {
        Random rnd = new Random();
        List<WebElementFacade> listArticles = findAll(listArticlesLocator);
        clickOn(listArticles.get(rnd.nextInt(listArticles.size())));
        scrollTo(article);
        assertElementIsDisplayed(article, "Статья не отображается");
        assertTextIsNotBlank(article, "Текст статьи пустой");
    }

    /**
     * Проверить новости в библиотеке
     */
    public void checkLibraryNews() {
        scrollTo(newsHeader);
        assertElementIsDisplayed(newsHeader, "Заголовок новостей не отображается");
        Assertions.assertThat(newsHeader.getText())
                .as("Заголовок новостей не соответствует ожидаемому")
                .isEqualTo("Новости");
        assertElementIsDisplayed(allNewsBtn, "Кнопка Все новости не отображается");
        Assertions.assertThat(allNewsBtn.getText())
                .as("Текст кнопки Все новости не соответствует ожидаемому")
                .isEqualTo("Все новости");

        List<String> newsListStringsBeforeClick = getNewsListString();

        String removed = newsListStringsBeforeClick.get(0);
        newsListStringsBeforeClick.remove(0);

        assertElementIsDisplayed(nextNewsBtn, "Кнопка Перелистнуть новости влево не отображается");
        assertElementIsDisplayed(prevNewsBtn, "Кнопка Перелистнуть новости вправо не отображается");

        clickOn(nextNewsBtn);

        List<String> newsListStringsAfterClick = getNewsListString();
        Assertions.assertThat(newsListStringsAfterClick)
                .as("После прокрутки новости не содержат статьи, которые ожидались")
                .containsAll(newsListStringsBeforeClick);

        Assertions.assertThat(newsListStringsAfterClick)
                .as("После прокрутки новости содержат статьи, которые не ожидались")
                .doesNotContain(removed);

        newsListStringsBeforeClick = newsListStringsAfterClick;
        removed = newsListStringsBeforeClick.get(newsListStringsBeforeClick.size() - 1);
        newsListStringsBeforeClick.remove(newsListStringsBeforeClick.size() - 1);

        clickOn(prevNewsBtn);

        newsListStringsAfterClick = getNewsListString();

        Assertions.assertThat(newsListStringsAfterClick)
                .as("После прокрутки новости не содержат статьи, которые ожидались")
                .containsAll(newsListStringsBeforeClick);

        Assertions.assertThat(newsListStringsAfterClick)
                .as("После прокрутки новости содержат статьи, которые не ожидались")
                .doesNotContain(removed);
    }

    /**
     * Возвращает список новостей
     *
     * @return Список заголовков новостей
     */
    private List<String> getNewsListString() {
        List<WebElementFacade> newsList = findAll(this.newsListLocator);
        List<String> newsListStrings = new ArrayList<>();
        for (WebElementFacade news : newsList) {
            assertTextIsNotBlank(news, "Текст заголовка новости пустой");
            assertElementIsDisplayed(news, "Текст заголовка новости не отображается");
            newsListStrings.add(news.getText());
        }
        return newsListStrings;
    }

    /**
     * Проверяет блок "Поделиться в соцсетях"
     */
    public void checkShareInSocials() {
        scrollTo(shareInSocialsTxt);
        assertElementIsDisplayed(shareInSocialsTxt, "Текст Поделиться в соцсетях не отображается");
        assertTextIsNotBlank(shareInSocialsTxt, "Текст Поделиться в соцсетях пустой");

        Assertions.assertThat(shareInSocialsButtons.size())
                .as("Блок поделиться в соцсетях пустой")
                .isPositive();
        for (WebElementFacade button : shareInSocialsButtons) {
            assertElementIsDisplayed(button, "Кнопка поделиться в соцсети не отображается");
        }
    }

    /**
     * Кликает "Да" в вопросе врачу в статье
     */
    public void clickYesInConfirmationDoctor() {
        scrollTo(doctorQuestion);
        assertElementIsDisplayed(doctorQuestion, "Текст вопроса врачу не отображается");
        assertTextIsNotBlank(doctorQuestion, "Текст вопроса врачу пустой");

        assertElementIsDisplayed(yesAnswerBtn, "Кнопка Да вопроса врачу не отображается");
        assertTextIsNotBlank(yesAnswerBtn, "Кнопка Да вопроса врачу пустая");
        clickOn(yesAnswerBtn);
    }


    /**
     * Кликает "Нет" в вопросе врачу в статье
     */
    public void clickNoInConfirmationDoctor() {
        scrollTo(doctorQuestion);
        assertElementIsDisplayed(noAnswerBtn, "Кнопка Нет вопроса врачу не отображается");
        assertTextIsNotBlank(noAnswerBtn, "Кнопка Нет вопроса врачу пустая");
        clickOn(noAnswerBtn);

        assertElementIsDisplayed(askDoctorAnswer, "Кнопка Нет не сработала");
        assertTextIsNotBlank(askDoctorAnswer, "Текст ответа пустой");
    }
}