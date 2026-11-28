package invitro.ru.automation.android.web.testpackage.pages;

import invitro.ru.automation.android.web.testpackage.data.Checkable;
import invitro.ru.automation.android.web.testpackage.data.Form;
import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class AboutCompanyPage extends MobilePage {

    private static final String PORTRAIT_OF_THE_AVERAGE_EMPLOYEE =
            "Портрет среднестатического сотрудника:";

//----------------------------------------------- Общие локаторы -----------------------------------------------------//

    private final By imageLocator = By.xpath("./img");

    private final By imgLocator = By.xpath(".//img");

    private final By textLocator = By.xpath(".//p");

    private final By txtLocator = By.xpath("./p");

    private final By divLocator = By.xpath("./div");

    private final By headerLocator = By.xpath(".//h2");

    private final By titleLocator = By.xpath("./h2");

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Блок с описанием компании под баннером
     */
    @FindBy(xpath = "//div[contains(@class, 'service-home-about')]")
    private WebElementFacade aboutInvitroBlock;

    /**
     * Баннер блока 'О компании'
     */
    @FindBy(xpath = "//img[contains(@class, 'service-home-banner__image')]")
    WebElementFacade infoBlockImage;

    /**
     * Блок с цитатой А.Ю.Островского
     */
    @FindBy(xpath = "//p[contains(@class, 'about-index-blockquote__text')]")
    private WebElementFacade blockquoteText;

    /**
     * Фото А.Ю.Островского
     */
    @FindBy(xpath = "//img[contains(@class,'about-index-blockquote__persone')]")
    private WebElementFacade blockquotePhoto;

    /**
     * Заголовок блока 'Портрет среднестатического сотрудника'
     */
    @FindBy(xpath = "//div[contains(@class, 'about-index-personal__title')]")
    private WebElementFacade portraitEmployeeHeaderBlock;

    /**
     * Текст блока (описание) 'Портрет среднестатического сотрудника'
     */
    @FindBy(xpath = "//div[contains(@class, 'about-index-personal__content')]")
    private WebElementFacade portraitEmployeeTextBlock;

    /**
     * Фотография среднестатического сотрудника
     */
    @FindBy(xpath = "//img[contains(@class, 'about-index-personal__img')]")
    private WebElementFacade portraitEmployeeImage;

    /**
     * Все блоки со слайдерами ('Руководство', 'Пресс-релизы', 'Фото и видео')
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'content__inner')]/div//div[contains(@class,'list-wrap')]/..")})
    private List<WebElementFacade> aboutCompanyBlocks;

    /**
     * Локатор кнопки блока
     */
    private final By blockButton = By.xpath(".//a[@class='btn btn--empty']");

    /**
     * Локатор кнопки вправо
     */
    private final By blockRightButton = By.xpath(".//div[contains(@class, 'btn--next')]");

    /**
     * Локатор кнопки влево
     */
    private final By blockLeftButton = By.xpath(".//div[contains(@class, 'btn--prev')]");

    /**
     * Локатор видимых фото блока
     */
    private final By blockActivePhotos = By.xpath(".//div[contains(@class,'slick-slide')]//img");

    /**
     * Локатор всех пресс-релизов
     */
    private final By pressReleases = By.xpath(".//div[contains(@class, 'item--news')]");

    /**
     * Блок 'Что мы делаем?'
     */
    @FindBy(xpath = "//div[contains(@class, 'column--base what-dwd')]/..")
    private WebElementFacade whatWeDoBlock;

    /**
     * Текст блока 'Что мы делаем?'
     */
    @FindBy(xpath = "//div[contains(@class, 'column--base what-dwd')]")
    private WebElementFacade whatWeDoTextBlock;

    /**
     * Блоки текста на странице 'История'
     */
    @FindBys({@FindBy(xpath = "//div[@class='history-block__container-right']/ancestor::*[1]//p")})
    private List<WebElementFacade> historyBlocks;

    /**
     * Изображения на странице 'История компании'
     */
    @FindBys({@FindBy(xpath = "//div[@class='history-block__content-item-left']//img")})
    private List<WebElementFacade> historyImages;

    /**
     * Все блоки истории
     */
    @FindBys({@FindBy(xpath = "//div[@class='history-block']/div")})
    private List<WebElementFacade> allHistoryBlocks;

    /**
     * Локатор левого блока истории
     */
    private final By historyLeftContent =
            By.xpath(("./div[@class='history-block__container-left']/div[@class='history-block__content']"));

    /**
     * Локатор правого блока истории
     */
    private final By historyRightContent =
            By.xpath(("./div[@class='history-block__container-right']/div[@class='history-block__content']"));

    /**
     * Блоки руководителей на странице 'Руководство'
     */
    @FindBy(xpath = "//div[contains(@class, 'manager-list__item')]/div[contains(@class, 'manager-list__wrap')]")
    private List<WebElementFacade> leadershipPageBlock;

    /**
     * Локатор имени в блоке руководителя
     */
    private final By leadershipName = By.xpath(".//div[contains(@class, 'name')]");

    /**
     * Локатор должности в блоке руководителя
     */
    private final By leadershipPosition = By.xpath(".//div[contains(@class, 'position')]");

    /**
     * Локатор описания в блоке руководителя
     */
    private final By leadershipDescription = By.xpath(".//div[contains(@class, 'text')]");

    /**
     * Блок страницы 'Спикеры'
     */
    @FindBy(xpath = "//div[contains(@class, 'speaker-list__inner')]")
    private WebElementFacade speakersPage;

    /**
     * Локатор имени спикера
     */
    private final By speakersNames = By.xpath("./div[contains(@class, 'header')]");

    /**
     * Локатор фото спикера
     */
    private final By speakersTexts = By.xpath(".//div[contains(@class, 'content')]");

    /**
     * Текст описания бренда
     */
    @FindBy(xpath = "//p[contains(@class, 'main')]")
    private WebElementFacade invitroBrandText;

    /**
     * Все компании на странице 'Группа компаний ИНВИТРО'
     */
    @FindBys({@FindBy(xpath = "//div[@class='company-group__item']")})
    private List<WebElementFacade> groupOfCompaniesList;

    /**
     * Локатор текста компании
     */
    private final By groupOfCompaniesText = By.xpath("./p[contains(@class, 'text')]");

    /**
     * Локатор изображения логотипа компании
     */
    private final By groupOfCompaniesImage = By.xpath("./div[contains(@class,'img-wrap')]/img");

    /**
     * Блок 'Качество подтверждено!'
     */
    @FindBy(xpath = "//div[contains(@class, 'service-home-block')]")
    private WebElementFacade qualityBlock;

    /**
     * Локатор баннера блока 'Качество подтверждено!'
     */
    private final By qualityImage = By.xpath(".//div[contains(@class, 'banner')]/img");

    /**
     * Локатор заголовка блока 'Качество подтверждено!'
     */
    private final By qualityHeader = By.xpath(".//div[contains(@class, 'flex')]");

    /**
     * Локатор текста в блоке 'Качество подтверждено!'
     */
    private final By qualityTexts = By.xpath(".//div[contains(@class, 'paragraph')]");

    /**
     * Блок 'Вручении премии Правительства РФ в области качества'
     */
    @FindBy(xpath = "//div[contains(@class, 'article--first')][1]")
    private WebElementFacade governmentPrizesBlock;

    /**
     * Локатор заголовка в блоке 'Вручении премии Правительства РФ в области качества'
     */
    private final By governmentPrizesHeader = By.xpath("./h2");

    /**
     * Локатор текста в блоке 'Вручении премии Правительства РФ в области качества'
     */
    private final By governmentPrizesTexts = By.xpath("./p");

    /**
     * Блок 'Фото и видео'
     */
    @FindBy(xpath = "//div[contains(@class, 'show-block-wrap')]")
    private WebElementFacade photoAndVideoBlock;

    /**
     * Локатор кнопки в блоке 'Фото и видео'
     */
    private final By photoAndVideBoutton = By.xpath(".//a[contains(@class, 'btn')]");

    /**
     * Локатор дата фотографии в блоке 'Фото и видео'
     */
    private final By photoAndVideDatePic = By.xpath(".//div[contains(@class, 'date')]");

    /**
     * Локатор описания фотографии в блоке 'Фото и видео'
     */
    private final By photoAndVideHeaderPic = By.xpath(".//a[contains(@class, 'title')]");

    /**
     * Блок 'Политика в области качества'
     */
    @FindBy(xpath = "//div[contains(@class, 'article--first')][2]")
    private WebElementFacade qualityPoliticBlock;

    /**
     * Блок с флагами
     */
    @FindBy(xpath = "//div[contains(@class, 'about-quality-flags')]")
    private WebElementFacade flagsBlock;

    /**
     * Локатор заголовков флагов
     */
    private final By flagsHeader = By.xpath("./div[contains(@class, 'title')]");

    /**
     * Блок 'ИНВИТРО обеспечивает максимальную точность'
     */
    @FindBy(xpath = "//section[contains(@class, 'about-quality-steps')]")
    private WebElementFacade invitroAccuracyBlock;

    /**
     * Локатор четырех блоков
     */
    private final By invitroAccuracySteps = By.xpath(".//div[contains(@class, 'items')]/div[contains(@class, 'item')]");

    /**
     * Локатор заголовка в блоке
     */
    private final By invitroAccuracyHeader = By.xpath("./div[contains(@class, 'title')]");

    /**
     * Локатор описания в блоке
     */
    private final By invitroAccuracyText = By.xpath("./div[contains(@class, 'text')]");

    /**
     * Блок '6 Сигм'
     */
    @FindBy(xpath = "//section[contains(@class, 'about-quality__block')][1]")
    private WebElementFacade sixSigmsBlock;

    /**
     * Блок 'Оборудование и реагенты'
     */
    @FindBy(xpath = "//section[contains(@class, 'about-quality__block')][2]")
    private WebElementFacade equipmentsAndReagentsBlock;

    /**
     * Блок 'ИНВИТРО развивает партнерские отношения'
     */
    @FindBy(xpath = "//div[contains(@class, 'text-acc')]")
    private WebElementFacade qualityPartnersBlock;

    /**
     * Видео 'Росскачество подтвердило успех компании'
     */
    @FindBy(xpath = "//div[contains(@class, 'video-overlay')]")
    private WebElementFacade qualityVideoBlock;

    /**
     * Блок 'Лаборатория ИНВИТРО'
     */
    @FindBy(xpath = "//h2[contains(@class, 'content-title')]/..")
    private WebElementFacade laboratoryBlock;

    /**
     * Локатор цифры в блоке 'Лаборатория ИНВИТРО'
     */
    private final By laboratoryFigure = By.xpath(".//div[contains(@class, 'figure')]");

    /**
     * Локатор текста в блоке 'Лаборатория ИНВИТРО'
     */
    private final By laboratoryTexts = By.xpath(".//div[contains(@class, 'about-quality-video__content-item-text')]");

    /**
     * Локатор основного текста в блоке 'Лаборатория ИНВИТРО'
     */
    private final By laboratoryDescription = By.xpath(".//div[contains(@class, 'about-quality-video__content-text')]");

    /**
     * Блок 'История успеха'
     */
    @FindBy(xpath = "//section[contains(@class, 'success-history')]")
    private WebElementFacade successHistoryBlock;

    /**
     * Локатор блока с наградами
     */
    private final By successHistoryRewards = By.xpath("./div[contains(@class, 'history__items')]");

    /**
     * Локатор всех блоков с наградами
     */
    private final By successHistoryAllRewards = By.xpath("./div[not(contains(@class,'empty'))]");

    /**
     * Текст на странице
     */
    @FindBy(xpath = "//div[contains(@class, 'content__inner')]/div")
    private WebElementFacade articlePage;

    /**
     * Блок 'ИНВИТРО - крупнейшая в стране частная компания'
     */
    @FindBy(xpath = "//div[contains(@class, 'service-home-block')]")
    private WebElementFacade invitroLargestCompanyBlock;

    /**
     * Блок 'Постоянное развитие персонала'
     */
    @FindBy(xpath = "(//div[contains(@class, 'article')])[1]")
    private WebElementFacade staffDevelopmentBlock;

    /**
     * Блок 'ИНВИТРО - лауреат премий в области HR'
     */
    @FindBy(xpath = "(//div[contains(@class, 'article')])[2]")
    private WebElementFacade awardWinnerBlock;

    /**
     * Локатор текста в блоке 'ИНВИТРО - лауреат премий в области HR'
     */
    private final By awardWinnerTexts = By.xpath(".//li");

    /**
     * Локатор картинок в блоке 'ИНВИТРО - лауреат премий в области HR'
     */
    private final By awardWinnerPic = By.xpath(".//div[contains(@class, 'job-awards')]/img");

    /**
     * Блок с интервью Левашовой Виталиной Владимировной
     */
    @FindBy(xpath = "//div[contains(@class, 'vacancy-index__interview')]")
    private WebElementFacade interviewBlock;

    /**
     * Локатор заголовка в блоке с интервью Левашовой Виталиной Владимировной
     */
    private final By interviewBlockHeader = By.xpath(".//div[contains(@class, 'name')]");

    /**
     * Локатор описания в блоке с интервью Левашовой Виталиной Владимировной
     */
    private final By interviewBlockText = By.xpath(".//div[contains(@class, 'content-left')]");

    /**
     * Локатор должности в блоке с интервью Левашовой Виталиной Владимировной
     */
    private final By interviewBlockAssociate = By.xpath(".//b");

    /**
     * Локатор имени в блоке с интервью Левашовой Виталиной Владимировной
     */
    private final By interviewBlockName = By.xpath(".//span[contains(@class, 'name')]");

    /**
     * Локатор кнопки в блоке с интервью Левашовой Виталиной Владимировной
     */
    private final By interviewBlockButton = By.xpath(".//a");

    /**
     * Блок 'Сотрудник - это наш внутренний клиент'
     */
    @FindBy(xpath = "//div[contains(@class, 'block_levashova')]")
    private WebElementFacade internalClientBlock;

    /**
     * Ответы 'Интервью с Виталиной Левашовой'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'whiteblock')]")})
    private List<WebElementFacade> interviewAnswersBlocks;

    /**
     * Вопросы 'Интервью с Виталиной Левашовой'
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class, 'greenblock')]")})
    private List<WebElementFacade> interviewQuestionsBlocks;

    /**
     * Блок текста 'Обратная связь'
     */
    @FindBy(xpath = "//div[contains(@class, 'mb0')]")
    private WebElementFacade feedbackBlock;

    /**
     * Галочка для включения поля ввода 'Телефон'
     */
    @FindBy(xpath = "//input[contains(@name, 'select_phone')]")
    private WebElementFacade enablePhoneInput;

    /**
     * Галочка для включения поля ввода 'Email'
     */
    @FindBy(xpath = "//input[contains(@name, 'select_mail')]")
    private WebElementFacade enableEmailInput;

    /**
     * Кнопка 'Отправить'
     */
    @FindBy(xpath = "//input[@class='btn-icon btn-icon--fill']")
    private WebElementFacade feedbackSendButton;

    /**
     * Блок с фото Островского Александра Юрьевича
     */
    @FindBy(xpath = "//div[contains(@class, 'magazines__right')]")
    private WebElementFacade directorPhotoBlock;

    /**
     * Блок с текстом на странице 'Журнал «Лабораторная работа»'
     */
    @FindBy(xpath = "//div[contains(@class, 'magazines__left')]")
    private WebElementFacade journalTextBlock;

    /**
     * Локатор заголовка текста
     */
    private final By journalTextTitle = By.xpath("./div[contains(@class, 'title')]");

    /**
     * Локатор заголовка текста
     */
    private final By journalText = By.xpath("./div[contains(@class, 'text')]");

    /**
     * Локатор кнопки 'Читать полностью'
     */
    private final By journalLinkMore = By.xpath(".//span");

    /**
     * Блок с журналами
     */
    @FindBy(xpath = "//div[contains(@class, 'magazines__items')]")
    private WebElementFacade journalCoversBlock;

    /**
     * Блок со всей информацией
     */
    @FindBy(xpath = "//div[contains(@class, 'content__inner')]")
    private WebElementFacade contactsBlock;

    /**
     * Локатор блока информации для юзеров
     */
    private final By contactsForUsers = By.xpath("./div[1]");

    /**
     * Локатор блока информации для сми
     */
    private final By contactsForMedia = By.xpath("./div[2]");

    /**
     * Блоки на странице 'Оборудование'
     */
    @FindBys({@FindBy(xpath = "//div[@class='element_list_equip']")})
    private List<WebElementFacade> allEquipItems;

    /**
     * Локатор заголовка оборудования
     */
    private final By equipHeader = By.xpath("./div[contains(@class, 'caption')]");

    /**
     * Кнопка 'Подробнее' у оборудования
     */
    private final By equipButton = By.xpath("./div[contains(@class, 'button')]/a");

    /**
     * Весь текст страницы 'Путешествие пробирки'
     */
    @FindBy(xpath = "//div[@class='text_block_equip']")
    private WebElementFacade testsTravelingPage;

    /**
     * Локатор текста
     */
    private final By spanLocator = By.xpath(".//span");

    /**
     * Локатор текста (указанных через точку в списке)
     */
    private final By liLocator = By.xpath(".//li");

    /**
     * Локатор подзаголовков страницы
     */
    private final By testTravelSteps = By.xpath(".//div[contains(@class, 'margin_top')]");

    /**
     * Блок страницы 'Лабораторный комплекс ИНВИТРО'
     */
    @FindBy(xpath = "//div[contains(@class, 'lab-complex__invitro')]")
    private WebElementFacade complexPageBlock;

    /**
     * Сайд-бар страницы 'Фото и видео'
     */
    @FindBy(xpath = "//div[contains(@class, 'side-bar__block')]")
    private WebElementFacade sideBarBlock;

    /**
     * Локатор пунктов меню (сайд-бара)
     */
    private final By sideBarItems = By.xpath(".//li[contains(@class, 'side-bar__items')]");

    /**
     * Локатор пунктов подменю (года)
     */
    private final By sideBarSecondItems = By.xpath(".//li[contains(@class, 'side-bar-second__items')]");

    /**
     * Блок страницы 'Фото и видео'
     */
    @FindBy(xpath = "//div[contains(@class, 'content__inner')]")
    private WebElementFacade photoAndVideoPage;


    /**
     * Лист из двух первых блоков в статистике
     */
    @FindBys({
            @FindBy(xpath = "//div[contains(@class, 'about-features')and position()<3]/div[@class='about-features__item']")})
    private List<WebElementFacade> aboutFeaturesItems;

    /**
     * Локатор информации
     */
    private final By aboutFeaturesItemDetail = By.xpath("./div[contains(@class, 'detail')]");

    /**
     * Лист из вторых двух блоков в статистике
     */
    @FindBys({@FindBy(xpath = "//div[@class='about-index__row']/div")})
    private List<WebElementFacade> aboutIndex;

    /**
     * Локатор информации
     */
    private final By aboutIndexDetail = By.xpath("./div[not(contains(@class, 'icon'))]");

    /**
     * Блок с приглашением работать в ИНВИТРО
     */
    @FindBy(xpath = "//div[@class='i-vacancy__banner i-vacancy-banner']")
    private WebElementFacade invitationBlock;

    /**
     * Список вакансий
     */
    @FindBys({@FindBy(xpath = "//a[@class='i-vacancy__item i-vacancy-item']")})
    private List<WebElementFacade> listVacancies;

    /**
     * Локатор заголовка вакансий
     */
    private final By headerVacancyLocator = By.xpath(".//div[@class='i-vacancy-item__header']");

    /**
     * Локатор адреса вакансий
     */
    private final By addressVacancyLocator = By.xpath(".//p[@class='i-vacancy-item__address']");

    /**
     * Адрес вакансии
     */
    @FindBy(xpath = "//p[@class='i-vacancy-box__address']")
    private WebElementFacade addressVacancyDetail;

    /**
     * Время предлагаемой работы
     */
    @FindBy(xpath = "//p[@class='i-vacancy-box__time']")
    private WebElementFacade timeVacancy;

    /**
     * Детали вакансии
     */
    @FindBy(xpath = "//div[contains(@class,'i-vacancy__content--detail')]")
    private WebElementFacade detailVacancy;

    /**
     * Карта с вакансией
     */
    @FindBy(xpath = "//div[@id='vacancyMap']")
    private WebElementFacade mapVacancy;

    /**
     * Блок с предложением отправить резюме
     */
    @FindBy(xpath = "//div[@class='i-vacancy-banner-bottom']")
    private WebElementFacade sendCVBlock;

    /**
     * Кнопка открытия формы отправки вакансии
     */
    @FindBy(xpath = "//div[@class='i-vacancy-banner-bottom']/a")
    private WebElementFacade sendReqBtn;

    /**
     * Поле загрузки файла
     */
    @FindBy(xpath = "//label[@for='file1']")
    private WebElementFacade inputFileCV;

    /**
     * Чекбокс согласия на ОПД
     */
    @FindBy(xpath = "//label[@for='request-box_number_1']")
    private WebElementFacade checkboxPPD;

    /**
     * Кнопка отправки резюме
     */
    @FindBy(xpath = "//input[@value='send']/..")
    private WebElementFacade sendButton;

    /**
     * Заголовок формы отправки резюме
     */
    @FindBy(xpath = "//div[contains(@class,'i-vacancy-popup--active')]//div[contains(@class,'block') and not(contains(@class, 'success'))]")
    private WebElementFacade headerForm;

    /**
     * Кнопка закрытия формы отправки резюме
     */
    @FindBy(xpath = "//div[@class='i-vacancy-popup__block']//div[@class='i-vacancy-popup__close']")
    private WebElementFacade closeFormSendReq;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка блока 'О компании'
     */
    public void checkAboutInvitroBlock() {
        scrollTo(aboutInvitroBlock);
        assertElementIsDisplayed(aboutInvitroBlock,
                "Блок о компании не отображается");
        checkTextBlock(aboutInvitroBlock.find(titleLocator),
                "Заголовок страницы 'Об ИНВИТРО'");

        List<WebElementFacade> aboutInvitroTexts = aboutInvitroBlock.thenFindAll(txtLocator);
        Assertions.assertThat(aboutInvitroTexts.size())
                .as("Текст в блоке 'Об ИНВИТРО' отсутствует")
                .isPositive();
        for (WebElementFacade text : aboutInvitroTexts) {
            checkTextBlock(text,
                    "Один из текстов в блоке 'Об ИНВИТРО'");
        }
        checkImageBlock(infoBlockImage,
                "Баннер на странице 'Об ИНВИТРО'");
    }

    /**
     * Проверка блока с фото Александра Юрьевича Островского
     */
    public void checkDirectorBlock() {
        scrollTo(blockquoteText);
        checkTextBlock(blockquoteText,
                "Цитата в блоке с фото А.Ю.Островского");
        checkImageBlock(blockquotePhoto,
                "Фотография А.Ю.Островского");
    }

    /**
     * Проверка блока 'Портрет среднестатического сотрудника'
     */
    public void checkPortraitEmployeeTextBlock() {
        scrollTo(portraitEmployeeHeaderBlock);
        assertElementIsDisplayed(portraitEmployeeHeaderBlock,
                "Заголовок блока 'Портрет среднестатического сотрудника' не отображается");
        assertTextIsNotBlank(portraitEmployeeHeaderBlock,
                String.format("Заголовок %s пустой", PORTRAIT_OF_THE_AVERAGE_EMPLOYEE));

        checkTextBlock(portraitEmployeeTextBlock,
                "Текст в блоке 'Портрет среднестатического сотрудника'");
        checkImageBlock(portraitEmployeeImage,
                "Картинка в блоке 'Портрет среднестатического сотрудника'");
    }

    /**
     * Проверка трех блоков 'Руководство', 'Пресс-релизы' и 'Фото и видео'
     */
    public void checkThreeSlidersBlock() {
        if (aboutCompanyBlocks.size() == 3) {
            for (WebElementFacade block : aboutCompanyBlocks) {
                scrollTo(block);

                // Объявляем все переменные
                WebElementFacade header = block.find(headerLocator); // Заголовок блока
                WebElementFacade leftButton = block.find(blockLeftButton); // Кнопка со стрелкой влево

                // Левая стрелка
                assertElementIsDisplayed(leftButton,
                        "Стрелка 'влево' не отображается в блоке " + header.getText());

                // Блок и заголовок
                assertElementIsDisplayed(block,
                        "Не отображается блок " + header.getText());
                checkTextBlock(header,
                        "Заголовок не отображается в блоке ");

                // Кнопка
                if (!header.getText().contains("Пресс-релизы")) {
                    WebElementFacade button = block.find(blockButton); // Кнопка в блоке
                    checkButton(button,
                            "Кнопка не отображается в блоке");
                }

                // Проверка активных фотографий в блоках 'Руководство' и 'Фото и видео'
                if (!header.getText().contains("Пресс-релизы")) {
                    checkSliderBlock(block, blockActivePhotos,
                            (checkedBlock, message) ->
                                    checkImageBlock(checkedBlock, "Фотография не отображается в блоке"));
                } else {
                    checkSliderBlock(block, pressReleases, (checkedBlock, message) ->
                            checkTextBlock(checkedBlock,
                                    "Не отображается информация о пресс-релизах " + header.getText()));
                }
            }
        } else {
            Assertions.fail("Количество блоков не соответствует ожидаемому: == 3");
        }
    }

    private void checkSliderBlock(WebElementFacade block, By bannersLocator, Checkable checkable) {
        WebElementFacade rightButton = block.find(blockRightButton);
        assertElementIsDisplayed(rightButton,
                "Стрелка 'вправо' не отображается в блоке");

        List<WebElementFacade> activePhotos = block.thenFindAll(bannersLocator);
        for (int i = 0; i < activePhotos.size(); i++) {
            checkable.check(activePhotos.get(i), "");
            if (!rightButton.getAttribute("class").contains("disabled") & i != activePhotos.size() - 1) {
                clickOn(rightButton);
                waitEndSlidingRight(block, activePhotos.get(i + 1));
            }
        }
    }

    /**
     * Блок 'Что мы делаем?'
     */
    public void checkWhatWeDoBlock() {
        scrollTo(whatWeDoBlock);
        assertElementIsDisplayed(whatWeDoBlock,
                "Блок 'Что мы делаем?' не отображается");
        checkTextBlock(whatWeDoBlock.find(headerLocator),
                "Заголовок блока 'Что мы делаем?'");
        checkTextBlock(whatWeDoTextBlock,
                "Текст блока 'Что мы делаем?'");
    }

    /**
     * Проверка текста на странице 'История компании'
     */
    public void checkHistoryBlock() {
        for (WebElementFacade text : historyBlocks) {
            scrollTo(text);
            checkTextBlock(text,
                    "Один из блоков истории");
        }
    }

    /**
     * Проверка годов на странице 'История компании'
     */
    public void checkHistoryYearCompanyText() {
        List<WebElementFacade> allHistoryBlock = allHistoryBlocks;
        Assertions.assertThat(allHistoryBlock.size() % 2)
                .as("Количество блоков годов и информации не четное")
                .isZero();
        for (int i = 0; i < allHistoryBlock.size(); i++) {
            WebElementFacade element = allHistoryBlock.get(i);
            String year = "";
            if (i % 2 == 0) {
                year = element.getText();
                Assertions.assertThat(Integer.valueOf(year))
                        .as("Значения для года находится не в промежутке 1995-" + LocalDate.now().getYear())
                        .isBetween(1995, LocalDate.now().getYear());
            } else {
                if ((i + 1) % 4 == 0) {
                    WebElementFacade rightBlock = element.find(historyRightContent);
                    assertElementIsDisplayed(rightBlock,
                            "Для года " + year + " блок истории отображается не справа");
                } else {
                    WebElementFacade leftBlock = element.find(historyLeftContent);
                    assertElementIsDisplayed(leftBlock,
                            "Для года " + year + " блок истории отображается не слева");
                }
            }
        }
    }

    /**
     * Проверка изображений на странице 'История компании'
     */
    public void checkHistoryImage() {
        for (WebElementFacade image : historyImages) {
            scrollTo(image);
            checkImageBlock(image,
                    "Изображение на странице 'История компании'");
        }
    }

    /**
     * Проверка блока 'Руководство'
     */
    public void checkLeadershipPageBlock() {
        for (WebElementFacade element : leadershipPageBlock) {
            final WebElementFacade name = element.findBy(leadershipName);
            scrollTo(name);
            checkTextBlock(name,
                    "Имя руководителя");
            checkTextBlock(element.findBy(leadershipPosition),
                    "Позиция руководителя");
            checkTextBlock(element.findBy(leadershipDescription),
                    "Описание в блоке с руководителем");
            checkImageBlock(element.findBy(imgLocator),
                    "Фотография руководителя");
        }
    }

    /**
     * Проверка страницы 'Спикеры'
     */
    public void checkSpeakersPage() {
        assertElementIsDisplayed(speakersPage,
                "Контент на странице 'Спикеры' не отображается");

        final List<WebElementFacade> allSpeakers = speakersPage.thenFindAll(divLocator);
        for (WebElementFacade speaker : allSpeakers) {
            scrollTo(speaker);
            checkTextBlock(speaker.find(speakersNames),
                    "Имя спикера на странице 'Спикеры'");
            checkImageBlock(speaker.find(imgLocator),
                    "Фотография спикера");
            checkTextBlock(speaker.find(speakersTexts),
                    "Текст под фотографией спикера");
        }
    }

    /**
     * Проверка текста 'Инвитро бренд'
     */
    public void checkInvitroBrandText() {
        scrollTo(invitroBrandText);
        checkTextBlock(invitroBrandText,
                "Текст 'Инвитро бренд'");
    }

    /**
     * Проверка блока 'Группа компаний Инвитро'
     */
    public void checkGroupCompaniesBlock() {
        for (WebElementFacade element : groupOfCompaniesList) {
            scrollTo(element);
            assertElementIsDisplayed(element,
                    "Один из блоков на странице 'Группа компаний Инвитро' не отображается");
            checkTextBlock(element.find(groupOfCompaniesText),
                    "Описание компании");
            checkImageBlock(element.find(groupOfCompaniesImage),
                    "Изображение логотипа компании");
        }
    }

    /**
     * Проверка блока 'Инвитро - Лауриат премии'
     */
    public void checkQualityBlock() {
        scrollTo(qualityBlock);
        assertElementIsDisplayed(qualityBlock,
                "Блок 'Инвитро - Лауриат премии' на странице 'Качество' не отображается");
        checkImageBlock(qualityBlock.find(qualityImage),
                "Баннер блока 'Инвитро - Лауриат премии'");

        final WebElementFacade header = qualityBlock.find(qualityHeader);
        scrollTo(header);
        checkTextBlock(header,
                "Заголовок 'Качество подтверждено!'");
        checkImageBlock(header.find(imageLocator),
                "Иконка в блоке 'Качество подтверждено!'");

        final List<WebElementFacade> texts = qualityBlock.thenFindAll(qualityTexts);
        for (WebElementFacade text : texts) {
            scrollTo(text);
            checkTextBlock(text,
                    "Один из текстов в блоке 'Качество подтверждено!'");
        }
    }

    /**
     * Проверка блока 'О вручении премии Правительства РФ в области качества'
     */
    public void checkGovernmentPrizesBlock() {
        assertElementIsDisplayed(governmentPrizesBlock,
                "Блок 'О вручении премии Правительства РФ в области качества' не отоборажается");
        scrollTo(governmentPrizesBlock);

        checkTextBlock(governmentPrizesBlock.find(governmentPrizesHeader),
                "Заголовок блока 'О вручении премии Правительства РФ в области качества'");

        final List<WebElementFacade> texts = governmentPrizesBlock.thenFindAll(governmentPrizesTexts);
        for (WebElementFacade text : texts) {
            scrollTo(text);
            checkTextBlock(text,
                    "Один из текстов в блоке 'О вручении премии Правительства РФ в области качества'");
        }
    }

    /**
     * Проверка блока 'Фото и видео'
     */
    public void checkQualityPhotoAndVideoBlock() {
        assertElementIsDisplayed(photoAndVideoBlock,
                "Блок 'Фото и видео' на странице 'Качество' не отображается");
        scrollTo(photoAndVideoBlock);
        checkTextBlock(photoAndVideoBlock.find(headerLocator),
                "Заголовок блока 'Фото и видео'");
        checkButton(photoAndVideoBlock.find(photoAndVideBoutton),
                "Кнопка 'Все фото и видео'");
        checkImageBlock(photoAndVideoBlock.find(imgLocator),
                "Фотография в блоке 'Фото и видео'");
        checkTextBlock(photoAndVideoBlock.find(photoAndVideDatePic),
                "Дата фотографии в блоке 'Фото и видео'");
        checkTextBlock(photoAndVideoBlock.find(photoAndVideHeaderPic),
                "Название фотографии в блоке 'Фото и видео'");
    }

    /**
     * Проверка блока 'Политика в области качества'
     */
    public void checkQualityPoliticBlock() {
        assertElementIsDisplayed(qualityPoliticBlock,
                "Блок 'Политика в области качества' не отображается");
        scrollTo(qualityPoliticBlock);
        checkTextBlock(qualityPoliticBlock.find(headerLocator),
                "Заголовок блока 'Политика в области качества'");

        final List<WebElementFacade> texts = qualityPoliticBlock.thenFindAll(txtLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Один из текстов в блоке 'Политика в области качества'");
        }
    }

    /**
     * Проверка блока с флагами
     */
    public void checkQualityFlagsBlock() {
        assertElementIsDisplayed(flagsBlock,
                "Блок с фалагами не отображается");
        scrollTo(flagsBlock);

        final List<WebElementFacade> headers = flagsBlock.thenFindAll(flagsHeader);
        for (WebElementFacade header : headers) {
            checkTextBlock(header,
                    "Заголовок одного из флагов");
        }

        final List<WebElementFacade> flags = flagsBlock.thenFindAll(imageLocator);
        for (WebElementFacade flag : flags) {
            checkImageBlock(flag,
                    "Один из флагов");
        }
    }

    /**
     * Проверка блока 'ИНВИТРО обеспечивает максимальную точность'
     */
    public void checkQualityInvitroBlock() {
        assertElementIsDisplayed(invitroAccuracyBlock,
                "Блок 'ИНВИТРО обеспечивает максимальную точность' не отображается");
        scrollTo(invitroAccuracyBlock);

        final List<WebElementFacade> blocks = invitroAccuracyBlock.thenFindAll(invitroAccuracySteps);
        for (WebElementFacade block : blocks) {
            scrollTo(block);
            checkTextBlock(block.find(invitroAccuracyHeader),
                    "Заголовок шага в блоке 'ИНВИТРО обеспечивает максимальную точность'");
            checkTextBlock(block.find(invitroAccuracyText),
                    "Текст в блоке 'ИНВИТРО обеспечивает максимальную точность'");
        }
    }

    /**
     * Проверка блока 'Шесть сигм'
     */
    public void checkQualitySixthSigmsBlock() {
        assertElementIsDisplayed(sixSigmsBlock,
                "Блок 'Шесть сигм' не отображается");
        scrollTo(sixSigmsBlock);
        checkImageBlock(sixSigmsBlock.find(imgLocator),
                "Баннер блока 'Шесть сигм'");
        checkTextBlock(sixSigmsBlock.find(headerLocator),
                "Заголовок блока 'Шесть сигм'");

        final List<WebElementFacade> texts = sixSigmsBlock.thenFindAll(textLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Текст в блоке 'Шесть сигм'");
        }
    }

    /**
     * Проверка блока 'Оборудование и реагенты'
     */
    public void checkEquipmentsAndReagentsImages() {
        assertElementIsDisplayed(equipmentsAndReagentsBlock,
                "Блок 'Оборудование и реагенты' не отображается");
        scrollTo(equipmentsAndReagentsBlock);
        checkTextBlock(equipmentsAndReagentsBlock.find(headerLocator),
                "Заголовок блока 'Оборудование и реагенты'");

        final List<WebElementFacade> images = equipmentsAndReagentsBlock.thenFindAll(imageLocator);
        for (WebElementFacade image : images) {
            checkImageBlock(image,
                    "Картинки блока 'Оборудование и реагенты'");
        }

        final List<WebElementFacade> texts = equipmentsAndReagentsBlock.thenFindAll(textLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Текст блока 'Оборудование и реагенты'");
        }
    }

    /**
     * Проверка блока 'ИНВИТРО развивает партнерские отношения'
     */
    public void checkQualityInvitroPartnersBlock() {
        scrollTo(qualityPartnersBlock);
        checkTextBlock(qualityPartnersBlock,
                "Блок 'ИНВИТРО развивает партнерские отношения'");
    }

    /**
     * Проверка видео 'Роскачество подтвердило успех компании'
     */
    public void checkQualityInvitroVideoBlock() {
        scrollTo(qualityVideoBlock);
        assertElementIsDisplayed(qualityVideoBlock,
                "Видео 'Роскачество подтвердило успех компании' не отображается");
    }

    /**
     * Проверка блока 'Лаборатория ИНВИТРО'
     */
    public void checkQualityLaboratoryBlock() {
        scrollTo(laboratoryBlock);
        assertElementIsDisplayed(laboratoryBlock,
                "Блок 'Лаборатория ИНВИТРО' не отображается");
        checkTextBlock(laboratoryBlock.find(headerLocator),
                "Заголовок блока 'Лаборатория ИНВИТРО'");

        final List<WebElementFacade> figures = laboratoryBlock.thenFindAll(laboratoryFigure);
        for (WebElementFacade figure : figures) {
            checkTextBlock(figure,
                    "Одна из цифр в блоке 'Лаборатория ИНВИТРО'");
        }

        final List<WebElementFacade> texts = laboratoryBlock.thenFindAll(laboratoryTexts);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Один их текстов в блоке 'Лаборатория ИНВИТРО'");
        }
        checkTextBlock(laboratoryBlock.find(laboratoryDescription),
                "Описание в блоке 'Лаборатория ИНВИТРО'");
    }

    /**
     * Проверка блока 'История успеха'
     */
    public void checkQualityHistory() {
        scrollTo(successHistoryBlock);
        assertElementIsDisplayed(successHistoryBlock,
                "Блок 'История успеха' не отображается");
        checkTextBlock(successHistoryBlock.find(headerLocator),
                "Заголовок блока 'История успеха'");
        checkTextBlock(successHistoryBlock.find(textLocator),
                "Описание в блоке 'История успеха'");

        final WebElementFacade rewardBlock = successHistoryBlock.find(successHistoryRewards);
        assertElementIsDisplayed(rewardBlock,
                "Блок с наградами не отображается");

        final List<WebElementFacade> rewards = rewardBlock.thenFindAll(successHistoryAllRewards);
        for (WebElementFacade reward : rewards) {
            scrollTo(reward);
            checkImageBlock(reward.find(imageLocator),
                    "Одна из иконок в блоке с наградами");
            checkTextBlock(reward.find(divLocator),
                    "Один из текстов в блоке с наградами");
        }
    }

    /**
     * Проверка текста на странице
     */
    public void checkTextOnPage() {
        checkTextBlock(articlePage,
                "Текст на странице");
    }

    /**
     * Проверка блока 'ИНВИТРО - крупнейшая в стране частная компания'
     */
    public void checkInvitroLargestCompany() {
        scrollTo(invitroLargestCompanyBlock);
        assertElementIsDisplayed(invitroLargestCompanyBlock,
                "Блок 'ИНВИТРО - крупнейшая в стране частная компания' не отображаетя");
        checkImageBlock(invitroLargestCompanyBlock.find(imgLocator),
                "Баннер блока 'ИНВИТРО - крупнейшая в стране частная компания'");

        final List<WebElementFacade> texts = invitroLargestCompanyBlock.thenFindAll(textLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Один из текстов блока 'ИНВИТРО - крупнейшая в стране частная компания'");
        }
    }

    /**
     * Проверка блока 'Постоянное развитие персонала'
     */
    public void checkStaffDevelopment() {
        assertElementIsDisplayed(staffDevelopmentBlock,
                "Блок 'Постоянное развитие персонала' не отображается");
        scrollTo(staffDevelopmentBlock);
        checkTextBlock(staffDevelopmentBlock.find(headerLocator),
                "Заголовок блока 'Постоянное развитие персонала'");

        final List<WebElementFacade> texts = staffDevelopmentBlock.thenFindAll(textLocator);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Один из текстов блока 'Постоянное развитие персонала'");
        }
    }

    /**
     * Проверка блока с интервью Левашовой Виталиной Владимировной
     */
    public void visibleWorkInInvitroInterviewBlock() {
        scrollTo(interviewBlock);
        assertElementIsDisplayed(interviewBlock,
                "Блок с интервью Левашовой Виталиной Владимировной не отображается");
        checkTextBlock(interviewBlock.find(interviewBlockHeader),
                "Заголовок блока 'Интервью с Левашовой Виталиной Владимировной'");
        checkTextBlock(interviewBlock.find(interviewBlockText),
                "Описание блока 'Интервью с Левашовой Виталиной Владимировной'");
        checkTextBlock(interviewBlock.find(textLocator),
                "Цитата блока 'Интервью с Левашовой Виталиной Владимировной'");
        checkImageBlock(interviewBlock.find(imgLocator),
                "Фотография блока 'Интервью с Левашовой Виталиной Владимировной'");

        final WebElementFacade position = interviewBlock.find(interviewBlockAssociate);
        scrollTo(position);
        checkTextBlock(position,
                "Должность под фотографией в блоке 'Интервью с Левашовой Виталиной Владимировной'");

        checkTextBlock(interviewBlock.find(interviewBlockName),
                "Имя под фотографией в блоке 'Интервью с Левашовой Виталиной Владимировной'");
        checkButton(interviewBlock.find(interviewBlockButton),
                "Кнопка 'Читать полностью'");
    }

    /**
     * Проверка блока 'ИНВИТРО - лауреат премий в области HR'
     */
    public void checkAwardWinner() {
        assertElementIsDisplayed(awardWinnerBlock,
                "Блок 'ИНВИТРО - лауреат премий в области HR' не отображается");
        scrollTo(awardWinnerBlock);
        checkTextBlock(awardWinnerBlock.find(headerLocator),
                "Заголовок блока 'ИНВИТРО - лауреат премий в области HR'");

        final List<WebElementFacade> texts = awardWinnerBlock.thenFindAll(awardWinnerTexts);
        for (WebElementFacade text : texts) {
            checkTextBlock(text,
                    "Один из текстов блока 'ИНВИТРО - лауреат премий в области HR'");
        }

        final List<WebElementFacade> icons = awardWinnerBlock.thenFindAll(awardWinnerPic);
        for (WebElementFacade icon : icons) {
            checkImageBlock(icon,
                    "Одна из картинок блока 'ИНВИТРО - лауреат премий в области HR'");
        }
    }

    /**
     * Клик по кнопке 'Читать полностью'
     */
    public void clickWorkInInvitroInterviewButton() {
        final WebElementFacade button = interviewBlock.find(interviewBlockButton);
        scrollTo(button);
        checkButton(button,
                "Кнопка 'Читать полностью'");
        clickOn(button);
    }

    /**
     * Проверка блока 'Сотрудник - это наш внутренний клиент'
     */
    public void visibleWorkInInvitroInterviewHeadlineBlock() {
        scrollTo(internalClientBlock);
        assertElementIsDisplayed(internalClientBlock,
                "Блок 'Сотрудник - это наш внутренний клиент' не отображается");
        checkImageBlock(internalClientBlock.find(imageLocator),
                "Фотография Левашовой Виталины Владимировны");
        checkTextBlock(internalClientBlock.find(divLocator),
                "Описание в блоке 'Сотрудник - это наш внутренний клиент'");
    }

    /**
     * Проверка блока вопросов
     */
    public void checkInterviewQuestionsBlocks() {
        for (WebElementFacade question : interviewQuestionsBlocks) {
            scrollTo(question);
            checkTextBlock(question,
                    "Вопрос на странице 'Интервью с Левашовой Виталиной Владимировной'");
        }
    }

    /**
     * Проверка блока ответов
     */
    public void checkInterviewAnswersBlocks() {
        for (WebElementFacade answer : interviewAnswersBlocks) {
            scrollTo(answer);
            checkTextBlock(answer,
                    "Ответ на странице 'Интервью с Левашовой Виталиной Владимировной'");
        }
    }

    /**
     * Проверка текста на странице 'Обратная связь'
     */
    public void visibleFeedbackText() {
        final List<WebElementFacade> texts = feedbackBlock.thenFindAll(textLocator);
        for (WebElementFacade text : texts) {
            scrollTo(text);
            checkTextBlock(text,
                    "Текст на странице 'Обратная связь'");
        }
    }

    /**
     * Проверка поля 'Телефон'
     */
    public void clickEnablePhoneInput() {
        scrollTo(enablePhoneInput);
        assertElementIsDisplayed(enablePhoneInput,
                "Чекбокс поля 'Телефон' не отображается");
        jsClick(enablePhoneInput);
    }

    /**
     * Проверка поля 'Email'
     */
    public void clickEnableEmailInput() {
        scrollTo(enableEmailInput);
        assertElementIsDisplayed(enableEmailInput,
                "Чекбокс поля 'Email' не отображается");
        jsClick(enableEmailInput);
    }

    /**
     * Кнопка 'Отправить' на странице 'Обратная связь'
     */
    public void visibleFeedbackSendButton() {
        scrollTo(feedbackSendButton);
        assertElementIsDisplayed(feedbackSendButton,
                "Кнопка 'Отправить' на странице 'Обратная связь' не отображается");
    }

    /**
     * Проверка фото А.Ю.Островского
     */
    public void checkJournalDirectorPhoto() {
        scrollTo(directorPhotoBlock);
        assertElementIsDisplayed(directorPhotoBlock,
                "Блок с фото А.Ю.Островского не отображается");

        // Проверка фото и фона
        final List<WebElementFacade> photos = directorPhotoBlock.thenFindAll(imageLocator);
        for (WebElementFacade photo : photos) {
            checkImageBlock(photo,
                    "Фото А.Ю.Островского или фон");
        }
    }

    /**
     * Проверка заголовка текста на странице 'Журнал «Лабораторная работа»'
     */
    public void checkJournalTextTitle() {
        scrollTo(journalTextBlock);
        assertElementIsDisplayed(journalTextBlock,
                "Блок с текстом на странице 'Журнал «Лабораторная работа»' не отображается");
        checkTextBlock(journalTextBlock.find(journalTextTitle),
                "Заголовок 'Дорогие друзья и коллеги, дорогие читатели!'");
    }

    /**
     * Проверка текста на странице 'Журнал «Лабораторная работа»'
     */
    public void checkJournalTextLinkMore() {
        final WebElementFacade text = journalTextBlock.find(journalText);
        final WebElementFacade moreLink = journalTextBlock.find(journalLinkMore);
        scrollTo(moreLink);
        clickOn(moreLink);
        checkTextBlock(text,
                "Текст на странице 'Журнал «Лабораторная работа»'");
        Assertions.assertThat(text.getAttribute("class"))
                .as("Текст не раскрылся после нажатия на кноку 'Читать полностью'")
                .contains("open");

        scrollTo(moreLink);
        clickOn(moreLink);
        Assertions.assertThat(text.getAttribute("class"))
                .as("Текст не свернулся после нажатия на кнопку 'Скрыть'")
                .doesNotContain("open");
    }

    /**
     * Проверка журналов
     */
    public void checkJournalCovers() {
        scrollTo(journalCoversBlock);
        assertElementIsDisplayed(journalCoversBlock,
                "Блок с журналами не отображается");

        final List<WebElementFacade> elements = journalCoversBlock.thenFindAll(imgLocator);
        for (WebElementFacade element : elements) {
            scrollTo(element);
            checkImageBlock(element,
                    "Обложка журнала «Лабораторная работа»");
        }
    }

    /**
     * Проверка информации для пользователей
     */
    public void checkInformationForUsers() {
        assertElementIsDisplayed(contactsBlock,
                "Блок с информацией на странице 'Контакты' не отображается");

        final WebElementFacade forUsers = contactsBlock.find(contactsForUsers);
        assertElementIsDisplayed(forUsers,
                "Блок с информацией для пользователей на странице 'Контакты' не отображается");
        checkTextBlock(forUsers.find(headerLocator),
                "Заголовок в блоке информациии для пользователей на странице 'Контакты'");

        final List<WebElementFacade> checkInfo = forUsers.thenFindAll(textLocator);
        for (WebElementFacade info : checkInfo) {
            checkTextBlock(info,
                    "Информация о телефоне или графике работы");
        }
    }

    /**
     * Проверка информации для сми
     */
    public void checkInformationForMedia() {
        assertElementIsDisplayed(contactsBlock,
                "Блок с информацией на странице 'Контакты' не отображается");

        final WebElementFacade forMedia = contactsBlock.find(contactsForMedia);
        assertElementIsDisplayed(forMedia,
                "Блок с информацией для СМИ на странице 'Контакты' не отображается");
        checkTextBlock(forMedia.find(headerLocator),
                "Заголовок в блоке информациии для пользователей на странице 'Контакты'");

        final List<WebElementFacade> checkInfo = forMedia.thenFindAll(textLocator);
        for (WebElementFacade info : checkInfo) {
            checkTextBlock(info,
                    "Информация о телефоне или графике работы");
        }
    }

    /**
     * Проверка блоков на странице 'Оборудование'
     */
    public void checkAllInvent() {
        for (WebElementFacade item : allEquipItems) {
            scrollTo(item);
            checkTextBlock(item.find(equipHeader),
                    "Заголовок оборудования на странице 'Оборудование'");
            checkButton(item.find(equipButton),
                    "Кнопка 'Подробнее' у оборудования");
        }
    }

    /**
     * Проверка страницы 'Путешествие пробирки'
     */
    public void checkTestTravel() {
        assertElementIsDisplayed(testsTravelingPage,
                "Блок с текстом на странице 'Путешествие пробирки' не отображается");

        final List<WebElementFacade> texts = testsTravelingPage.thenFindAll(spanLocator);
        for (WebElementFacade text : texts) {
            scrollTo(text);
            checkTextBlock(text,
                    "Текст на странице 'Путешествие пробирки'");
        }

        final List<WebElementFacade> points = testsTravelingPage.thenFindAll(liLocator);
        for (WebElementFacade point : points) {
            scrollTo(point);
            checkTextBlock(point,
                    "Текст на странице 'Путешествие пробирки'");
        }

        final List<WebElementFacade> steps = testsTravelingPage.thenFindAll(testTravelSteps);
        for (WebElementFacade step : steps) {
            scrollTo(step);
            checkTextBlock(step,
                    "Текст на странице 'Путешествие пробирки'");
        }
    }

    /**
     * Проверка страницы 'Лабораторный комплекс ИНВИТРО'
     */
    public void checkLaboratoryComplexPage() {
        assertElementIsDisplayed(complexPageBlock,
                "Контент страницы 'Лабораторный комплекс ИНВИТРО' не отображается");

        final List<WebElementFacade> headers = complexPageBlock.thenFindAll(headerLocator);
        for (WebElementFacade header : headers) {
            scrollTo(header);
            checkTextBlock(header,
                    "Заголовок на странице 'Лабораторный комплекс ИНВИТРО'");
        }
    }

    /**
     * Проверка страницы 'Фото и видео'
     */
    public void checkPhotoAndVideoPage() {
        assertElementIsDisplayed(sideBarBlock,
                "Сайд-бар на странице 'Фото и видео' не отображается");
        assertElementIsDisplayed(photoAndVideoPage,
                "Блок с фотографиями под сайд-баром не отображается");

        final List<WebElementFacade> images = photoAndVideoPage.thenFindAll(imgLocator);
        for (WebElementFacade image : images) {
            scrollTo(image);
            checkImageBlock(image,
                    "Фотография на странице 'Фото и видео'");
        }
    }

    /**
     * Проверка галереи
     * @param sideBarMenuItem Имя галереи, которая проверяется
     */
    public void checkGallery(String sideBarMenuItem) {
        scrollTo(sideBarBlock);
        assertElementIsDisplayed(sideBarBlock,
                "Сайд-бар на странице 'Фото и видео' не отображается");

        List<WebElementFacade> menuItems = sideBarBlock.thenFindAll(sideBarItems);
        for (WebElementFacade item : menuItems) {
            if (item.getText().contains(sideBarMenuItem)) {
                clickOn(item);
                final List<WebElementFacade> years = item.thenFindAll(sideBarSecondItems);
                randomClick(years);
                final List<WebElementFacade> gallery = photoAndVideoPage.thenFindAll(imgLocator);
                for (WebElementFacade photo : gallery) {
                    scrollTo(photo);
                    checkImageBlock(photo,
                            "Одна из фотографий в галерее");
                }
                return;
            }
        }
        Assertions.fail(String.format("Пункт '%s' не найден", sideBarMenuItem));
    }

    /**
     * Проверка блоков со статистикой
     */
    public void checkInformationOnPage() {
        //Проверка первых двух блоков
        for (WebElementFacade block : aboutFeaturesItems) {
            scrollTo(block);
            assertElementIsDisplayed(block,
                    "Блок со статистикой на странице 'О компании' не отображается");
            assertElementIsDisplayed(block.find(aboutFeaturesItemDetail),
                    "Инфо в блоке со статистикой на странице 'О компании' не отображается");
            checkImageBlock(block.find(imgLocator),
                    "Иконка в блоке со статистикой на странице 'О компании'");
        }

        //Проверка вторых двух блоков
        for (WebElementFacade block : aboutIndex) {
            scrollTo(block);
            assertElementIsDisplayed(block,
                    "Блок со статистикой на странице 'О компании' не отображается");
            assertElementIsDisplayed(block.find(aboutIndexDetail),
                    "Инфо в блоке со статистикой на странице 'О компании' не отображается");

            checkImageBlock(block.find(imgLocator),
                    "Иконка в блоке со статистикой на странице 'О компании'");
        }
    }

    /**
     * Клик по кнопке 'Все фото и видео'
     */
    public void clickOnAllPhotosAndVideos() {
        WebElementFacade allPhotosBtn = find(By.xpath("//section[@class='side-slider side-slider--blocks show-block side-slider--blocks-xs']//a[@class='btn btn--empty']"));
        scrollTo(allPhotosBtn);
        checkTextBlock(allPhotosBtn, "Кнопка 'Все фото и видео'");
        allPhotosBtn.click();
    }

    /**
     * Проверяет блок с приглашением работать в ИНВИТРО
     */
    public void checkJobInvitationBlock() {
        scrollTo(invitationBlock);
        checkTextBlock(invitationBlock, "Блок с приглашением работать в ИНВИТРО");
    }

    /**
     * Проверяет список вакансий
     */
    public void checkListVacancies() {
        if (listVacancies.size() > 0) {
            for (WebElementFacade vacancy :
                    listVacancies) {
                final WebElementFacade headerVacancy = vacancy.find(headerVacancyLocator);
                checkTextBlock(headerVacancy, "Заголовок вакансии");
                final WebElementFacade addressVacancy = vacancy.find(addressVacancyLocator);
                checkTextBlock(addressVacancy, "Адрес вакансии");
            }
        }
    }

    /**
     * Кликает по кнопке открытия формы отправки резюме
     */
    public void clickSendReq() {
        scrollTo(sendReqBtn);
        checkButton(sendReqBtn, "Кнопка 'Отправить заявку'");
        sendReqBtn.click();
    }

    /**
     * Проверяет поле загрузки файла
     */
    public void checkLoadingCVBlock() {
        scrollTo(inputFileCV);
        checkTextBlock(inputFileCV, "Поле загрузки файла");
    }

    /**
     * Проверяет поле с галочкой согласия на ОПД
     */
    public void checkCheckboxPPD() {
        scrollTo(checkboxPPD);
        checkTextBlock(checkboxPPD, "Поле с галочкой согласия на ОПД");
    }

    /**
     * Кликает по полю согласия на ОПД
     */
    public void clickCheckboxPPD() {
        checkboxPPD.click();
    }

    /**
     * Проверяет кнопку отправки заявки
     */
    public void checkSendButton() {
        scrollTo(sendButton);
        checkTextBlock(sendButton, "Кнопка отправки");
    }

    /**
     * Проверяет заголовок формы 'Отправить заявку'
     */
    public void checkHeaderFormSendReq() {
        scrollTo(headerForm);
        checkTextBlock(headerForm, "Заголовок формы 'Отправить заявку'");
    }

    /**
     * Кликает по кнопке закрытия формы и дожидается её исчезновения
     */
    public void clickCloseFormSendReq(){
        scrollTo(closeFormSendReq);
        assertElementIsDisplayed(closeFormSendReq, "Кнопка закрытия формы не отображается");
        clickOn(closeFormSendReq);
        withTimeoutOf(2, ChronoUnit.SECONDS)
                .waitForCondition()
                .withMessage("После нажатия на кнопку закрытия форма не закрылась")
                .until(driver -> !find(Form.SEND_REQUEST.getXpath()).isDisplayed());
    }

    /**
     * Проверяет отображение блока с предложением отправить резюме
     */
    public void sendCVBlock() {
        scrollTo(sendCVBlock);
        checkTextBlock(sendCVBlock, "Блок с предложением отправить резюме");
    }

    /**
     * Открывает случайную вакансию
     */
    public void openRandomVacancy() {
        if (listVacancies.size() > 0) {
            randomClick(listVacancies);
        }
    }

    /**
     * Проверяет контакты вакансии
     */
    public void checkVacancyContacts() {
        checkTextBlock(addressVacancyDetail, "Адрес вакансии");
        checkTextBlock(timeVacancy, "Время работы не отображается");
    }

    /**
     * Проверяет описание вакансии
     */
    public void checkVacancyDescription() {
        scrollTo(detailVacancy);
        checkTextBlock(detailVacancy, "Детали вакансии");
    }

    /**
     * Проверяет отображение карты с вакансией
     */
    public void checkMap() {
        scrollTo(mapVacancy);
        assertElementIsDisplayed(mapVacancy, "Карта не отображается");
    }
}