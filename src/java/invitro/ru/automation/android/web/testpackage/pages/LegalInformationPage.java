package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.LocalDate;
import java.util.List;

public class LegalInformationPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Текст страницы
     */
    @FindBy(xpath = "//div[contains(@class,'article') and not(contains(@class, 'tab'))]")
    private WebElementFacade contentTextBlock;

    /**
     * Список годов на странице 'Лицензии и сертификаты'
     */
    @FindBys({@FindBy(xpath = "//ul[@class='sertificates__tabs'] //li[contains(text(),'')]")})
    private List<WebElementFacade> checkYears;


    /**
     * Лицензии и сертификаты каждого года
     */
    @FindBys({@FindBy(xpath = "//div[@class='sertificates__block active']//img[contains(@class,'sertificates__img')]")})
    private List<WebElementFacade> licensePic;

    /**
     * Локатор кнопки 'Весь документ'
     */
    private final By buttonLink = By.xpath("./../..//a[contains(@class,'btn sertificates__btn')]");

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверяет отображение текста страницы
     */
    public void checkContentText() {
        scrollTo(contentTextBlock);
        checkTextBlock(contentTextBlock,
                "Текст страницы");
    }

    /**
     * Проверяет года и сертификаты
     */
    public void checkListOfYearsAndCertificates() {
        List<WebElementFacade> years = checkYears;
        Assertions.assertThat(years.size())
                .as("Список годов должен быть больше 10, при проверке было: " + years.size())
                .isGreaterThan(10);

        for (WebElementFacade year : years) { // Проверяем для каждого года
            scrollTo(year);
            assertElementIsDisplayed(year,
                    "Год " + year.getText() + " не отображается");
            Assertions.assertThat(Integer.valueOf(year.getText())) // Проверяем, что он находится в диапазоне (2006 - наст.время)
                    .as("Значения для года находятся не в промежутке 2006 - " + LocalDate.now().getYear())
                    .isBetween(2006, LocalDate.now().getYear());

            clickOn(year); // Нажимаем на этот год

            Assertions.assertThat(year.getAttribute("class")) // Проверяем, что в атрибуте class есть значение active
                    .as("Год из списка не активен после выбора: " + year.getText())
                    .contains("active");

            List<WebElementFacade> licenses = licensePic; // Создаем массив из ссылок на картинки лицензий
            Assertions.assertThat(licenses.size()) // Проверяем, что есть хотя бы одна картинка на вкладке года
                    .as("На вкладке года " + year.getText() + " отсутствуют картинки лицензий и сертификатов")
                    .isPositive();
            for (WebElementFacade license : licenses) { // Для каждой картинки
                checkImageBlock(license,
                        "Картинки лицензий и сертификатов для года: " + year.getText());

                checkButton(license.find(buttonLink),
                        "Одна из кнопок 'Весь документ' на вкладке года: " + year.getText());
            }
        }
    }
}