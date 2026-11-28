package invitro.ru.automation.android.web.testpackage.pages;

import static java.time.temporal.ChronoUnit.SECONDS;

import com.gargoylesoftware.htmlunit.ElementNotFoundException;
import invitro.ru.automation.android.web.testpackage.data.NativeContextRunnable;
import invitro.ru.automation.core.DevicePool;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.offset.PointOption;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.assertj.core.api.Assertions;
import org.jetbrains.annotations.NotNull;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class MobilePage extends PageObject {

//----------------------------------------------------- Локаторы -----------------------------------------------------//

    /**
     * Сообщение о несуществующей странице
     */
    protected final By errorPage = By.xpath("//div[@class='empty-page__title' and (text()='Страница не найдена')]"); // страница 404

    /**
     * Все поле левого меню
     */
    protected final By sideBarFieldLocator =
        By.xpath("//div[contains(@class,'row')]/div[contains(@class,'side-bar')]");

    /**
     * Все кнопки с ссылками левого меню
     */
    protected final By sideBarMenuItemsLocator = By.xpath("//li[contains(@class,'side-bar')]/a[1]");

    /**
     * Иконка левого меню
     */
    private final By sideBarMenuItemsIcon = By.xpath("./img");

    /**
     * Локатор пунктов меню страницы
     */
    private final By allPageMenuItemsLocator = By.xpath("//li[contains(@class,'side-bar')]/a[1]");

    /**
     * Локатор кнопки 'Корзина'
     */
    protected final By basketBtnLocator = By.xpath("//div[@class='invitro_header-cart']//a");

    /**
     * Кнопка закрытия виджета
     */
    private final By closeWidgetButton = By.xpath("//div[contains(@id, 'monitoring_close')]");
    //div[@class='monitoring_widget']//img - старый икспас, может быть еще пригодится

    /**
     * Кнопка закрытия виджета с предложением (иконка в виде подарка)
     */
    private final By closeWidgetOfferButton = By.xpath("//div[contains(@class,'widget-offer__close')]");

    /**
     * Локатор всех пунктов главного меню
     */
    protected final By mainMenuItemsLocator = By.xpath("//*[contains(@class,'header-menu__link--title')]");

    /**
     * Блок с бургер меню
     */
    private final By burgerMenu = By.xpath("//div[@class='header-menu__content']");

    /**
     * Все элементы бургер меню
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'desktop')]//*[contains(@class,'header-menu__link')]")})
    private List<WebElementFacade> allBurgerMenuItems;

    /**
     * Заголовок страницы
     */
    @FindBy(xpath = "//div[contains(@class,'title-block')]/h1")
    private WebElementFacade headline;

    /**
     * Заголовки полей в поп-апах
     */
    private final By allHeadingNamesPopUp =
        By.xpath("//div[@class='mfp-content']//label[@class='label']");

    /**
     * Локатор списка лейблов на форме
     */
    private final By labelsOnFormLocator = By.xpath(".//label");

    /**
     * Локатор инпута относительно лейбла на форме
     */
    private final By inputNearLabelLocator = By.xpath("../*[contains(@class, 'input')]" +
            "|../input");

    /**
     * Локатор для открытия меню страницы
     */
    private final By pageMenuLocator = By.xpath("//div[contains(@class,'side-bar__title')]");

    /**
     * Активный элемент левого меню
     */
    private final By sideBarMenuActiveItem = By.xpath(
        "//li[contains(@class,'side-bar__link--open') or contains(@class,'side-bar__items--active')]/a |" +
            "//a[contains(@class,'side-bar__link--open') or contains(@class,'side-bar__items--active')]");

    private final By lowBlockListLocator = By.xpath("//div[@class='invitro_header-fixed_item-container']/..");

    /**
     * Кнопка закрытия уведомлений
     */
    @FindBy(xpath = "//div[@class='close-block'][1]")
    private WebElementFacade notificationCloseButton;

    /**
     * Все кнопки закрытия уведомлений
     */
    @FindBys({@FindBy(xpath = "//div[@class='close-block']")})
    private List<WebElementFacade> notificationCloseButtons;

    /**
     * Список уведомлений
     */
    @FindBy(xpath = "//div[contains(@class,'attention--header--list')]")
    private WebElementFacade popUpList;

    /**
     * Показать все предупреждения
     */
    private final By showAllWarnings = By.xpath(".//button[text()='Показать всё']");

    /**
     * Все кнопки закрытия уведомлений
     */
    private final By notificationCloseButtonsPath = By.xpath("//div[@class='close-block']/*[1]");

    /**
     * Локатор кнопки открытия выбора раздела сайта
     */
    private final By btnChooseSectionLocator = By.xpath("//div[contains(@class,'mobile')]//div[@class='invitro_header-target_audience']");

    /**
     * Локатор списка доступных разделов сайта
     */
    private final By popupItemsLocator = By.xpath("//div[not(contains(@class,'hide'))]/a[contains(@class,'invitro_header-target_audience-item')]");

    /**
     * Локатор виджета мониторинга ковида
     */
    private final By widgetCovidMonitoringLocator = By.xpath("//div[@class='monitoring_widget']");

    private final By widgetCookieLocator = By.xpath("//div[contains(@class,'attention--page attention--fixed attention--white cookie--popup')]");

    @FindBy(xpath = "//button[@data-action='save_cookie']")
    private WebElementFacade cookieWidgetCloseBtn;

    /**
     * Локатор поля ввода номера телефона
     */
    private final By telephoneInputLocator = By.xpath("//XCUIElementTypeTextField[@value='_ (___) ___-__-__']|//XCUIElementTypeOther[@name='Телефон']/../XCUIElementTypeTextField");

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Красные поля 'Имя' и 'Телефон'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'_error')]")})
    List<WebElementFacade> fieldsError;

//    /**
//     * Клик по элементу
//     * @param test Объект, по которому происходит клик
//     */
//    public void clickOn(WebElement test) {
//        test.click();
////        waitABit(5000);
//    }

    /**
     * Нормализует текст по регистру и пробелам
     * @param text Текст
     */
    public String normalize(String text) {
        return text.replaceAll("\n", " ")
            .replaceAll("\t", " ")
            .replaceAll("\r", " ")
            .replaceAll(Character.toString((char) 160), " ")
            .replaceAll(Character.toString((char) 10), " ")
            .replaceAll("  *", " ")
            .trim();
    }

    /**
     * Проверка видимости элемента
     * @param test Элемент, видимость которого проверяется
     * @param message Изображение, выдаваемое при отсутствии элемента
     */
    public void assertElementIsDisplayed(WebElementFacade test, String message) {
        Assertions.assertThat(isElementDisplayed(test))
            .as(message)
            .isTrue();
    }

    /**
     * Проверка существования изображения
     * @param image Элемент изображения на странице
     * @param message Сообщение, которое отображается при несуществующем изображении
     */
    public void assertIsImageOpened(WebElementFacade image, String message) {
        Assertions.assertThat(isImageOpened(image))
            .as(message)
            .isTrue();
    }

    /**
     * Проверка, что изображение открывается
     * @param url url картинки
     * @param description Текст ошибки
     */
    public void assertIsImageOpened(String url, String description) {
        Assertions.assertThat(checkLinkNotFound(normalizeURL(url)))
            .as(description)
            .isTrue();
    }

    /**
     * Метод проверки отображения элемента на экране (1 часть)
     * @param test Элемент на странице
     */
    public boolean isElementDisplayed(WebElementFacade test) {
        try {
            WebElementFacade element = test.withTimeoutOf(30, ChronoUnit.SECONDS).waitUntilVisible();
            return element.isDisplayed();
        } catch (WebDriverException e) {
            return false;
        }
    }

    public void enterText(WebElement element, String text) {
        element.sendKeys(text);
    }

    /**
     * Скролл к блоку
     * @param test Блок, к которому происходит скролл
     */
    public void scrollTo(WebElement test) {
        final JavascriptExecutor driver = (JavascriptExecutor) getDriver();
        driver.executeScript("arguments[0].scrollIntoView();", test);
        driver.executeScript("if(window.pageYOffset>=60) scrollBy(0, -60); else scroll(0, 0);");
    }

    /**
     * Возвращает, открылось ли изображение в новой вкладке
     * @param img Элемент изображение на странице, имеющий аттрибут {@code src}, по которому можно открыть изображение
     * @return Результат открытия - {@code true}, если изображение открылось, {@code false}, если изображение не открывается
     */
    public boolean isImageOpened(WebElementFacade img) {
        String URL = img.getAttribute("src");
        return checkLinkNotFound(normalizeURL(URL));
    }

    /**
     * Проверить ссылку на ошибку 404
     * @param URL Строка ссылки
     * @return Истина, если страница по ссылке {@code URL} рабочая
     */
    private boolean checkLinkNotFound(String URL) {
        WebDriver driver = getDriver();
        String currentWindow = driver.getWindowHandle();
        if (DevicePool.isIos) {
            openNewTabSafari();
        }
        if (DevicePool.isAndroid) {
            ((JavascriptExecutor) driver).executeScript("window.open();");
        }
        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(currentWindow)) {
                driver.switchTo().window(tab);
                break;
            }
        }
        driver.get(URL);
        boolean not404;
        try {
            driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
            find(errorPage).isVisible();
            driver.manage().timeouts().implicitlyWait(MainPage.IMPLICITLY_WAIT_TIMEOUT, TimeUnit.SECONDS);
            not404 = true;
        } catch (WebDriverException e) {
            not404 = false;
        }
        for (String windowHandles : driver.getWindowHandles()) {
            if (!windowHandles.equals(currentWindow)) {
                driver.close();
                driver.switchTo().window(currentWindow);
            }
        }
//        resetImplicitTimeout();
        return not404;
    }

    /**
     * Метод возвращения на предыдущую страницу
     */
    public void returnToPreviousPage() {
        getDriver().navigate().back();
    }

    /**
     * Находит все отображаемые пункты левого меню
     * @return Отображаемые пункты меню
     */
    public List<String> getSideBarMenuItems() {
        if (DevicePool.isAndroid) {
            find(sideBarFieldLocator).withTimeoutOf(20, ChronoUnit.SECONDS).waitUntilVisible();
        }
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
     * Проверить, что элемент содержит текст
     * @param element Элемент с текстом
     * @param message Сообщение об отсутствии текста в элементе
     */
    protected void assertTextIsNotBlank(WebElementFacade element, String message) {
        Assertions.assertThat(normalize(element.getText()))
            .as(message)
            .isNotBlank();
    }

    /**
     * Метод содержит в себе два метода -
     * assertElementIsDisplayed и
     * assertTextIsNotBlank
     * @param locator локатор элемента
     * @param text начало текста ошибки
     */
    public void checkTextBlock(WebElementFacade locator, String text) {
        assertElementIsDisplayed(locator,
            text + " не отображается");
        assertTextIsNotBlank(locator,
            text + " не содержит текста");
    }

    /**
     * Метод содержит в себе два метода -
     * assertElementIsDisplayed и
     * assertImageIsOpened
     * @param locator локатор элемента
     * @param text начало текста ошибки (...не отображается, ...не открывается)
     */
    public void checkImageBlock(WebElementFacade locator, String text) {
        assertElementIsDisplayed(locator,
            text + " не отображается");
        assertIsImageOpened(locator,
            text + " не открывается");
    }

    /**
     * Возвращает список строк главного меню
     * @return список строк, взятых из главного меню. Попадают даже закрытые пункты меню
     */
    public List<String> getMainMenuItems() {
        List<String> menuItems = new ArrayList<>();
        final List<WebElementFacade> mainMenuItems = findAll(mainMenuItemsLocator);
        for (WebElementFacade item : mainMenuItems) {
            if (item.isDisplayed() && !normalize(item.getText()).equals("")) {
                menuItems.add(item.getText());
            }
        }
        return menuItems;
    }

    /**
     * Проверяет, что у указанных в {@code menuItemsForCheck} элементов отображаются иконки
     * @param menuItemsForCheck Список элементов, у которых должны отображаться иконки.
     */
    public void checkIconsForSideMenuItems(List<String> menuItemsForCheck) {
        Assertions.assertThat(getSideBarMenuItems())
            .as("В меню видны не все пункты")
            .containsAll(menuItemsForCheck);
        List<WebElementFacade> sideBarMenuElements = findAll(sideBarMenuItemsLocator);
        for (WebElementFacade element : sideBarMenuElements) {
            if (element.isDisplayed() && menuItemsForCheck.contains(normalize(element.getText()))) {
                WebElementFacade icon = element.then(sideBarMenuItemsIcon);
                assertElementIsDisplayed(icon, "Иконка пункта " + normalize(element.getText()) + " не отображается");
                Assertions.assertThat(isImageOpened(icon))
                    .as("Иконка пункта " + normalize(element.getText()) + " не открывается")
                    .isTrue();
            }
        }
    }

    /**
     * Закрыть виджет мониторинга
     */
    public void closeCovidWidget() {
        try {
            WebElementFacade widget = find(closeWidgetButton).withTimeoutOf(20, ChronoUnit.SECONDS).waitUntilVisible();
            clickOn(widget);
//            waitABit(1000);
        } catch (WebDriverException ignore) {
        }
    }

    /**
     * Закрыть виджет с предложением (иконка с подарком)
     */
    public void closeWidgetOffer() {
        try {
            WebElementFacade widget = find(closeWidgetOfferButton).withTimeoutOf(20, ChronoUnit.SECONDS).waitUntilVisible();
            clickOn(widget);
//            waitABit(1000);
        } catch (WebDriverException ignore) {
        }
    }

    /**
     * Кликнуть по пункту бургер меню
     * @param menuName Текст бургер меню, по которому необходимо кликнуть
     */
    public void clickOnBurgerMenuOption(String menuName) {
        for (WebElementFacade element : allBurgerMenuItems) {
            scrollTo(element);
            if (normalize(element.getText()).equals(menuName)) {
                element.click();
//                waitForLoadStarted();
                waitForLoadCompleted();
                return;
            }
        }
        Assert.fail("Не найден пункт в бургер меню " + menuName);
    }

    /**
     * Проверить отображение бургер меню
     */
    public void checkBurgerMenuBlock() {
        assertElementIsDisplayed(find(burgerMenu),
            "Бургер-меню не отображается");
        Assertions.assertThat(allBurgerMenuItems.size())
            .as("Количество пунктов меню не должно быть равным нулю")
            .isPositive();
    }

    /**
     * Раскрыть пункт меню страницы
     * @param element Элемент на странице
     */
    public void clickOnOpenAreaOfSideMenuElement(WebElement element) {
        // scrollTo(element);
        Actions actions = new Actions(getDriver());
        if (DevicePool.isIos) {
            JSClickWithOffset(element, (int) (element.getSize().width * 0.99), 2);
        }
        if (DevicePool.isAndroid) {
            actions.moveToElement(element, (int) (element.getSize().width * 0.48), 0).click().perform();
        }
    }

    /**
     * Раскрыть пункт меню страницы с текстом {@code menuName}
     * @param menuName Текст пункта меню страницы
     */
    public void clickOnOpenPageMenuElement(String menuName) {
        final List<WebElementFacade> all = findAll(allPageMenuItemsLocator);
        for (WebElementFacade element : all) {
            scrollTo(element);
            if (element.isDisplayed() && normalize(element.getText()).equals(menuName)) {
                clickOnOpenAreaOfSideMenuElement(element);
//                waitABit(3000);
                return;
            }
        }
        Assert.fail("Не найден видимый пункт меню " + menuName);
    }

    /**
     * Кликнуть по пункту меню страницы с текстом {@code menuName}
     * @param menuName Текст пункта меню страницы
     */
    public void clickOnPageMenuElement(String menuName) {
        final List<WebElementFacade> all = findAll(allPageMenuItemsLocator);
        for (WebElementFacade element : all) {
            scrollTo(element);
            if (element.isDisplayed() && normalize(element.getText()).equals(menuName)) {
                clickOn(element);
                waitForLoadStarted();
                waitForLoadCompleted();
                return;
            }
        }
        Assert.fail("Не найден видимый пункт меню " + menuName);
    }

    /**
     * Метод кликающий на случайный элемент из списка
     * @param test Список элементов
     */
    public void randomClick(List<WebElementFacade> test) {
        withTimeoutOf(10, SECONDS)
                .waitForCondition()
                .until(driver -> test.size() > 0);
        int random_number = new Random().nextInt(test.size());
        final WebElementFacade rndElement = test.get(random_number);
//        scrollTo(rndElement);
        jsClick(rndElement);
    }

    /**
     * Метод кликающий на случайный элемент из списка элементов, которые находятся по пути {@code xpath}
     * @param xpath Путь к элементам
     */
    public void randomClick(By xpath) {
        randomClick(findAll(xpath));
    }

    /**
     * Клик по элементу через js
     * @param webElement Элемент, по которому происходит клик
     */
    public void jsClick(WebElementFacade webElement) {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].click();", webElement);
    }

    /**
     * Принудительный клик по элементу (даже если область не кликабельна)
     * @param element Элемент на странице
     */
    public void actionClick(WebElementFacade element) {
        if (DevicePool.isAndroid) {
            Actions actions = new Actions(getDriver());
            actions.moveToElement(element).click().pause(3000).perform();
        }
        if (DevicePool.isIos) {
            specialJSClick(element);
        }
    }

    /**
     * Проверить что в заголовке отображается текст {@code header}
     * @param header Текст, с которым будет сравниваться заголовок страницы
     */
    public void checkHeadlineVisible(String header) {
        scrollTo(headline);
        assertElementIsDisplayed(headline,
            "Заголовок не отображается");
        Assertions.assertThat(normalize(headline.getText()))
            .as("Заголовок не тот, что ожидался")
            .isEqualTo(header);
    }

    /**
     * Проверка открытия ссылки в новом окне
     * @param element Ссылка
     */
    public void checkLinkInAnotherWindow(WebElementFacade element) {
        String URL = element.getAttribute("href");
        Assertions.assertThat(checkLinkNotFound(normalizeURL(URL)))
            .as("Ссылка ведёт на страницу 404")
            .isTrue();
    }

    @NotNull
    protected String normalizeURL(String URL) {
        if (URL.startsWith("/")) {
            final URI uri = URI.create(getDriver().getCurrentUrl());
            URL = uri.getScheme() + "://" + uri.getAuthority() + URL;
        }
        if (!URL.startsWith("http")) {
            URL = getDriver().getCurrentUrl() + URL;
        }
        return URL;
    }

    /**
     * Вводит текст {@code value} в поле {@code input} на форме {@code formLocator}
     * @param formLocator Локатор формы, на которой находится поле {@code input}
     * @param input Текст label'а, относительно которого находится инпут
     * @param value Текст, который вводится в {@code input}
     */
    public void inputValueInFormGeneral(By formLocator, String input, String value) throws ParseException {
        final WebElementFacade form = find(formLocator);
        final List<WebElementFacade> labels = form.thenFindAll(labelsOnFormLocator);
        for (WebElementFacade label : labels) {
            scrollTo(label);
            if (normalize(label.getText()).equals(input) || (label.getText().isEmpty() && input.toLowerCase(Locale.ROOT).contains("дата рождения"))) {
                final WebElementFacade inputElement = label.find(inputNearLabelLocator);
                assertElementIsDisplayed(inputElement, String.format("Текстовое поле %s не отображается", input));
                jsClick(inputElement);
                waitABit(2000);
                for (char ch : value.toCharArray()) {
                    inputElement.sendKeys(String.valueOf(ch));
                }

                if (input.toLowerCase().contains("дата рождения")) {
                    if (label.getText().isEmpty()) {
                        checkTextBlock(label.find(By.xpath("./span")), "Заголовок поля 'Дата рождения'");
                    }
                    inputElement.sendKeys(Keys.ENTER);
                    waitABit(1000);
                    value = parseDate(value);
                }
                Assertions.assertThat(inputElement.getValue())
                        .as("В поле %s содержится не тот текст", input)
                        .isEqualTo(value);
                return;
            }
        }
        Assertions.fail(String.format("Поля с именем %s не найдено", input));
    }

    @NotNull
    protected String parseDate(String value) throws ParseException {
        SimpleDateFormat oldDate = new SimpleDateFormat("ddMMyyyy");
        SimpleDateFormat newDate = new SimpleDateFormat("dd.MM.yyyy");
        Date date = oldDate.parse(value);
        return newDate.format(date);
    }

    /**
     * Вводит номер телефона на форме {@code formLocator} и сверяет с ожидаемым сождержимым
     * @param formLocator Локатор формы, на которой находится поле ввода телефона
     * @param phone Вводимый номер телефона без разделителей и кода страны
     * @param checkPhone Телефон, который ожидается в поле после ввода {@code phone}
     */
    public void inputTelephoneInFormGeneral(By formLocator, String phone, String checkPhone) {
        if (DevicePool.isIos) {
            fillPhoneInIPhone(formLocator, phone, checkPhone);
        }
        if (DevicePool.isAndroid) {
            fillPhoneInAndroid(formLocator, phone, checkPhone);
        }
    }

    protected void fillPhoneInIPhone(By formLocator, String phone, String checkPhone) {
        AppiumDriver<MobileElement> mobileElementDriver = getMobileAppiumDriver();
        MobileElement mobileElementForm = mobileElementDriver.findElement(formLocator);
        List<MobileElement> mobileElementLables = mobileElementForm.findElements(labelsOnFormLocator);
        for (MobileElement label : mobileElementLables) {
            if (label.getText().toLowerCase().contains("телефон") && label.getText().length() < 20) {
                final MobileElement inputElement = label.findElement(inputNearLabelLocator);
                scrollTo(inputElement);
                WebElement webInput = label.findElement(inputNearLabelLocator);
                doInAppContext(driver -> {
                    AppiumDriver<MobileElement> mobileElementDriver2 = getMobileAppiumDriver();
                    MobileElement telephoneInput = mobileElementDriver2.findElement(telephoneInputLocator);
                    telephoneInput.click();
                    waitABit(500);
                    for (char ch : phone.toCharArray()) {
                        MobileElement num = mobileElementDriver.findElementByAccessibilityId(String.valueOf(ch));
                        num.click();
                    }
                });
                closeKeyboardIos();
                Assertions.assertThat(webInput.getAttribute("value"))
                    .as("В поле телефона содержится не тот текст")
                    .isEqualTo(checkPhone);
                return;
            }
        }
        Assertions.fail("Поля с телефоном не найдено");
    }

    protected void fillPhoneInAndroid(By formLocator, String phone, String checkPhone) {
        final WebElementFacade form = find(formLocator);
        final List<WebElementFacade> labels = form.thenFindAll(labelsOnFormLocator);
        for (WebElementFacade label : labels) {
            if (label.getText().toLowerCase().contains("телефон") && label.getText().length() < 20) {
                scrollTo(label);
                final WebElementFacade inputElement = label.find(inputNearLabelLocator);
                assertElementIsDisplayed(inputElement, "Текстовое поле телефона не отображается");
                inputElement.click();
                for (char ch : phone.toCharArray()) {
                    inputElement.sendKeys(String.valueOf(ch));
                }
                Assertions.assertThat(inputElement.getValue())
                        .as("В поле телефона содержится не тот текст")
                        .isEqualTo(checkPhone);
                return;
            }
        }
        Assertions.fail("Поля с телефоном не найдено");
    }

    /**
     * Открытие/закрытие меню страницы
     */
    public void openPageMenu() {
        WebElementFacade pageMenu = find(pageMenuLocator);
        scrollTo(pageMenu);
        assertElementIsDisplayed(pageMenu,
            "Кнопка меню страницы не отображается");
        pageMenu.click();
//        specialJSClick(pageMenu);
    }

    /**
     * Метод получает активный элемент левого меню
     */
    public String getActiveSideBarMenuItem() {
        find(sideBarFieldLocator).withTimeoutOf(20, ChronoUnit.SECONDS).waitUntilVisible();
        List<WebElementFacade> activeItems = findAll(sideBarMenuActiveItem);
        Assertions.assertThat(activeItems.size())
            .as("В меню нет активных пунктов или активно больше одного пункта: " +
                activeItems.stream()
                    .map(WebElementFacade::getText)
                    .collect(Collectors.toList()))
            .isEqualTo(1);
        final WebElementFacade pageMenuActive = find(By.xpath("//a[contains(@class,'header-nav__link--active')]"));
        checkVisibleElement(pageMenuActive);
        return normalize(element(pageMenuActive).getText());
    }

    /**
     * Метод проверки видимости элемента (1 часть)
     * @param test Элемент на странице
     */
    public void checkVisibleElement(WebElementFacade test) {
        WebElementFacade element = test.withTimeoutOf(30, ChronoUnit.SECONDS).waitUntilVisible();
        Assertions.assertThat(element.isDisplayed()).as(test.toString() + " not visible").isTrue();
    }

    /**
     * Проверка что в блоке есть текст (используется String)
     * @param element Текст на странице
     * @param description Текст ошибки
     */
    public void assertTextIsNotBlank(String element, String description) {
        Assertions.assertThat(normalize(element)).as(description).isNotBlank();
    }

    /**
     * Проверка содержания заголовков полей поп-апа
     */
    public List<String> getAllHeadingNamesPopUp() {
        List<WebElementFacade> popUpElements = findAll(allHeadingNamesPopUp);
        List<String> result = new ArrayList<>();
        for (WebElementFacade element : popUpElements) {
            if (element.isDisplayed()) {
                String fullString = normalize(element.getText());
                try {
                    List<WebElementFacade> allChild = element.thenFindAll(By.xpath("./*"));
                    for (WebElementFacade child : allChild) {
                        fullString = fullString.replace(normalize(child.getTextContent()), "");
                    }
                } catch (WebDriverException ignore) {
                }
                result.add(normalize(fullString));
            }
        }
        return result;
    }

    /**
     * Поворачивает устройство в портретную или ландшафтную ориентацию
     */
    public void rotateDevice() {
//        AndroidDriver<AndroidElement> driver = ((AndroidDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
        AppiumDriver driver = getAppiumDriver();
        ScreenOrientation orientation = driver.getOrientation();
        if (orientation.equals(ScreenOrientation.PORTRAIT)) {
            orientation = ScreenOrientation.LANDSCAPE;
        } else {
            orientation = ScreenOrientation.PORTRAIT;
        }
        driver.rotate(orientation);
    }

    /**
     * Закрывает уведомления
     */
    public void closeNotification() {
        try {
            notificationCloseButton.withTimeoutOf(60, ChronoUnit.SECONDS).waitUntilVisible();
            for (WebElementFacade closeButton : notificationCloseButtons) {
                try {
                    closeButton.click();
//                    waitABit(2000);
                } catch (WebDriverException ignore) {
                }
            }
        } catch (WebDriverException ignore) {
        }
    }

    /**
     * Свайп вверх с начальной и до конечной точки
     * @param startPoint Точка, с которой начинается свайп
     * @param endPoint Точка, на которой свайп останавливается
     */
    public void swipe(PointOption startPoint, PointOption endPoint) {
        AppiumDriver appiumDriver = getAppiumDriver();
        new TouchAction(appiumDriver)
            .longPress(startPoint)
            .moveTo(endPoint)
            .release().perform();
    }

    /**
     * Тап по элементу исполбзуя TouchActions
     * @param elementFacade Элемент для тапа
     */
    public void tap(WebElementFacade elementFacade) {
        new TouchAction(getAppiumDriver())
            .tap(TapOptions.tapOptions()
                .withElement(element(elementFacade)))
            .perform();
    }

    /**
     * Свайп вверх до элемента
     */
    public void swipeUpToElement(WebElementFacade element) {
//        AndroidDriver androidDriver =
//            ((AndroidDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
        AppiumDriver driver = getAppiumDriver();
        Dimension size = driver.manage().window().getSize();
        int counter = 0;
        while (!element.isVisible()) {
            new TouchAction<>(driver).press(
                PointOption.point(size.width / 2, size.height / 2))
                .moveTo(PointOption.point(size.width / 2, 10))
                .release()
                .perform();
            if (counter++ > 10) {
                Assert.fail("Невозможно свайпнуть до элемента");
            }
        }
    }

    /**
     * Свайп вверх
     */
    public void swipeUp() {
//        AndroidDriver androidDriver = ((AndroidDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
        AppiumDriver driver = getAppiumDriver();
        Dimension size = driver.manage().window().getSize();
        swipe(PointOption.point(size.width / 2, size.height / 2),
            PointOption.point(size.width / 2, 10));
    }

    /**
     * Свайп вниз
     */
    public void swipeDown() {
        AppiumDriver driver = getAppiumDriver();
        Dimension size = driver.manage().window().getSize();
        swipe(PointOption.point(size.width / 2, (size.height / 2)),
            PointOption.point(size.width / 2, 10));
    }

    /**
     * Свайп влево
     */
    public void swipeLeft() {
//        AndroidDriver androidDriver = ((AndroidDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
        AppiumDriver driver = getAppiumDriver();
        Dimension size = driver.manage().window().getSize();
        new TouchAction<>(driver)
            .press(PointOption.point(size.width / 2, 30))
            .moveTo(PointOption.point(10, 30))
            .release().perform();
    }

    /**
     * Скрывает отображающуюся клавиатуру
     */
    public void hideKeyboard() {
        if (DevicePool.isAndroid) {
            AndroidDriver<MobileElement> androidDriver = ((AndroidDriver<MobileElement>) ((WebDriverFacade) getDriver()).getProxiedDriver());
            androidDriver.pressKey(new KeyEvent(AndroidKey.BACK));
        }
    }

    /**
     * Метод закрытия всех всплывашек на сайте
     * @param timeout Таймаут проверки наличия поп-апов
     */
    public void closeAttentionPopUp(int timeout) {
        try {
            popUpList.withTimeoutOf(timeout, ChronoUnit.SECONDS).waitUntilVisible();
            try {
                popUpList.findBy(showAllWarnings).waitUntilVisible().click();
//                waitABit(1000);
            } catch (WebDriverException ignore) {
            }
            List<WebElementFacade> notificationCloseButtons = findAll(notificationCloseButtonsPath);
            for (WebElementFacade closeButton : notificationCloseButtons) {
                try {
                    actionClick(closeButton);
                    //                    closeButton.click();
//                    waitABit(2000);
                } catch (WebDriverException ignore) {
                }
            }
        } catch (WebDriverException ignore) {
        }
    }

    /**
     * Проверка существования элемента по указанному пути
     * @param element локатор нужного элемента
     * @param test добавочный путь к локатору
     * @return возвращает true - если указанный путь существует, false - если по указанному пути ничего нет
     */
    public boolean isElementPresent(WebElementFacade element, By test) {
        try {
            element.findElement(test);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Проверка существования элемента по указанному пути
     * @param test локатор в виде By
     * @return возвращает true - если указанный путь существует, false - если по указанному пути ничего нет
     */
    public boolean isElementPresent(By test) {
        try {
            getDriver().findElement(test);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Открывает всплывашку для выбора ЦА сайта
     */
    public void openChooseSectionSite() {
        final WebElementFacade btnChooseSection = find(btnChooseSectionLocator);
        btnChooseSection.withTimeoutOf(20, ChronoUnit.SECONDS).waitUntilVisible();
        clickOn(btnChooseSection);
    }

    /**
     * Выбирает ЦА сайта
     * @param item Наименование ЦА сайта, которую необходимо выбрать
     */
    public void selectSectionSite(String item) {
        final List<WebElementFacade> popupItems = findAll(popupItemsLocator);
        for (WebElementFacade popupItem : popupItems) {
            if (popupItem.isDisplayed() && popupItem.getText().equalsIgnoreCase(item)) {
                clickOn(popupItem);
                waitForLoadStarted();
                waitForLoadCompleted();
//                waitABit(5000);
                return;
            }
        }
    }

    /**
     * Кликает на пункт в нижнем меню
     * @param item Название пункта меню
     */
    public void pressInLowBlock(String item) {
        final List<WebElementFacade> lowBlockList = findAll(lowBlockListLocator);
        for (WebElementFacade itemElement :
            lowBlockList) {
            if (itemElement.isVisible()) {
                WebElementFacade name = itemElement.find(By.xpath(".//span"));
                if (normalize(name.getText()).equals(item)) {
                    clickOn(itemElement);
                    return;
                }
            }
        }
        Assertions.fail("Не найден элемент %s в нижнем блоке меню", item);
    }

    /**
     * Метод для проверки кнопки
     * и выделения полей красным
     * @param button кнопка отправки в поп-апе
     */
    public void checkSendRequestButton(WebElementFacade button) {
        if (isElementDisplayed(button)) {
            scrollTo(button);
            clickOn(button);
//            waitABit(1000);
            // Лист из полей, выделенных красным
            for (WebElementFacade field : fieldsError) {
                scrollTo(field);
                // Проверяем, что поля стали красными
                assertElementIsDisplayed(field, "Поле " + field.getText() + " не выделяется красным цветом");
            }
        } else {
            Assertions.fail("Кнопка 'Отправить заявку' не отображается");
        }
//        waitABit(3000);
    }

    /**
     * Проверка работоспособности выпадающего списка
     * @param displayedSelect Отображаемый выбранный элемент списка.
     * @param optionsInSelect Список, среди элементов которого будет искаться и кликаться необходимый элемент
     * @param optionText Текст элемента, который необходимо кликнуть в выпадающем списке
     */
    public void checkUnusualSelect(WebElementFacade displayedSelect,
                                   List<WebElementFacade> optionsInSelect, String optionText) {
        if (DevicePool.isAndroid) {
            displayedSelect.click();
        }
        if (DevicePool.isIos) {
            specialJSClick(displayedSelect);
        }
        for (WebElementFacade optionElement : optionsInSelect) {
            if (optionElement.getText().equals(optionText)) {
                scrollTo(optionElement);
                jsClick(optionElement);
                Assertions.assertThat(displayedSelect.find(By.xpath(".//span")).getText())
                    .as("Элемент в поле не соответствует выбираемому")
                    .isEqualTo(optionText);
                return;
            }
        }
        Assertions.fail("Город не найден");
    }

    public boolean waitLoading(WebElementFacade element, int seconds) {
        return (element.withTimeoutOf(seconds, ChronoUnit.SECONDS).waitUntilVisible().isDisplayed());
    }

    public boolean waitLoading(By element, int seconds) {
        WebElementFacade byElement = find(element);
        return (byElement.withTimeoutOf(seconds, ChronoUnit.SECONDS).waitUntilVisible().isDisplayed());
    }

    /**
     * Переход на страницу Инвитро по url
     */
    public void openURL(String url) {
        String defaultUrl = getDefaultUrl().replaceAll("/*$", "");
        getDriver().get(defaultUrl + url);
        waitABit(2000);
        if (DevicePool.isIos) {
            withTimeoutOf(Duration.ofSeconds(60)).waitFor(readyStateIsComplete());
        }
        Assertions.assertThat(getDriver().getCurrentUrl())
            .as("Переход на страницу не был осуществлен")
            .isEqualTo(defaultUrl + url);
    }

    public void checkCovidWidgetNotVisibility() {
        checkWidgetNotVisibility(widgetCovidMonitoringLocator, "мониторинга Covid-19");
    }

    public void checkCovidWidgetVisibility() {
        checkWidgetVisibility(widgetCovidMonitoringLocator, "мониторинга Covid-19");
    }

    public void checkCookiesWidgetVisibility() {
        checkWidgetVisibility(widgetCookieLocator, "cookies");
    }

    public void checkCookiesWidgetNotVisibility() {
        checkWidgetNotVisibility(widgetCookieLocator, "cookies");
    }

    private void checkWidgetNotVisibility(By widgetCookieLocator, String s) {
        try {
            final WebElementFacade widgetCovidMonitoring = find(widgetCookieLocator);
            Assertions.assertThat(widgetCovidMonitoring.isDisplayed())
                .as("Виджет %s не закрылся", s)
                .isFalse();
        } catch (NoSuchElementException ignore) {
        }
    }

    private void checkWidgetVisibility(By widgetCookieLocator, String s) {
        try {
            final WebElementFacade widgetCovidMonitoring = find(widgetCookieLocator);
            Assertions.assertThat(waitLoading(widgetCovidMonitoring, 60))
                .as("Виджет %s не отобразился", s)
                .isTrue();
        } catch (ElementNotFoundException e) {
            Assertions.fail("Виджет %s не отобразился", s);
        }
    }

    /**
     * Переходит назад на прошлую страницу
     */
    public void goBack() {
        getDriver().navigate().back();
    }

    /**
     * Метод закрытия виджета с информацией о куках
     */
    public void closeCookiesWidget() {
        cookieWidgetCloseBtn.click();
    }

    /**
     * Метод проверки кнопки с текстом
     * @param locator локатор кнопки
     * @param text название кнопки
     */
    public void checkButton(WebElementFacade locator, String text) {
        assertElementIsDisplayed(locator,
            text + " не отображается");
        Assertions.assertThat(locator.isClickable())
            .as(text + " не кликабельна")
            .isTrue();
    }

    /**
     * Метод проверки кнопки без текста
     * @param locator локатор кнопки
     * @param text название кнопки
     */
    public void checkButtonWithoutText(WebElementFacade locator, String text) {
        assertElementIsDisplayed(locator,
            text + " не отображается");
        Assertions.assertThat(locator.isClickable())
            .as(text + " не кликабельна")
            .isTrue();
    }

    public void checkPageLoad() {
        try {
//            waitABit(3000);
            find(By.xpath("//div[@class='ft-bottom']")).withTimeoutOf(30, SECONDS).waitUntilVisible();
        } catch (WebDriverException e) {
            getDriver().navigate().refresh();
        }
    }

    /**
     * Проверяет, запущен ли stage прогон
     * @return Запущен ли stage прогон
     */
    public boolean isStageUrl() {
        return getDefaultUrl().contains("www-stage");
    }

    /**
     * Ожидает окончания прокрутки слайдера вправо
     * @param parentBlock Родительский блок, относительно которого движется слайдер
     * @param block Блок, который должен отображаться после прокрутки
     */
    protected void waitEndSlidingRight(WebElementFacade parentBlock, WebElementFacade block) {
        withTimeoutOf(10, ChronoUnit.SECONDS)
            .waitForCondition().
            until(a -> block.getLocation().x + block.getSize().width - 10 <= parentBlock.getLocation().x + parentBlock.getSize().width);
    }

    public AppiumDriver getAppiumDriver() {
        if (DevicePool.isAndroid)
            return ((AndroidDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
        if (DevicePool.isIos)
            return ((AppiumDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
        Assertions.fail("Не верный тип мобильной системы");
        return null;
    }

//    public QuitCheckable quitCheckableDriver(){
//        if (DevicePool.isAndroid)
//            return ((CustomAndroidDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
//        if (DevicePool.isIos)
//            return ((CustomIOSDriver) ((WebDriverFacade) getDriver()).getProxiedDriver());
//        Assertions.fail("Не верный тип мобильной системы");
//        return null;
//    }

    public AppiumDriver<MobileElement> getMobileAppiumDriver() {
        if (DevicePool.isAndroid)
            return ((AndroidDriver<MobileElement>) ((WebDriverFacade) getDriver()).getProxiedDriver());
        if (DevicePool.isIos)
            return ((AppiumDriver<MobileElement>) ((WebDriverFacade) getDriver()).getProxiedDriver());
        Assertions.fail("Не верный тип мобильной системы");
        return null;
    }

    public ExpectedCondition<Boolean> readyStateIsComplete() {
        return new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver webDriver) {
                String readyState = (String) ((JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState");

                return readyState.equals("complete");
            }

            public String toString() {
                return "page document's readyState flag to be complete";
            }
        };
    }

    public void JSClickWithOffset(WebElement element, int xOffset, int yOffset) {
        int x = element.getLocation().x + xOffset;
        int y = element.getLocation().y + yOffset;
        JSClickByCoordinate(x, y);
    }

    public void JSClickByCoordinate(int x, int y) {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("var clickEvent= document.createEvent('MouseEvents'); " +
            "clickEvent.initMouseEvent('click', true, true, window, 0,0, 0, arguments[0], arguments[1], false, false,false, false, 0, null); " +
            "document.elementFromPoint(arguments[0], arguments[1]).dispatchEvent(clickEvent);", x, y);
    }

    public void specialJSClick(WebElementFacade elementFacade) {
        JSClickWithOffset(elementFacade, 1, 1);
    }

    public void waitForLoadCompleted() {
        waitDocumentState("complete");
    }

    public void waitForLoadStarted() {
        try {
            waitDocumentState("interactive");
        } catch (Exception ignore) {
        }
    }

    private void waitDocumentState(String state) {
        if (DevicePool.isIos) {
            ExpectedCondition<Boolean> pageLoadCondition = ExpectedCondition
                -> {
                Object cond = ((JavascriptExecutor) ExpectedCondition)
                    .executeScript("return document.readyState");
                return cond.equals(state);
            };
            WebDriverWait wait = new WebDriverWait(getDriver(), 10);
            wait.until(pageLoadCondition);
        }
    }

    protected void openNewTabSafari() {
        int count = 0;
        final boolean[] fail = {false};
        while (count < 3) {
            doInAppContext(driver -> {
                try {
                    AppiumDriver<MobileElement> mobileDriver = getMobileAppiumDriver();
                    mobileDriver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
                    System.out.println("mobile " + mobileDriver.getContext());
                    MobileElement tabs = mobileDriver.findElementByAccessibilityId("TabsButton");
                    tabs.click();
                    try {
                        MobileElement addTabs = mobileDriver.findElementByAccessibilityId("AddTabButton");
                        addTabs.click();
                    } catch (NoSuchElementException e) {
                        e.printStackTrace();
                        tabs = mobileDriver.findElementByAccessibilityId("TabsButton");
                        System.out.print("Видна кнопка вкладок " + tabs.isDisplayed() + "\n");
                        waitABit(20000);
                        MobileElement addTabs = mobileDriver.findElementByAccessibilityId("AddTabButton");
                        addTabs.click();
                    }
                } catch (NoSuchElementException e) {
                    System.out.println("Appium " + driver.getContext());
                    e.printStackTrace();
                    fail[0] = true;
                }
            });
            if (fail[0]) {
                count++;
                fail[0] = false;
                waitABit(3000);
            } else {
                return;
            }
        }
        Assertions.fail("Не удалось открыть новую вкладку Сафари");
    }

    protected void doInAppContext(NativeContextRunnable contextRunnable) {
        AppiumDriver driver = getAppiumDriver();
        String context = driver.getContext();
        switchToContext(driver, "NATIVE_APP");
//        waitABit(2000);
        contextRunnable.doInAppContext(driver);
        switchToContext(driver, context);
//        waitABit(200);
    }

    private void switchToContext(AppiumDriver driver, String contextName) {
        ArrayList<String> contexts = new ArrayList<>(driver.getContextHandles());
        for (String conext : contexts) {
            if (conext.contains(contextName)) {
                driver.context(conext);
                return;
            }
        }
        throw new IllegalArgumentException(contextName + " отсутсвует в списке доступных контектов");
    }

    protected void waitForSafari(int timeout) {
        if (DevicePool.isIos) {
            waitABit(timeout);
        }
    }

    protected void closeKeyboardIos() {
        doInAppContext(driver -> {
            AppiumDriver<MobileElement> mobileElementDriver = getMobileAppiumDriver();
            MobileElement doneButton = mobileElementDriver.findElementByAccessibilityId("Toolbar").findElementByXPath("//XCUIElementTypeButton[3]");
            doneButton.click();
        });
    }

    protected String getDefaultUrl() {
        return System.getProperty("webdriver.base.url");
    }

    /**
     * Performs swipe inside element
     *
     * @param el  the element to swipe
     * @param dir the direction of swipe
     **/
    public void mobileSwipeElementIOS(MobileElement el, String dir) {
        System.out.println("mobileSwipeElementIOS(): dir: '" + dir + "'"); // always log your actions

        // Animation default time:
        //  - iOS: 200 ms
        // final value depends on your app and could be greater
        final int ANIMATION_TIME = 200; // ms
        final HashMap<String, String> scrollObject = new HashMap<String, String>();

        scrollObject.put("direction", dir.toLowerCase());
        scrollObject.put("element", el.getId());
        try {
            getMobileAppiumDriver().executeScript("mobile:swipe", scrollObject);
            Thread.sleep(ANIMATION_TIME); // always allow swipe action to complete
        } catch (Exception e) {
            System.err.println("mobileSwipeElementIOS(): FAILED\n" + e.getMessage());
            return;
        }
    }
}