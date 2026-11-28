package invitro.ru.automation.android.web.testpackage.data;

import java.util.List;

public class SavedData {

    List<String> prevoriusSideMenu;

    String sideMenuOpenElement;

    boolean hasEvents = true;

    public List<String> getPreviousSideMenu() {
        return prevoriusSideMenu;
    }

    public void setPreviousSideMenu(List<String> prevoriusSideMenu) {
        this.prevoriusSideMenu = prevoriusSideMenu;
    }

    public String getSideMenuOpenElement() {
        return sideMenuOpenElement;
    }

    public void setSideMenuOpenElement(String sideMenuOpenElement) {
        this.sideMenuOpenElement = sideMenuOpenElement;
    }

    public static String nameDoctor;

    public boolean isHasEvents() {
        return hasEvents;
    }

    public void setHasEvents(boolean hasEvents) {
        this.hasEvents = hasEvents;
    }
}
