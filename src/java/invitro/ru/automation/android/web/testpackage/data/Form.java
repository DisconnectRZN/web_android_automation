package invitro.ru.automation.android.web.testpackage.data;

import org.openqa.selenium.By;

import java.util.HashMap;
import java.util.Map;

/**
 * Перечисление форм с их xpath'ами
 */
public enum Form {
    /**
     * Форма записи на странице 'Комплексные обследования'
     */
    DOCTOR_APPOINTMENT(By.xpath("//div[contains(@class, 'scroll-wrapper')]//form[@id='doctorAppointmentPersonal']"),
            "Запись к врачу"),

    /**
     * Форма заказа звонка для выезда на дом
     */
    VND(By.xpath("//form[@name='SIMPLE_FORM_3']"), "Заказать звонок выезда на дом"),

    /**
     * Форма обратной связи
     */
    FEEDBACK(By.xpath("//form[@id='feedback']"), "Обратная связь"),

    /**
     * Форма 'Вопрос от врача'
     */
    ASK_QUESTION_DOC(By.xpath("//form[contains(@id,'requestAsk')]"), "Вопрос от врача"),

    /**
     * Форма заполнения данных заказа в корзине
     */
    BASKET_VND(By.xpath("//div[@class='basket-info__block basket-info__form open']"), "Выезд на дом"),

    /**
     * Форма 'Антитела на COVID-19' на странице Корпоративным клиентам
     */
    ANTIBODY_COVID(By.xpath("//form[@name='ANTIBODY_COVID']"), "Антитела на COVID-19"),

    /**
     * Форма 'Отправить заявку' и 'Перезвонить' на странице 'Корпоративным клиентам'
     */
    CORPORATE_CLIENT(By.xpath("//div[@class='popup-block popup-block--pb70']/form"), "Перезвонить корпоративному клиенту"),

    /**
     * Форма 'Отправить заявку' на странице 'Немедицинским организациям'
     */
    NON_MEDICAL(By.xpath("//div[contains(@class, 'pb70 popupNonMedicalRequest')]//form[@name='SIMPLE_FORM_6']"), "Отправить заявку немед организации"),

    /**
     * Верхняя форма на странице Санэпидаудит
     */
    SANAUDIT_TOP(By.xpath("//form[contains(@class,'form ign-rec3 form__row js-ajax_form')]"), "Нужна консультация?"),

    /**
     * Средняя форма на странице Санэпидаудит
     */
    SANAUDIT_MIDDLE(By.xpath("(//div[contains(@class,'consultation')]//form[contains(@class,'form')])[1]"), "Комплексный подход"),

    /**
     * Нижняя форма на странице Санэпидаудит
     */
    SANAUDIT_BOTTOM(By.xpath("(//div[contains(@class,'consultation')]//form[contains(@class,'form')])[2]"), "Оставьте заявку"),

    /**
     * Верхняя форма на странице 'Обучение сотрудников'
     */
    EMPLOYEE_STUDY_TOP(By.xpath("//div[@class='service-home-about']//form[@name='SIMPLE_FORM_8']"), "Нужна консультация? На странице 'Обучение сотрудников'"),

    PRODUCTION_CONTROL_TOP(By.xpath("//form[@name='SIMPLE_FORM_8']"), "Нужна консультация? На странице 'Производственный контроль'"),

    /**
     * Форма записи на странице 'Комплексные обследования'
     */
    CHECKUP_SIGN_UP(By.xpath("//form[@id='requestCheckup']"), "Записаться на комплексное обследование"),

    /**
     * Форма записи на странице 'Медицинские услуги'
     */
    SERVICE_SIGN_UP(By.xpath("//form[contains(@name, 'SIMPLE_FORM_13')]"), "Запись на услугу"),

    /**
     * Форма подключения тарифа на странице 'ПРОВЕРЕНО INVITRO'
     */
    CONNECT_PROMO(By.xpath("//form[contains(@id,'popupFormConnectPromo')]"), "Подключить тариф"),

    /**
     * Форма 'Социальный кэшбек'
     */
    SOCIAL_CASHBACK(By.xpath("//form[@name='SOCIAL_CASHBACK']"),"Заявка на соц. кэшбек"),

    /**
     * Форма 'Социальный кэшбек'
     */
    SEND_REQUEST(By.xpath("//form[@id='requestForm']"),"Оставить заявку");

    /**
     * Путь к форме на странице
     */
    private final By xpath;

    private final static Map<String, Form> map = new HashMap<>();

    /**
     * Синоним элемента для cucumber'а
     */
    private final String value;

    static {
        for (Form form : Form.values()) {
            map.put(form.value, form);
        }
    }

    Form(By xpath, String value) {
        this.xpath = xpath;
        this.value = value;
    }

    /**
     * Получить путь к форме на странице
     *
     * @return Путь к форме на странице
     */
    public By getXpath() {
        return xpath;
    }

    /**
     * Переводит из русского синонима в элемент перечисления
     *
     * @param value Русский синоним.
     * @return Элемент перечисления
     */
    public static Form valueOfStr(String value) {
        return map.get(value);
    }
}
