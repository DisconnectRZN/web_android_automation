package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class NewsPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//
    /**
     * Блок с новостями (карусель)
     */
    @FindBy(xpath = "//section[contains(@class,'side-slider--news-lg')]")
    private WebElementFacade activityNewsBlock;

    /**
     * Заголовок 'Новости'
     */
    private final By titleNewsBlock = By.xpath(".//h2");

    /**
     * Каждая новость в блоке с новостями (карусель)
     */
    @FindBys({@FindBy(xpath = "//div[contains(@class,'side-slider__item--news')]")})
    private List<WebElementFacade> allNews;

    /**
     * Дата в новости (карусель)
     */
    private final By newsDate = By.xpath(".//div[contains(@class,'side-slider__date')]");

    /**
     * Заголовок в новости (карусель)
     */
    private final By newsTitle = By.xpath(".//a[contains(@class,'side-slider__title')]");

    /**
     * Краткое описание новости (карусель)
     */
    private final By newsText = By.xpath(".//p[text() or contains(@style,'text-align: justify')]");

    /**
     * Кнопка "Подробнее" у каждой новости (карусель)
     */
    private final By newsButton = By.xpath(".//a[contains(@class,'side-slider__link')]");

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Проверка блока "Новости"
     */
    public void checkNewsBlock() {
        scrollTo(activityNewsBlock);
        checkTextBlock(activityNewsBlock.find(titleNewsBlock),
                "Заголовок 'Новости'");

        for (WebElementFacade news : allNews) {
            checkBlockNews(news);
        }
    }

    /**
     * Проверка одной новости в блоке
     * @param news новость в блоке
     */
    public void checkBlockNews(WebElementFacade news) {
        final WebElementFacade date = news.find(newsDate);
        scrollTo(date);
        checkTextBlock(date,
                "Дата новости");
        checkButton(news.find(newsTitle),
                "Заголовок новости");
        checkTextBlock(news.find(newsText),
                "Краткий текст новости");
        checkButton(news.find(newsButton),
                "Кнопка 'Подробнее' у новости");
    }
}
