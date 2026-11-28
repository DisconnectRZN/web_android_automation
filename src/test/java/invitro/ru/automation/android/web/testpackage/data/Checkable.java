package invitro.ru.automation.android.web.testpackage.data;

import net.serenitybdd.core.pages.WebElementFacade;

public interface Checkable {
    void check(WebElementFacade element, String message);
}
