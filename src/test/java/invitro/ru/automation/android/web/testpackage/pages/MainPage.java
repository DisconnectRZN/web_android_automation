package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.core.DevicePool;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import javax.swing.*;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MainPage extends MobilePage {

    public static final int IMPLICITLY_WAIT_TIMEOUT = 30;

    public static final int PAGE_LOAD_TIMEOUT = 60;

    public static final int SCRIPT_TIMEOUT = 30;

    /**
     * Кнопка 'Вход в кабинет пациента'
     */
    @FindBy(xpath = "//div[contains(@class, 'lk')]//div[contains(@class,'container')]")
    private WebElementFacade enterLink;

    /**
     * Логотип Инвитро
     */
    @FindBy(xpath = "//div[@class='invitro_header-middle']//img[@class='header-logo']")
    private WebElementFacade invitroLogo;

    /**
     * Блок номера телефонов
     */
    @FindBys({@FindBy(xpath = "//div[@class='invitro_header-top_phone']//a[contains(@class,'phone__link')]")})
    private List<WebElementFacade> headerPhoneBlock;

    /**
     * Кнопка открытия бургер меню
     */
    @FindBy(xpath = "//button[contains(@class,'header-menu__btn ripple')]")
    private WebElementFacade openBurgerMenuBtn;

    /**
     * Кнопка закрытия бургер меню
     */
    @FindBy(xpath = "//div[@class='header-menu__btn-inner_close']/../..")
    private WebElementFacade closeBurgerMenuBtn;

    /**
     * Кнопка получить результаты анализов
     */
    @FindBy(xpath = "//div[contains(@class,'results')]//div[contains(@class,'container')]")
    private WebElementFacade getTheTestResults;

    /**
     * Главный баннер-слайдер
     */
    @FindBy(xpath = "//div[@class='banner_slider banner_slider-big slick-initialized slick-slider']")
    private WebElementFacade slider;

    /**
     * Активная новость
     */
    private final By activeNews = By.xpath("//div[contains(@class,'main-news')]//div[contains(@class,'slick-active')]");

    /**
     * Иконки социальных сетей
     */
    @FindBys({@FindBy(xpath = "//a[contains(@class, 'ft-social__link ft-social__link--')]")})
    private List<WebElementFacade> iconsSocialNetworkFooter;

    /**
     * Группа компаний ИНВИТРО
     */
    @FindBys({@FindBy(xpath = "//a[@class='ft-partners__link' and not(ancestor::div[contains(@class,'slick-cloned')])]/img")})
    private List<WebElementFacade> groupOfCompaniesBlock;

    /**
     * Лицензия компании
     */
    @FindBy(xpath = "//div[@class='ft-bottom']")
    private WebElementFacade licenseBlock;

    /**
     * Текст 'Принимаем к оплате'
     */
    @FindBy(xpath = "//div[@class='invitro_footer-payments_container']/span")
    private WebElementFacade worldIcons;

    /**
     * Иконка 18+
     */
    @FindBy(xpath = "//div[@class='invitro_footer__age']")
    private WebElementFacade ageIcon;

    /**
     * Блок 'Медицинские услуги в Москве'
     */
    @FindBy(xpath = "//div[@class='main-medical-services']")
    private WebElementFacade medicalServicesBlock;

    /**
     * Заголовок 'Медицинские услуги в Москве'
     */
    @FindBy(xpath = "//h2[@class='main-medical-services__title']")
    private WebElementFacade medicalServicesTitle;

    /**
     * Пункты 'Медицинские услуги в Москве'
     */
    @FindBys({@FindBy(xpath = "//li[@class='main-medical-services__list-item']")})
    private List<WebElementFacade> medicalServicesItems;

    /**
     * Кнопка 'Смотреть все услуги' в блоке 'Медицинские услуги в Москве'
     */
    @FindBy(xpath = "//div[@class='main-medical-services']//a[contains(@class, 'inline')]")
    private WebElementFacade showAlLServicesBtn;

    /**
     * Кнопка прокрутки баннеров вправо
     */
    @FindBy(xpath = "//button[@aria-label='Next']")
    private WebElementFacade buttonNext;

    /**
     * Текст 'Имеются противопоказания'
     */
    @FindBy(xpath = "//div[@class='banner_contraindications contraindications']")
    private WebElementFacade contraindications;

    /**
     * Блок 'Вопрос дня'
     */
    @FindBy(xpath = "//div[@id='blockDigitDay']")
    private WebElementFacade questionOfTheDayBlock;

    /**
     * Активный блок 'Дарите здоровье'
     */
    private final By specialProjectsLocator = By.xpath("//div[contains(@class,'special_projects-slider_item-wrapper slick-slide slick-current')]");

    /**
     * Все пункты 'Спец проекты'
     */
    @FindBys({@FindBy(xpath = "//div[@class='special_projects']//li")})
    private List<WebElementFacade> specialProjectsSlickDots;

    /**
     * Активный пункт 'Спец Проекты'
     */
    private final By specialProjectsActiveSlickDotLocator = By.xpath("//li[@class='slick-active']");

    /**
     * Блок 'Спец проекты'
     */
    @FindBy(xpath = "//div[contains(@class,'special_projects-slider slick-initialized')]")
    private WebElementFacade specialProjectsBlock;

    /**
     * Локатор иконок
     */
    private final By icon = By.xpath(".//img");

    /**
     * Локатор активных баннеров
     */
    private final By activeBannersLocator = By.xpath("//a[contains(@class,'banner_slider-item slick-slide')]");

    /**
     * Локатор отображаемых новостей
     */
    private final By activeNewsLocator = By.xpath("//div[@class='ds-slider__block main-news']//div[contains(@class,'slick-active')]");

    /**
     * Заголовок 'Почему мы'
     */
    @FindBy(xpath = "//h2[@class='why-we_title']")
    private WebElementFacade whyWeTitle;

    /**
     * Пункты 'Почему мы'
     */
    @FindBys({@FindBy(xpath = "//div[@class='why-we_item']")})
    private List<WebElementFacade> whyWeItems;

    /**
     * Список статей о компании
     */
    @FindBys({@FindBy(xpath = "//div[@class='main-about__tabs-mobile']/a")})
    private List<WebElementFacade> aboutCompanyActiveSlickDots;

    /**
     * Блок 'О Компании'
     */
    @FindBy(xpath = "//div[@class='main-about']")
    private WebElementFacade aboutCompanyNewBlock;

    /**
     * Локатор списка выбора популярных анализов/комплексов
     */
    private final By popularSectionsLocator = By.xpath("//label[contains(@for,'listAnalizesType')]");

    /**
     * Локатор списка популярных анализов/комплексов
     */
    private final By popularAnalysesLocator = By.xpath("//div[contains(@class,'active')]//div[contains(@class,'slick-active')]");

    /**
     * Локатор номера анализа/комплекса
     */
    private final By numberLocator = By.xpath(".//span[contains(@class, 'article')]");

    /**
     * Локатор заголовка анализа/комплекса
     */
    private final By titleLocator = By.xpath(".//*[contains(@class, 'ds-slider__slide-name')]");

    /**
     * Локатор цены анализа/комплекса
     */
    private final By priceLocator = By.xpath(".//*[contains(@class, 'price')]");

    /**
     * Локатор кнопки добавления анализа/комплекса в корзину
     */
    private final By addButtonLocator = By.xpath(".//div[contains(@class, 'ds_b_2x ds_b_inline')]");

    /**
     * Быстрые ссылки
     */
    @FindBy(xpath = "//div[@class='fast-links-colorful__content']")
    private WebElementFacade fastLinksCompanyBlock;

    /**
     * Направления компании
     */
    @FindBys({@FindBy(xpath = "//div[@class='fast-links-colorful__content']//a[contains(@class,'colorful__item ds')]")})
    private List<WebElementFacade> directionsCompany;

    /**
     * Блок 'Здоровый кэшбэк'
     */
    @FindBy(xpath = "//div[@class='main-loyalty-program__inner']")
    private WebElementFacade healthyCashbackBlock;

    /**
     * Локаторы баннеров
     */
    private final By bannersLocator = By.xpath("//a[contains(@class,'banner_slider-item slick-slide') and not (contains(@class, 'slick-cloned'))]");

    /**
     * Открывает главную страницу и подтверждает выбор города
     */
    public void openMainPage() {
        List<Cookie> cookies = new ArrayList<>();
        cookies.add( new Cookie("subscr", "accepted"));
        cookies.add( new Cookie("WARNINGS[cookie]", "cookie"));
        cookies.add( new Cookie("IS_USER_INSTALL", "1"));
        cookies.add( new Cookie("INVITRO_MONITORING_WIDGET", "false"));
        openMainPageUsingCookie(cookies);
    }

    /**
     * Открывает главную страницу и не подтверждает выбор города
     */
    public void openMainPageCity() {
        List<Cookie> cookies = new ArrayList<>();
        cookies.add( new Cookie("subscr", "accepted"));
        cookies.add( new Cookie("WARNINGS[cookie]", "cookie"));
        cookies.add( new Cookie("INVITRO_MONITORING_WIDGET", "false"));
        openMainPageUsingCookie(cookies);
    }
    /**
     * Открывает главную страницу и применяет куки
     *
     * @param cookies Куки, которые необходимо добавить к сайту
     */
    public void openMainPageUsingCookie(List<Cookie> cookies) {
        int count = 0;
        while (count < 10) {
            try {
                open();
                if (DevicePool.isIos) {
                    waitABit(2000);
                    withTimeoutOf(Duration.ofSeconds(60)).waitFor(readyStateIsComplete());
                }
                WebDriver driver = getDriver();
                cookies.forEach(driver.manage()::addCookie);

                driver.manage().timeouts().implicitlyWait(IMPLICITLY_WAIT_TIMEOUT, TimeUnit.SECONDS);
                driver.manage().timeouts().pageLoadTimeout(PAGE_LOAD_TIMEOUT, TimeUnit.SECONDS);
                driver.manage().timeouts().setScriptTimeout(SCRIPT_TIMEOUT, TimeUnit.SECONDS);

                setDriver(driver);
                getDriver().get(getDefaultUrl());
                if (DevicePool.isIos) {
                    waitABit(2000);
                    withTimeoutOf(Duration.ofSeconds(60)).waitFor(readyStateIsComplete());
                    getDriver().navigate().refresh();
                    waitABit(2000);
                    withTimeoutOf(Duration.ofSeconds(60)).waitFor(readyStateIsComplete());
                }
                break;
            } catch (WebDriverException e) {
                getDriver().quit();
                e.printStackTrace();
                count++;
                if (count == 10) {
                    throw e;
                }
            }
        }
//        System.out.println("Установленные " + getDriver().manage().getCookies());
        closeNotification();
    }

    /**
     * Открывает главную страницу и подтверждает выбор города не трогая виджет мониторинга
     */
    public void openMainPageDontCloseWidgetCovid() {
        List<Cookie> cookies = new ArrayList<>();
        cookies.add( new Cookie("subscr", "accepted"));
        cookies.add( new Cookie("IS_USER_INSTALL", "1"));
        openMainPageUsingCookie(cookies);
    }

    /**
     * Проверка кнопки входа в ЛК
     */
    public void checkHeaderEnterInLK() {
        assertElementIsDisplayed(enterLink,
            "Проверить кнопку входа в ЛК");
    }

    /**
     * Проверка изображения логотипа
     */
    public void visibleInvitroLogo() {
        scrollTo(invitroLogo);
        assertIsImageOpened(invitroLogo,
            "Изображение логотипа не открывается");
        assertElementIsDisplayed(invitroLogo,
            "Изображение логотипа не отображается");
    }

    /**
     * Проверить блок с номерами телефонов в шапке сайта
     */
    public void checkHeaderPhoneBlock() {
        scrollTo(headerPhoneBlock.get(0));
        clickOn(headerPhoneBlock.get(0).find(By.xpath(".//following-sibling::*[contains(@id,'phone_svg')]")));
        for (WebElementFacade number : headerPhoneBlock) {
            assertElementIsDisplayed(number,
                "Телефон в шапке сайта не отображается");
            assertTextIsNotBlank(number,
                "Текст телефона пустой");
        }
    }

    /**
     * Кликнуть 'Открыть бургер меню'
     */
    public void clickOpenMainMenu() {
        clickOn(openBurgerMenuBtn);
    }

    /**
     * Кликнуть 'Закрыть бургер меню
     */
    public void clickCloseBurgerMenu() {
        swipeUpToElement(closeBurgerMenuBtn);
        waitLoading(closeBurgerMenuBtn, 10);
        actionClick(closeBurgerMenuBtn);
    }

    /**
     * Проверить кнопку 'Результаты'
     */
    public void checkGetTheTestResults() {
        scrollTo(getTheTestResults);
        assertElementIsDisplayed(getTheTestResults, "Кнопка 'Результаты' не отображается");
        assertTextIsNotBlank(getTheTestResults, "Текст кнопки 'Результаты' пустой");
    }

    /**
     * Проверяет слайдер с баннерами
     */
    public void checkSlider() {
        scrollTo(slider);
        assertElementIsDisplayed(slider, "Слайдер с баннерами не отображается");
    }

    /**
     * Проверяет иконки соцсетей
     */
    public void visibleIconFBinFooter() {
        Assertions.assertThat(iconsSocialNetworkFooter.size())
            .as("Иконок соцсетей должно быть 5")
            .isEqualTo(5);
        for (WebElementFacade icon :
            iconsSocialNetworkFooter) {
            assertElementIsDisplayed(icon, "Изображение иконки соцсети не отображается");
//            assertIsImageOpened(icon, "Изображение иконки соцсети не открывается");
        }
    }

    /**
     * Проверяет блок 'Группа компаний'
     */
    public void checkGroupOfCompaniesBlock() {
        Assertions.assertThat(groupOfCompaniesBlock.size())
            .as("Количество компаний должно быть больше 0")
            .isPositive();
        for (WebElementFacade company :
            groupOfCompaniesBlock) {
            scrollTo(company);
            assertIsImageOpened(company, "Изображение логотипа компании не отображается");
        }
    }

    /**
     * Проверяет блок лицензий в футере сайта
     */
    public void checkLicenseBlock() {
        scrollTo(licenseBlock);
        assertElementIsDisplayed(licenseBlock, "Блок лицензий не отображается");
        assertTextIsNotBlank(licenseBlock, "Блок лицензий не содержит текста");
    }

    /**
     * Проверяет блок со способами оплаты
     */
    public void visibleWorldIcon() {
        scrollTo(worldIcons);
        assertElementIsDisplayed(worldIcons, "Текст 'Принимаем к оплате' не отображается");
        Assertions.assertThat(normalize(worldIcons.getText()))
            .as("Текст не тот, что ожидался")
            .isEqualTo("Принимаем к оплате");
        List<WebElementFacade> images = worldIcons.thenFindAll(By.xpath("..//img"));
        for (WebElementFacade image : images) {
            assertElementIsDisplayed(image, "Изображение способа оплаты не отображается");
            assertIsImageOpened(image, "Изображение способа оплаты не открывается");
        }
    }

    /**
     * Проверяет ограничение по возрасту
     */
    public void visibleAgeIcon() {
        scrollTo(ageIcon);
        assertElementIsDisplayed(ageIcon, "Ограничение по возрасту не отображается");
        Assertions.assertThat(normalize(ageIcon.getText()))
            .as("Ограничение по возрасту не правильное")
            .isEqualTo("18+");
    }

    /**
     * Кликает по раскрытию пункта меню
     * @param element Элемент на странице
     */
    public void clickOnOpenAreaOfSideMenuElement(WebElementFacade element) {
        scrollTo(element);
        Actions actions = new Actions(getDriver());
        actions.moveToElement(element, (int) (element.getSize().width * 0.45), 0).click().perform();
    }

    /**
     * Проверка блока 'Медицинские услуги в Москве'
     */
    public void checkMedicalServicesBlock() {
        scrollTo(medicalServicesBlock);
        assertElementIsDisplayed(medicalServicesBlock, "Блок 'Медицинские услуги в Москве' не отображается");
        checkTextBlock(medicalServicesTitle, "Заголовок 'Медицинские услуги в Москве'");

        for (WebElementFacade medicalServicesItem :
            medicalServicesItems) {
            checkTextBlock(medicalServicesItem, "Мед услуга");
            final WebElementFacade icon = medicalServicesItem.find(this.icon);
            assertElementIsDisplayed(icon, "Изображение не отображается");
            assertIsImageOpened(icon, "Изображение не открывается");
        }
        checkTextBlock(showAlLServicesBtn, "Кнопка 'Смотреть все услуги'");
    }

    /**
     * Проверяет баннеры в слайдере
     */
    public void checkSlidersBanner() {
        List<String> bannerUrls = new ArrayList<>();
        List<WebElementFacade> activeBanners = findAll(activeBannersLocator);
        while (buttonNext.isVisible()) {
            for (int i = 0; i < activeBanners.size() - 1; i++) {
                final WebElementFacade activeBanner = activeBanners.get(i);
                bannerUrls.add(checkBanner(activeBanner));
            }
            activeBanners = findAll(activeBannersLocator);
        }
        for (final WebElementFacade activeBanner : activeBanners) {
            bannerUrls.add(checkBanner(activeBanner));
        }
        for (String bannerUrl :
            bannerUrls) {
            assertIsImageOpened(bannerUrl, "Изображение баннера не открывается");
        }
    }

    /**
     * Проверяет отображение баннера
     * @param activeBanner баннер
     * @return url изображения
     */
    private String checkBanner(WebElementFacade activeBanner) {
        return activeBanner.find(icon).getAttribute("src");
    }

    /**
     * Проверяет текст 'Имеются противопоказания...'
     */
    public void checkContraindicationsBlock() {
        checkTextBlock(contraindications, "Текст 'Имеются противопоказания'");
    }

    /**
     * Проверяет блок 'Вопрос дня'
     */
    public void questionOfTheDay() {
        scrollTo(questionOfTheDayBlock);
        checkTextBlock(questionOfTheDayBlock, "Блок 'Вопрос дня'");
    }

    /**
     * Проверяет блок Спец проекты
     */
    public void checkBlockSpecialProjects() {
        scrollTo(specialProjectsBlock);
        assertElementIsDisplayed(specialProjectsBlock, "Блок 'Спец проекты' не отображается");
        checkBlockWithSlickDots(
            specialProjectsActiveSlickDotLocator, specialProjectsSlickDots, specialProjectsLocator);
    }

    /**
     * Проверяет отображение новостей
     */
    public void checkBlockNews() {
        scrollTo(find(activeNews));
        List<WebElementFacade> activeNews = findAll(activeNewsLocator);
        for (WebElementFacade activeNew : activeNews) {
            checkTextBlock(activeNew, "Новость");
        }
    }

    /**
     * Проверяет блок 'Почему мы'
     */
    public void checkBlockWhyWe() {
        scrollTo(whyWeTitle);
        checkTextBlock(whyWeTitle, "Текст заголовка 'Почему Инвитро'");

        for (WebElementFacade whyWe :
            whyWeItems) {
            checkTextBlock(whyWe, "Элемент 'Почему мы'");

            final WebElementFacade imageWhyWe = whyWe.find(icon);
            assertIsImageOpened(imageWhyWe, "Изображение 'Почему мы' не открывается");
            assertElementIsDisplayed(imageWhyWe, "Изображение 'Почему мы' не отображается");
        }
    }

    /**
     * Проверяет блок 'О компании'
     */
    public void checkNewBlockAboutCompany() {
        scrollTo(aboutCompanyNewBlock);
        assertElementIsDisplayed(aboutCompanyNewBlock, "Блок 'О компании' не отображается");
        for (WebElementFacade dot :
            aboutCompanyActiveSlickDots) {
            checkTextBlock(dot, "Кнопка 'О компании'");
        }
    }

    /**
     * Проверяет блок с перекликиванием
     * @param activeSlickDotLocator Локатор активного выделения
     * @param activeSlickDots Все точки для кликов
     * @param activeArticleLocator Локатор активной статьи
     */
    private void checkBlockWithSlickDots(By activeSlickDotLocator,
                                         List<WebElementFacade> activeSlickDots, By activeArticleLocator) {
        assertElementIsDisplayed(find(activeSlickDotLocator), String.format("Активный пункт '%s' не отображается", "Спец проекты"));
        for (WebElementFacade specialProjectsSlickDot :
            activeSlickDots) {
            checkTextBlock(specialProjectsSlickDot, "Пункт");
            clickOn(specialProjectsSlickDot);
            waitABit(1000);

            Assertions.assertThat(find(activeSlickDotLocator).getText())
                .as("Выбранный пункт не тот, что выделен")
                .isEqualTo(specialProjectsSlickDot.getText());

            checkTextBlock(find(activeArticleLocator), String.format("%s", "Спец проекты"));
        }
    }

    /**
     * Выбрать популярный раздел
     * @param name название раздела
     */
    public void chooseSectionPopular(String name) {
        final List<WebElementFacade> popularSections = findAll(popularSectionsLocator);
        for (WebElementFacade section :
            popularSections) {
            if (normalize(section.getText()).toLowerCase().equals(name.toLowerCase())) {
                section.click();
                return;
            }
        }
        Assertions.fail(String.format("Раздел %s не найден", name));
    }

    /**
     * Проверить популярные анализы (новый дизайн
     */
    public void checkPopularAnalyzes() {
        final WebElementFacade popularAnalyses = find(popularAnalysesLocator);
        checkTextBlock(popularAnalyses.find(numberLocator), "Номер");
        checkTextBlock(popularAnalyses.find(titleLocator), "Название");
        checkTextBlock(popularAnalyses.find(priceLocator), "Цена");
        checkTextBlock(popularAnalyses.find(addButtonLocator), "Кнопка 'Добавить в корзину'");
    }

    /**
     * Проверка на доступность блока направления компании (новый интерфейс)
     */
    public void checkFastLinksCompanyBlock() {
        scrollTo(fastLinksCompanyBlock);
        assertElementIsDisplayed(fastLinksCompanyBlock,
            "Блок 'Направления компании' не отображается");
    }

    /**
     * Проверка иконок с текстов в блкое 'Направления компании'
     */
    public void checkDirectionsCompanyBlockIcons() {
        for (WebElementFacade direction : directionsCompany) {
            checkTextBlock(direction, "Текст под одной из иконок");
        }
    }

    /**
     * Проверка на доступность блоков 'Коротко о компании'
     */
    public void checkHealthyCashbackBlock() {
        checkTextBlock(healthyCashbackBlock, "Текст 'Здоровый кэшбэк'");

        final WebElementFacade image = healthyCashbackBlock.find(icon);
        assertElementIsDisplayed(image,
            "Картинка 'Здоровый кэшбэк' не отображается");
        assertIsImageOpened(image,
            "Картинка 'Здоровый кэшбэк' не открывается");
    }

    /**
     * Останавливаем автоматическую прокрутку слайдера
     */
    public void stopSliderBanners() {
        ((JavascriptExecutor) getDriver()).executeScript("$('.banner_slider-big').slick('slickPause');");
    }

    public void clickCurrentBanner() {
        List<WebElementFacade> banners = findAll(bannersLocator);
        stopAndSlideBanners(0);
        for (int i = 0; i < banners.size(); i++) {
            stopAndSlideBanners(i);
            final WebElementFacade banner = banners.get(i);
            final String currentUrl = banner.getAttribute("href");
            scrollTo(banner);
            clickOn(banner);
            waitForLoadStarted();
            waitForLoadCompleted();
            withTimeoutOf(10, ChronoUnit.SECONDS)
                    .waitForCondition()
                    .withMessage("Клик не отработал")
                    .until(driver -> getDriver().getCurrentUrl().contains(currentUrl));
            returnToPreviousPage();
            withTimeoutOf(10, ChronoUnit.SECONDS)
                    .waitForCondition()
                    .until(driver -> findAll(bannersLocator).size() > 0);
            banners = findAll(bannersLocator);
        }
    }

    public void stopAndSlideBanners(int i) {
        stopSliderBanners();
        int counter = 0;
        List<WebElementFacade> banners = findAll(bannersLocator);
        while (!banners.get(i).isDisplayed()) {
            if (counter > 50) {
                Assertions.fail("Баннеры прокликались 50 раз, но не найден первый");
            }
            final WebElementFacade activeBanner = find(By.xpath("//a[contains(@class,'slick-current slick-active')]"));
            Point activeBannerLocation = activeBanner.getLocation();
            if(DevicePool.isAndroid) {
                final PointOption startPoint = PointOption.point(500,
                        activeBannerLocation.y + 450);
                final PointOption finalPoint = PointOption.point(10,
                        activeBannerLocation.y + 450);
                swipe(startPoint, finalPoint);
            }
            if (DevicePool.isIos) {
                Point activeBannerTitleLocation = activeBanner.find(By.xpath(".//div[contains(@class, 'desc')]")).getLocation();
                AppiumDriver appiumDriver = getAppiumDriver();
                new TouchAction(appiumDriver)
                        .longPress(PointOption.point(200, 145))
//                        .moveTo(PointOption.point(10, activeBannerTitleLocation.y + 450))
                        .release().perform();
//                swipe(PointOption.point(activeBannerTitleLocation.x, activeBannerTitleLocation.y + 450),
//                        PointOption.point(10, activeBannerTitleLocation.y + 450));
            }
            counter++;
        }
    }

    public void clickHeader(){
        invitroLogo.click();
    }
}
