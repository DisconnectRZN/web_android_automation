package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;

public class ClinicalResearchesPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Блок всего текста страницы
     */
    private final By pageTextLocator = By.xpath("//div[@class='content__inner']/*"); //

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка наличия блока с текстом статьи на странице
     */
    public void checkTextBlock() {
        checkTextBlock(find(pageTextLocator),
                "Текст страницы");
    }
}