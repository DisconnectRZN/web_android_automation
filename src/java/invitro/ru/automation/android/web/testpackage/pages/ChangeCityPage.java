package invitro.ru.automation.android.web.testpackage.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.assertj.core.api.Assertions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.ArrayList;
import java.util.List;

public class ChangeCityPage extends MobilePage {

//--------------------------------------------------- Локаторы -------------------------------------------------------//

    /**
     * Текст 'Вы находитесь в городе'
     */
    @FindBy(xpath = "//span[@class='city__change-label--mob']")
    private WebElementFacade cityChangeAppletText;

    /**
     * Кнопка 'Да, верно'
     */
    @FindBy(xpath = "//button[contains(@class, 'btn btn--narrow city__confirm-btn')]")
    private WebElementFacade yesButton;

    /**
     * Кнопка 'Выбрать другой'
     */
    private final By changeOtherCityButtonLocator = By.xpath("//a[contains(@class, 'btn btn--narrow btn--empty city__change-btn')]");

    /**
     * Выбранный город (указывается в верхнем хеадер-меню)
     */
    private final By selectedCityLocator = By.xpath("//div[@class='city__label']");

    /**
     * Выбранный город (указывается в верхнем хеадер-меню)
     */
    private final By selectedCityRegionalLocator = By.xpath("//span[contains(@class,'city__name')]");

    /**
     * Кнопка 'Закрыть'
     */
    @FindBy(xpath = "//div[contains(@class, 'close-popup')]")
    private WebElementFacade closePopupButton;

    /**
     * Кнопка 'Крупные города'
     */
    @FindBy(xpath = "//a[contains(@class,'letter-tab big-cities')]")
    private WebElementFacade bigCityButton;

    /**
     * Кнопка 'Страны'
     */
    @FindBy(xpath = "//div[contains(@class,'change-city-tab tab-countries')]")
    private WebElementFacade countriesButton;

    /**
     * Список городов на выбранную букву
     */
    @FindBys({@FindBy(xpath = "//div[@class='select-basket-city-cities open']//div[@class='select-basket-city-column mobile']/a[@class='select-basket-city-item']")})
    private List<WebElementFacade> allActiveCity;

    /**
     * Блок с городами на выбранную букву
     */
    @FindBy(xpath = "//div[@class='select-basket-city-cities open']")
    private WebElementFacade cityList;

    /**
     * Буквы в списке городов
     */
    @FindBys({@FindBy(xpath = "//a[@class='letter-tab']")})
    private List<WebElementFacade> allCitiesLetters;

    /**
     * Список стран
     */
    @FindBys({@FindBy(xpath = "//a[contains(@class,'change-city-countries__link')]")})
    private List<WebElementFacade> allCountries;

    /**
     * Строка поиска
     */
    @FindBy(xpath = "//input[contains(@class, 'change-city-search-input')]")
    private WebElementFacade searchInput;

    /**
     * Результаты поиска
     */
    @FindBys({@FindBy(xpath = "//div[contains(@id, 'eac-container-select-basket-city-input')]/ul/li")})
    private List<WebElementFacade> resultSearch;

//------------------------------------------------ Исполняемый код ---------------------------------------------------//

    /**
     * Нажать на город для отображения плашки с предложением изменить его
     */
    public void pressChangeCity() {
        closeNotification();
        final WebElementFacade selectedCity = find(selectedCityLocator);
        if(!find(changeOtherCityButtonLocator).isDisplayed()) {
            selectedCity.click();
        }
    }

    /**
     * Проверка текста 'Вы находитесь в городе'
     */
    public void checkYouAreInTheCity() {
        assertElementIsDisplayed(cityChangeAppletText,
                "Текст не отображается");
        Assertions.assertThat(normalize(cityChangeAppletText.getText()))
                .as("Текст не соответствует ожидаемому")
                .isEqualTo("Ваш город:");
    }

    /**
     * Проверка кнопки 'Да, верно'
     */
    public void checkButtonYes() {
        checkButton(yesButton,
                "Кнопка 'Да, верно'");
        clickOn(yesButton);
    }

    /**
     * Проверка кнопки 'Выбрать другой'
     */
    public void clickButtonChangeCity() {
        WebElementFacade changeOtherCityButton = find(changeOtherCityButtonLocator);
        checkButton(changeOtherCityButton,
                "Кнопка 'Выбрать другой'");
        clickOn(changeOtherCityButton);
    }

    /**
     * Проверка отображения поисковой строки
     */
    public void checkSearchInput() {
        assertElementIsDisplayed(searchInput,
                "Поисковая строка не отображается");
    }

    /**
     * Проверка наличия кнопки 'Страны'
     */
    public void checkCountiesButton() {
        checkButton(countriesButton,
                "Кнопка 'Страны'");
    }

    /**
     * Проверка кнопки 'Крупные города' и список городов
     */
    public void checkBigCities() {
        checkButton(bigCityButton,
                "Кнопка 'Крупные города'");
        if (!bigCityButton.getAttribute("class").contains("active")) {
            clickOn(bigCityButton);
//            waitABit(2000);
        }
        Assertions.assertThat(allActiveCity.size()).as("Список крупных городов не отображается")
                .isPositive();
    }

    /**
     * Проверка всех кнопок с буквами и блок с городами
     */
    public void checkAlphabet() {
        Assertions.assertThat(allCitiesLetters.size()).as("Кнопки с буквами не отображаются")
                .isPositive();
        for (WebElementFacade letterElement : allCitiesLetters) {
            clickOn(letterElement);
            assertElementIsDisplayed(cityList,
                    "Блок с городами не отображается на выбранную букву: " + letterElement.getText());
        }
    }

    /**
     * Клик по выбранной букве
     *
     * @param cityChar Буква, по которой необходимо кликнуть
     */
    public void clickOnChar(String cityChar) {
        for (WebElementFacade letterElement : allCitiesLetters) {
            if (normalize(letterElement.getText()).equals(cityChar)) {
                clickOn(letterElement);
//                waitABit(2000);
                return;
            }
        }
        Assert.fail("В списке городов не найдена буква " + cityChar);
    }

    /**
     * Проверка кнопки закрытия поп-апа 'Выбор города'
     */
    public void checkCloseButton() {
        assertElementIsDisplayed(closePopupButton,
                "Кнопка Закрыть окно не отображается");
    }

    /**
     * Проверка заданного списка города
     */
    public List<String> getActiveCities() {
        List<String> cities = new ArrayList<>();
        Assertions.assertThat(allActiveCity.size())
                .as("Список городов не отображается")
                .isPositive();
        for (WebElementFacade cityElement : allActiveCity) {
            cities.add(normalize(cityElement.getText()));
        }
        return cities;
    }

    /**
     * Проверка заданного списка стран
     */
    public List<String> getActiveCountries() {
        List<String> countries = new ArrayList<>();
        Assertions.assertThat(allCountries.size())
                .as("Список стран не отображается")
                .isPositive();
        for (WebElementFacade countryElement : allCountries) {
            countries.add(normalize(countryElement.getText()));
        }
        return countries;
    }

    /**
     * Клик по кнопке 'Страны'
     */
    public void clickCountriesButton() {
        assertElementIsDisplayed(countriesButton,
                "Кнопка 'Страны' не отображается");
        clickOn(countriesButton);
    }

    /**
     * Выбор заданной страны
     */
    public void changeCountry(String country) {
        Assertions.assertThat(allCountries.size())
                .as("Список стран не отображается")
                .isPositive();
        for (WebElementFacade countryElement : allCountries) {
            if (normalize(countryElement.getText()).equals(country)) {
                clickOn(countryElement);
                waitForLoadStarted();
                waitForLoadCompleted();
                return;
            }
        }
        Assertions.fail("Страна %s не найдена", country);
    }

    /**
     * Ввод название города в поисковую строку
     */
    public void inputCity(String city) {
        assertElementIsDisplayed(searchInput,
                "Поисковая строка не отображается");
        searchInput.sendKeys(city);
//        waitABit(5000);
    }


    /**
     * Клик по найденному с списке городов
     *
     * @param city Город, указанный в поисковой строке
     */
    public void clickFoundCity(String city) {
        Assertions.assertThat(resultSearch.size())
                .as("Список городов не отображается")
                .isPositive();
        for (WebElementFacade cityElement : resultSearch) {
            if (normalize(cityElement.getText()).equals(city)) {
                specialJSClick(cityElement);
                waitForLoadStarted();
                waitForLoadCompleted();
//                waitABit(5000);
                return;
            }
        }
        Assert.fail("В списке городов не найден город: " + city);
    }

    /**
     * Выбор города из списка крупных городов
     *
     * @param city Название города
     */
    public void selectLargeCity(String city) {
        assertElementIsDisplayed(bigCityButton,
                "Кнопка 'Крупные города' не отображается");
        if (!bigCityButton.getAttribute("class").contains("active")) {
            clickOn(bigCityButton);
//            waitABit(2000);
        }
        selectActiveCity(city);
    }

    /**
     * Клик по выбранному городу
     *
     * @param city Название города
     */
    public void selectActiveCity(String city) {
        Assertions.assertThat(allActiveCity.size())
                .as("Список городов не отображается")
                .isPositive();

        for (WebElementFacade cityElement : allActiveCity) {
            if (normalize(cityElement.getText()).equals(city)) {
                clickOn(cityElement);
//                waitABit(2000);
                return;
            }
        }
        Assert.fail("В списке городов не найден город: " + city);
    }

    /**
     * Проверка выбранного города
     *
     * @param city город, который сравнивается с тем, что отображается на сайте
     */
    public void checkCity(String city) {
        checkDisplayedCity(city, selectedCityLocator);
    }

    /**
     * Проверка выбранного города
     *
     * @param city город, который сравнивается с тем, что отображается на сайте
     */
    public void checkRegionalCity(String city) {
        checkDisplayedCity(city, selectedCityRegionalLocator);
    }

    private void checkDisplayedCity(String city, By selectedCityLocator) {
        final WebElementFacade selectedCity = find(selectedCityLocator);
        scrollTo(selectedCity);
        Assertions.assertThat(normalize(element(selectedCity).getText()))
                .as("При переходе в раздел поменялся город")
                .isEqualTo(city);
    }
}