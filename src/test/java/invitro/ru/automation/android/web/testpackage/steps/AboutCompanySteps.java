package invitro.ru.automation.android.web.testpackage.steps;

import invitro.ru.automation.android.web.testpackage.pages.AboutCompanyPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AboutCompanySteps {

    private AboutCompanyPage page;

    @Then("^Проверить отображение блока 'О компании' раздела 'Об ИНВИТРО'$")
    public void checkAboutInvitroBlock() {
        page.checkAboutInvitroBlock();
    }

    @Then("^Проверить отображение блоков со статистикой")
    public void checkInformationOnPage() {
        page.checkInformationOnPage();
    }

    @Then("^Проверить отображение блока с фото Александра Юрьевича Островского$")
    public void checkDirectorBlock() {
        page.checkDirectorBlock();
    }

    @Then("^Проверить отображение блока 'Портрет среднестатического сотрудника'$")
    public void checkPortraitEmployeeTextBlock() {
        page.checkPortraitEmployeeTextBlock();
    }

    @Then("^Проверить отображение блоков 'Руководство', 'Пресс-релизы' и 'Фото и Видео'$")
    public void checkThreeSlidersBlock() {
        page.checkThreeSlidersBlock();
    }

    @Then("^Проверить отображение блока 'Что мы делаем\\?'$")
    public void checkWhatWeDoBlock() {
        page.checkWhatWeDoBlock();
    }

    @Then("^Проверить года на странице 'История компании'$")
    public void checkHistoryYearCompanyText() {
        page.checkHistoryYearCompanyText();
    }

    @Then("^Проверить отображение текста 'История компании'$")
    public void checkHistoryBlock() {
        page.checkHistoryBlock();
    }

    @Then("^Проверить отображение всех изображений на странице 'История компании'$")
    public void checkHistoryImage() {
        page.checkHistoryImage();
    }

    @Then("^Проверить отображение блока 'Руководство'$")
    public void checkLeadershipPageBlock() {
        page.checkLeadershipPageBlock();
    }

    @Then("^Проверить отображение блока 'Инвитро - Лауриат премии'$")
    public void checkQualityBlock() {
        page.checkQualityBlock();
    }

    @Then("^Проверить отображение блока 'О вручении премии Правительства РФ в области качества'$")
    public void checkGovernmentPrizesBlock() {
        page.checkGovernmentPrizesBlock();
    }

    @Then("^Проверить отображение блока 'Фото и видео'$")
    public void checkQualityPhotoAndVideoBlock() {
        page.checkQualityPhotoAndVideoBlock();
    }

    @Then("^Проверить отображение блока 'Политика в области качества'$")
    public void checkQualityPoliticBlock() {
        page.checkQualityPoliticBlock();
    }

    @Then("^Проверить отображение блока с флагами РФ, UK, USA$")
    public void checkQualityFlagsBlock() {
        page.checkQualityFlagsBlock();
    }

    @Then("^Проверить отображение блока 'ИНВИТРО обеспечивает максимальную точность'$")
    public void checkQualityInvitroBlock() {
        page.checkQualityInvitroBlock();
    }

    @Then("^Проверить отображение блока 'Шесть сигм'$")
    public void checkQualitySixthSigmsBlock() {
        page.checkQualitySixthSigmsBlock();
    }

    @Then("^Проверить отображение картинок 'Оборудование и реагенты'$")
    public void checkEquipmentsAndReagentsImages() {
        page.checkEquipmentsAndReagentsImages();
    }

    @Then("^Проверить отображение блока 'ИНВИТРО развивает партнерские отношения'$")
    public void checkQualityInvitroPartnersBlock() {
        page.checkQualityInvitroPartnersBlock();
    }

    @Then("^Проверить отображение видео 'Роскачество подтвердило успех компании'$")
    public void checkQualityInvitroVideoBlock() {
        page.checkQualityInvitroVideoBlock();
    }

    @Then("^Проверить отображение блока 'Лаборатория ИНВИТРО'$")
    public void checkQualityLaboratoryBlock() {
        page.checkQualityLaboratoryBlock();
    }

    @Then("^Проверить отображение блока 'История успеха'$")
    public void checkQualityHistory() {
        page.checkQualityHistory();
    }

    @Then("^Проверить отображение текста страницы 'Особая этика'$")
    public void checkSpecialEthics() {
        page.checkTextOnPage();
    }

    @Then("^Проверить отображение текста страницы 'Инновационная политика'$")
    public void checkInnovationPolicy() {
        page.checkTextOnPage();
    }

    @Then("^Проверить отображение текста страницы 'Социальная ответственность'$")
    public void checkSocialResponsibility() {
        page.checkTextOnPage();
    }

    @Then("^Проверить отображение текста страницы 'Медицинский маркетинг'$")
    public void checkMedicalVarketingPage() {
        page.checkTextOnPage();
    }

    @Then("^Проверить отображение страницы 'Фото и видео'$")
    public void checkPhotoAndVideoPage() {
        page.checkPhotoAndVideoPage();
    }

    @Then("^Проверить страницу (.*)$")
    public void checkGallery(String galleryName) {
        page.checkGallery(galleryName);
    }

    @Then("^Проверить отображение блока 'ИНВИТРО - крупнейшая в стране частная компания'$")
    public void checkInvitroLargestCompany() {
        page.checkInvitroLargestCompany();
    }

    @Then("^Проверить отображение блока 'Постоянное развитие персонала'$")
    public void checkStaffDevelopment() {
        page.checkStaffDevelopment();
    }

    @Then("^Проверить отображение блока 'Интервью с Левашовой Виталиной Владимировной'$")
    public void visibleWorkInInvitroInterviewBlock() {
        page.visibleWorkInInvitroInterviewBlock();
    }

    @Then("^Проверить отображение блока 'ИНВИТРО - лауреат премий в области HR'$")
    public void checkAwardWinner() {
        page.checkAwardWinner();
    }

    @When("^Кликнуть по кнопке 'Читать полностью'$")
    public void clickWorkInInvitroInterviewButton() {
        page.clickWorkInInvitroInterviewButton();
    }

    @Then("^Проверить отображение блока 'Сотрудник - это наш внутренний клиент'$")
    public void visibleWorkInInvitroInterviewHeadlineBlock() {
        page.visibleWorkInInvitroInterviewHeadlineBlock();
    }

    @Then("^Проверить блок вопросов, заданных Левашовой Виталине Владимировне$")
    public void checkInterviewQuestionsBlocks() {
        page.checkInterviewQuestionsBlocks();
    }

    @Then("^Проверить блок ответов от Левашовой Виталиной Владимировной$")
    public void checkInterviewAnswersBlocks() {
        page.checkInterviewAnswersBlocks();
    }

    @Then("^Проверить отображение текста на странице 'Обратная связь'$")
    public void visibleFeedbackText() {
        page.visibleFeedbackText();
    }

    @Then("^Проверить отображение поля ввода 'Телефон' на форме 'Обратная связь'$")
    public void clickEnablePhoneInput() {
        page.clickEnablePhoneInput();
    }

    @Then("^Проверить отображение поля ввода 'Email' на форме 'Обратная связь'$")
    public void clickEnableEmailInput() {
        page.clickEnableEmailInput();
    }

    @Then("^Проверить отображение кнопки 'Отправить' на странице 'Обратная связь'$")
    public void visibleFeedbackSendButton() {
        page.visibleFeedbackSendButton();
    }

    @Then("^Проверить отображение фото А.Ю.Островского на странице 'Журнал «Лабораторная работа»'$")
    public void checkJournalDirectorPhoto() {
        page.checkJournalDirectorPhoto();
    }

    @Then("^Проверить отображение заголовка текста на странице 'Журнал «Лабораторная работа»'$")
    public void checkJournalTextTitle() {
        page.checkJournalTextTitle();
    }

    @Then("^Проверить отображение текста на странице 'Журнал «Лабораторная работа»'$")
    public void checkJournalTextLinkMore() {
        page.checkJournalTextLinkMore();
    }

    @Then("^Проверить отображение журналов «Лабораторная работа»$")
    public void checkJournalCovers() {
        page.checkJournalCovers();
    }

    @Then("^Проверить отображение информации для пользователей$")
    public void checkInformationForUsers() {
        page.checkInformationForUsers();
    }

    @Then("^Проверить отображение информации для сми$")
    public void checkInformationForMedia() {
        page.checkInformationForMedia();
    }

    @Then("^Проверить отображение текста страницы 'Технологическая политика'$")
    public void checkTechnologicalPoliticsText() {
        page.checkTextOnPage();
    }

    @Then("^Проверить отображение всех элементов на странице 'Оборудование'$")
    public void checkAllInvent() {
        page.checkAllInvent();
    }

    @Then("^Проверить отображение блоков с текстом на странице 'Путешествие пробирки'$")
    public void checkTextTravel() {
        page.checkTestTravel();
    }

    @Then("^Проверить отображение страницы 'Лабораторный комплекс ИНВИТРО'$")
    public void checkLaboratoryComplexPage() {
        page.checkLaboratoryComplexPage();
    }

    @When("^Кликнуть на кнопку 'Все фото и видео' на страницу 'О компании'$")
    public void clickOnAllPhotosAndVideos() {
        page.clickOnAllPhotosAndVideos();
    }

    @Then("^Проверить блок приглашения на работу$")
    public void checkJobInvitationBlock() {
        page.checkJobInvitationBlock();
    }

    @Then("^Проверить список вакансий$")
    public void checkListVacancies() {
        page.checkListVacancies();
    }

    @Then("^Кликнуть на кнопку 'Оставить заявку'$")
    public void clickSendReq() {
        page.clickSendReq();
    }

    @Then("^Проверить отображение блока загрузки резюме$")
    public void checkLoadingCVBlock() {
        page.checkLoadingCVBlock();
    }

    @Then("^Проверить отображение галочки согласия на ОПД$")
    public void checkCheckboxPPD() {
        page.checkCheckboxPPD();
    }

    @Then("^Кликнуть на галочку согласия на ОПД$")
    public void clickCheckboxPPD() {
        page.clickCheckboxPPD();
    }

    @Then("^Проверить отображение кнопки 'Отправить'$")
    public void checkSendButton() {
        page.checkSendButton();
    }

    @Then("^Проверить заголовок формы 'Оставить заявку'$")
    public void checkHeaderFormSendReq() {
        page.checkHeaderFormSendReq();
    }

    @Then("^Кликнуть на кнопку закрытия формы отправки резюме$")
    public void clickCloseFormSendReq() {
        page.clickCloseFormSendReq();
    }

    @Then("^Проверить блок с предложением отправить резюме$")
    public void sendCVBlock() {
        page.sendCVBlock();
    }

    @When("Открыть случайную вакансию")
    public void openRandomVacancy() {
        page.openRandomVacancy();
    }

    @Then("Проверить блок с контактами вакансии")
    public void checkVacancyContacts() {
        page.checkVacancyContacts();
    }

    @Then("Проверить описание вакансии")
    public void checkVacancyDescription() {
        page.checkVacancyDescription();
    }

    @Then("Проверить отображение карты")
    public void checkMap() {
        page.checkMap();
    }
}