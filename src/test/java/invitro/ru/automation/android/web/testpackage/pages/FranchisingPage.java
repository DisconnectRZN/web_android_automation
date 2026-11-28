package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class FranchisingPage extends MobilePage {

//----------------------------------------------------- Локаторы -----------------------------------------------------//

    /**
     * Блок с видеобаннером
     */
    @FindBy(xpath = "//*[contains(@class,'service-home-banner__image')]")
    private WebElementFacade video;

    /**
     * Список достижений под видеобаннером
     */
    @FindBys({@FindBy(xpath = "//div[@class='service-home-about__item']")})
    private List<WebElementFacade> listUnderVideo;

    /**
     * Заголовок с текстом 'INVITRO – один из самых известных и стабильных брендов'
     */
    @FindBy(xpath = "//h2[@class='investors__title']")
    private WebElementFacade headerInvitro;

    /**
     * Текстовый блок под заголовком с текстом 'INVITRO – один из самых известных и стабильных брендов'
     */
    @FindBy(xpath = "//p[@class='investors__after-title']")
    private WebElementFacade afterHeaderInvitro;

    /**
     * Список статистических данных
     */
    @FindBys({@FindBy(xpath = "//span[contains(@class,'service-home__figure')]/..")})
    private List<WebElementFacade> listServiceHome;

    /**
     * Заголовок '5 шагов'
     */
    @FindBy(xpath = "(//*[@class='service-home-column-side'])[1]")
    private WebElementFacade headerRequirements;

    /**
     * Шаги к собственному медицинскому офису
     */
    @FindBys(@FindBy(xpath = "//div[@class='directions show-block  directions--three']/div/div[@class='directions__img-wrap']"))
    private List<WebElementFacade> steps;

    /**
     * 'Требования к инвесторам' для открытия офиса
     */
    @FindBys(@FindBy(xpath = "//div[@class='directions show-block directions--three']/div/div[@class='directions__img-wrap']"))
    private List<WebElementFacade> requirements;

    /**
     * Заголовок 'Требования к инвесторам'
     */
    @FindBy(xpath = "//*[contains(@class,'service-home-row')][3]/div/h2")
    private WebElementFacade requirementsHeader;

    /**
     * Заголовок 'Схемы сотрудничества'
     */
    @FindBy(xpath = "//*[contains(@class,'service-home-row')][4]/div/h2")
    private WebElementFacade schemeHeader;

    /**
     * Список схем сотрудничества
     */
    @FindBys({@FindBy(xpath = "//*[@class='tab-content tab__content--open']/ul[@class='icon-list']/li")})
    private List<WebElementFacade> schemeList;

    /**
     * Заголовок карты
     */
    @FindBy(xpath = "//h2[@class='investors__map-block-title']")
    private WebElementFacade mapHeader;

    /**
     * Текст описания карты
     */
    @FindBy(xpath = "//p[@class='investors__map-block-text']")
    private WebElementFacade mapSubHeader;

    /**
     * Карта офисов
     */
    @FindBy(xpath = "//div[@id='mapFilter']")
    private WebElementFacade map;

//---------------------------------------------- Исполняемый код -----------------------------------------------------//

    /**
     * Проверка отображения видео
     */
    public void checkVideo() {
        scrollTo(video);
        assertElementIsDisplayed(video,
                "Блок видео не отображается");
    }

    /**
     * Проверяет отображение баннера
     */
    public void checkBanner() {
        for (WebElementFacade element : listUnderVideo) {
            scrollTo(element);
            checkImageBlock(element.find(By.xpath(".//img")),
                    "Изображение иконки");
            checkTextBlock(element.find(By.xpath(".//div")),
                    "Текст достижения");
        }
    }

    /**
     * Проверяет отображение блока 'INVITRO – один из самых известных брендов'
     */
    public void checkHeaderInvitro() {
        scrollTo(headerInvitro);
        assertElementIsDisplayed(headerInvitro,
                "Заголовок блока 'INVITRO – один из самых известных брендов' не отображается");
        Assertions.assertThat(normalize(headerInvitro.getText()))
                .as("Заголовок не соответствует ожидаемому")
                .isEqualTo(
                        "INVITRO – один из самых известных и стабильных брендов на рынке медицинских услуг России");
        checkTextBlock(afterHeaderInvitro,
                "Блок с текстом про Инвитро");
        for (WebElementFacade element : listServiceHome) {
            scrollTo(element);
            checkTextBlock(element.find(By.xpath(".//span[@class='service-home__figure']")),
                    "Текст со статистикой");
            checkTextBlock(element.find(By.xpath(".//span[@class='service-home__title']")),
                    "Заголовок статистических данных");
        }
    }

    /**
     * Проверяет отображение блока '5 шагов к собственному медицинскому офису'
     */
    public void checkSteps() {
        scrollTo(headerRequirements);
        checkTextBlock(headerRequirements,
                "Заголовок блока '5 шагов'");
        Assertions.assertThat(steps.size())
                .as("Количество шагов должно быть равно 5")
                .isEqualTo(5);

        for (WebElementFacade element : steps) {
            scrollTo(element);
            checkImageBlock(element.find(By.xpath(".//div/img")),
                    "Иконка шага");
            checkTextBlock(element.find(By.xpath(".//div/span")),
                    "Заголовок шага");
            assertElementIsDisplayed(element.find(By.xpath(".//div/p")),
                    "Текст шага");
        }
    }

    /**
     * Проверяет отображение блока 'Требования к инвесторам'
     */
    public void checkRequirements() {
        scrollTo(requirementsHeader);
        checkTextBlock(requirementsHeader,
                "Заголовок блока 'Требования к инвесторам'");
        Assertions.assertThat(normalize(requirementsHeader.getText()))
                .as("Заголовок не тот, что ожидался")
                .isEqualTo("Требования к инвесторам");
        for (WebElementFacade element : requirements) {
            scrollTo(element);
            checkImageBlock(element.find(By.xpath(".//div/img")),
                    "Иконка требования");
            assertElementIsDisplayed(element.find(By.xpath(".//div/div")),
                    "Описание требования");
        }
    }

    /**
     * Проверяет отображение блока 'Выберите удобную схему сотрудничества'
     */
    public void checkScheme() {
        scrollTo(schemeHeader);
        checkTextBlock(schemeHeader,
                "Заголовок 'Схемы сотрудничества'");
        for (WebElementFacade element : schemeList) {
            scrollTo(element);
            assertElementIsDisplayed(element.findBy(By.xpath(".//img")),
                    "Иконка требования не отображается");
            assertIsImageOpened((WebElementFacade) element.findBy(By.xpath(".//img")),
                    "Иконка требования не открывается");
            checkTextBlock(element.findBy(By.xpath(".//div")),
                    "Текст требования");
        }
    }

    /**
     * Проверить отображение блока 'Мы уже открыли более 1000 медицинских офисов'
     */
    public void checkMap() {
        scrollTo(mapHeader);
        checkTextBlock(mapHeader,
                "Заголовок блока 'Мы уже открыли более 1500 медицинских офисов'");
        checkTextBlock(mapSubHeader,
                "Текст подзаголовка карты");
        assertElementIsDisplayed(map,
                "Карта офисов в блоке 'Мы уже открыли более 1000 медицинских офисов' не отображается");
    }
}