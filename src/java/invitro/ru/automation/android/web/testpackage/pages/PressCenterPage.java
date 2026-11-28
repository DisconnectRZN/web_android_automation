package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.ArrayList;
import java.util.List;

public class PressCenterPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Заголовки-ссылки в каждом блоке новости
     */
    @FindBys({@FindBy(xpath = "//div[@class='news-list__wrap']//a[contains(@class, 'title')]")})
    private List<WebElementFacade> newsLinks;

    /**
     * Блок 'Контакты'
     */
    @FindBy(xpath = "//div[@class='info-block__section info-block__section--first']")
    private WebElementFacade contactsBlock;

    /**
     * Список годов в выборе периода новостей
     */
    @FindBys({@FindBy(xpath = "//a[@class='news_archive']")})
    private List<WebElementFacade> yearNewsArchives;

    /**
     * Месяцы с годами в списке всех новостей за выбранный период/год
     */
    @FindBys({@FindBy(xpath = "//h2[@class='news-list__title-month']")})
    private List<WebElementFacade> monthes;

    /**
     * Выбранный год (активный)
     */
    @FindBy(xpath = "//a[contains(@class,'news_archive current')]")
    private WebElementFacade currentYearLocator;

    /**
     * Блок с текстом на детальной странице новости
     */
    @FindBy(xpath = "//div[contains(@class,'content__column--base')]//div[contains(@class,'article')]")
    private WebElementFacade article;

    /**
     * Каждый абзац с текстом на детальной странице
     */
    private final By text = By.xpath(".//p");

    /**
     * Блок с контактами
     */
    @FindBy(xpath = "//div[contains(@class,'info-block__inner--contacts')]")
    private WebElementFacade contacts;

    /**
     * Локатор списка новостей врача
     */
    private final By allNewsLocator = By.xpath("//div[@class='side-slider__list slick-initialized slick-slider']" +
            "//div[contains(@class,'slick-active')]//div[@class='side-slider__item side-slider__item--news']");

    /**
     * Кнопка все новости
     */
    @FindBy(xpath = "//div[@class='side-slider__bottom']/a[@class='btn btn--empty']")
    private WebElementFacade allNewsButton;

    /**
     * Кнопка следующая новость
     */
    @FindBy(xpath = "//section[contains(@class,'news')]//div[contains(@class,'btn--next')]")
    private WebElementFacade nextArrow;

    /**
     * Кнопка предыдущая новость
     */
    @FindBy(xpath = "//section[contains(@class,'news')]//div[contains(@class,'btn--prev')]")
    private WebElementFacade prevArrow;

    /**
     * Заголовок слайдера новости
     */
    @FindBy(xpath = "//div[@class='side-nav__block']/h2")
    private WebElementFacade newsHeader;

    /**
     * Блок 'Пресс-релизы'
     */
    @FindBys({@FindBy(xpath = "//div[@class='news-list__row']")})
    private List<WebElementFacade> pressCenterBlocks;

    /**
     * Заголовки с месяцами и годом
     */
    @FindBys({@FindBy(xpath = "//h2[@class='news-list__title-month']")})
    private List<WebElementFacade> months;

    /**
     * Кнопки перехода на n-ю страницу Пресс-релизов
     */
    @FindBys({@FindBy(xpath = "//a[@class='paginator__list-link']")})
    private List<WebElementFacade> pressCenterPage;

    /**
     * Сайд-бар на странице 'Фото и видео'
     */
    @FindBys({@FindBy(xpath = "//a[contains(@class,'side-bar__link--icon')]")})
    private List<WebElementFacade> photoAndVideoMenuItems;

    /**
     * Локатор годов в подменю сайд-бара
     */
    private final By itemYearLocator = By.xpath(".//following-sibling::div/ul/li/a");

    /**
     * Локатор картинки
     */
    private final By imageLocator = By.xpath(".//img");

    /**
     * Локатор текста
     */
    private final By textLocator = By.xpath(".//a[contains(@class, 'title')]");

    /**
     * Все фото на странице
     */
    @FindBys({@FindBy(xpath = "//div[@class='gallery-item']/ancestor-or-self::*[1]/div")})
    private List<WebElementFacade> photoAndVideoItems;

    /**
     * Ошибка 'За выбранный период информация отсутствует'
     */
    @FindBy(xpath = "//font[contains(@class, 'error')]")
    private WebElementFacade errorText;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка отображения блока 'Контакты'
     */
    public void visibleNewsContactsBlock() {
        scrollTo(contactsBlock);
        checkTextBlock(contactsBlock.find(By.xpath(".//h3")),
                "Заголовок блока 'Контакты'");

        final List<WebElementFacade> subHeaders = contactsBlock.thenFindAll(By.xpath(".//span"));
        Assertions.assertThat(subHeaders.size())
                .as("Количество заголовков должно быть равно 2")
                .isEqualTo(2);
        for (WebElementFacade subHeader : subHeaders) {
            checkTextBlock(subHeader,
                    "Один из подзаголовков блока 'Контакты'");
        }
        final List<WebElementFacade> contacts = contactsBlock.thenFindAll(By.xpath(".//a"));
        Assertions.assertThat(contacts.size())
                .as("Количество контактов должно быть равно 2")
                .isEqualTo(2);
        Assertions.assertThat(normalize(contacts.get(0).getText()))
                .as("Почта для СМИ не правильная")
                .isEqualTo("pressa@invitro.ru");
        Assertions.assertThat(normalize(contacts.get(1).getText()))
                .as("Почта для коммерческих предложений по рекламе и полиграфии не правильная")
                .isEqualTo("reklama@invitro.ru");
    }

    /**
     * Клик по рандомному году
     */
    public void randomClickOnYears() {
        List<WebElementFacade> years = getYears();
        do {
            randomClick(years);
            waitForLoadStarted();
            waitForLoadCompleted();
//            waitABit(5000);
            years = getYears();
        } while (errorText.isVisible());
    }

    /**
     * Проверка и сбор списка годов в выборе периода новостей
     */
    public List<WebElementFacade> getYears() {
        List<WebElementFacade> years = new ArrayList<>();
        for (WebElementFacade year : yearNewsArchives) {
            assertElementIsDisplayed(year,
                    "Год не отображается");
            assertTextIsNotBlank(year,
                    "Текст года пустой");
            years.add(year);
        }
        return years;
    }

    /**
     * Клик по указанному году в выборе периода новостей
     * @param yearStr год
     */
    public void clickArchiveNewsYear(String yearStr) {
        for (WebElementFacade yearElement : getYears()) {
            if (yearElement.getText().equals(yearStr)) {
                yearElement.click();
                return;
            }
        }
        Assertions.assertThat(yearStr)
                .as("Нет такого года в списке")
                .isNotNull();
    }

    /**
     * Проверка правильности выбранного года по заголовкам месяцев
     */
    public void checkYear() {
        // Проверка каждого доступного заголовка с месяцем на первой странице пагинации
        monthes.forEach(month -> {
            scrollTo(month);
            Assertions.assertThat(month.getText())
                    .as("Год не содержится в месяце")
                    .contains(normalize(currentYearLocator.getText()));
        });
    }

    /**
     * Проверка детальной страницы статьи
     * (блоки, наличие текста)
     */
    public void checkDetailPage() {
        WebElementFacade backButton = article.find(By.xpath(".//a[contains(@class,'back-link')]"));
        scrollTo(article);
        checkTextBlock(article,
                "Статья");
        checkButton(backButton,
                "Кнопка 'Назад к списку'");

        if (getDriver().getCurrentUrl().contains("about/press_relizes/")) {
            Assertions.assertThat(backButton.getAttribute("href"))
                    .as("Не верная ссылка на кнопке 'Назад к списку' в статье")
                    .contains("/about/press_relizes/");
        } else {
            Assertions.assertThat(backButton.getAttribute("href"))
                    .as("Не верная ссылка на кнопке 'Назад к списку' в статье")
                    .contains("/about/news/");
        }

        assertElementIsDisplayed(article.find(By.xpath(".//span[contains(@class,'news-date')]")),
                "Дата статьи не отображается");

        // Проверка на наличие ссылок в тексте и проверка их
        List<WebElementFacade> allText = article.thenFindAll(text);
        for (WebElementFacade paragraph : allText) {
            scrollTo(paragraph);
            assertElementIsDisplayed(paragraph,
                    "Текст на детальной странице новости не отображается");
        }

        scrollTo(contacts);
        checkTextBlock(contacts,
                "Блок с контактами");
    }

    /**
     * Клик по случайной статье
     */
    public void clickRndNews() {
        randomClick(newsLinks);
//        waitABit(5000);
    }

    /**
     * Проверка заголовка блока 'Новости'
     */
    public void checkNews() {
        scrollTo(newsHeader);
        assertElementIsDisplayed(newsHeader,
                "Заголовок не отображается");
        Assertions.assertThat(newsHeader.getText())
                .as("Заголовок не тот, что ожидался")
                .isEqualTo("Новости");
    }

    /**
     * Проверка кнопки 'Все новости' в слайдере новостей
     */
    public void checkButtonsAllNews() {
        scrollTo(allNewsButton);
        checkButton(allNewsButton,
                "Кнопка 'Все новости'");
    }

    /**
     * Проверка стрелки 'Следующая' в слайдере новостей
     */
    public void checkNextArrow() {
        scrollTo(newsHeader);
        assertElementIsDisplayed(nextArrow,
                "Стрелка вправо в слайдере новостей не отображается");
        final String hideNews = find(allNewsLocator).getText();
        nextArrow.click();
        String newNews = find(allNewsLocator).getText();
        Assertions.assertThat(newNews)
                .as("Новости не прокрутились")
                .isNotEqualTo(hideNews);
    }

    /**
     * Проверка стрелки 'Предыдущая' в слайдере новостей
     */
    public void checkPrevArrow() {
        scrollTo(newsHeader);
        assertElementIsDisplayed(prevArrow,
                "Стрелка влево в слайдере новостей не отображается");
        final String hideNews = find(allNewsLocator).getText();
        prevArrow.click();
        String newNews = find(allNewsLocator).getText();
        Assertions.assertThat(newNews)
                .as("Новости не прокрутились")
                .isNotEqualTo(hideNews);
    }

    /**
     * Проверить отображение всех статей на выбранной странице
     */
    public void visiblePressCenterBlock() {
        final String pattern = "^\\d{2}$";
        for (WebElementFacade element : pressCenterBlocks) {
            scrollTo(element);
            WebElementFacade subElement = element.find(By.xpath(".//div/span[contains(@class, 'day')]"));
            assertElementIsDisplayed(subElement,
                    "День в блоке статьи не отображается");
            Assertions.assertThat(normalize(subElement.getText()))
                    .as("Значение не соответствует шаблону")
                    .containsPattern(pattern);
            subElement = element.find(By.xpath(".//div/span[contains(@class, 'month')]"));
            assertElementIsDisplayed(subElement,
                    "Месяц в блоке статьи не отображается");
            Assertions.assertThat(normalize(subElement.getText()))
                    .as("Значение не соответствует шаблону")
                    .containsPattern(pattern);
            subElement = element.find(By.xpath(".//div/span[contains(@class, 'separator')]"));
            assertElementIsDisplayed(subElement,
                    "Разделитель в блоке статьи не отображается");
            Assertions.assertThat(normalize(subElement.getText()))
                    .as("Значение не соответствует шаблону")
                    .isEqualTo("/");
            List<WebElementFacade> links = element.thenFindAll(By.xpath(".//a"));
            for (WebElementFacade link : links) {
                assertElementIsDisplayed(link,
                        "Ссылка в блоке статьи не отображается");
                assertTextIsNotBlank(link,
                        "Ссылка в блоке статьи не имеет текста");
            }
        }

        for (WebElementFacade element : months) {
            scrollTo(element);
            checkTextBlock(element,
                    "Заголовок с месяцем и годом");
        }
    }

    /**
     * Проверить переход на страницу пагинации
     * @param number номер страницы пагинации
     */
    public void clickPressCenterPage(String number) {
        for (WebElementFacade element : pressCenterPage) {
            scrollTo(element);
            if (element.getText().equals(number)) {
                clickOn(element);
                break;
            }
        }
    }


    /**
     * Проверка меню на странице 'Фото и Видео'
     */
    public void checkPhotoAndVideoMenu () {
        for (WebElementFacade element : photoAndVideoMenuItems) {
            scrollTo(element);
            final WebElementFacade icon = element.find(imageLocator);
            checkImageBlock(icon,
                    "Иконка Фотогалереи или Видеогалереи в сайд-баре");
            checkButton(element,
                    "Один из пунктов меню на странице 'Фото и Видео'");

            Assertions.assertThat(element.getAttribute("href"))
                    .as("Отсутствует ссылка в сайд-баре на странице 'Фото и Видео'")
                    .contains("/about/gallery/");
        }
    }

    /**
     * Проверка блоков на странице 'Фото и Видео'
     */
    public void checkAllBlockOnPage() {
        for (WebElementFacade block : photoAndVideoItems) {
            scrollTo(block);
            assertElementIsDisplayed(block,
                    "Блок с фото на странице 'Фото и Видео' не отображается");
            checkImageBlock(block.find(imageLocator),
                    "Фото блока");
            checkTextBlock(block.find(textLocator),
                    "Заголовок блока");
        }
    }

    /**
     * Клик по пункту меню
     *
     * @param item Пункт меню
     */
    public void clickPhotoLeftMenuButton(String item) {
        WebElementFacade itemMenu = getMenuItemByText(item);
        Assertions.assertThat(itemMenu)
                .as("Не найден пункт меню с текстом: " + item)
                .isNotNull();
        scrollTo(itemMenu);
        clickOn(itemMenu);
    }

    /**
     * Вспомогательный метод для поиска совпадений значений по меню
     *
     * @param item Пункт меню
     */
    protected WebElementFacade getMenuItemByText(String item) {
        for (WebElementFacade element : photoAndVideoMenuItems) {
            if (normalize(element.getText()).equals(item)) {
                return element;
            }
        }
        return null;
    }

    /**
     * Клик по году в списке меню
     *
     * @param item     Пункт меню
     * @param yearStr  Год
     */
    public void clickPhoto2018LeftMenuButton(String yearStr, String item) {
        WebElementFacade itemMenu = getMenuItemByText(item);
        List<WebElementFacade> years = itemMenu.thenFindAll(itemYearLocator);
        scrollTo(itemMenu);
        for (WebElementFacade year : years) {
            if (normalize(year.getText()).equals(yearStr)) {
                scrollTo(year);
                clickOn(year);
                break;
            }
        }
    }
}