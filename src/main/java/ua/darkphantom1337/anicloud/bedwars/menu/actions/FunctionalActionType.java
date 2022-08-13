package ua.darkphantom1337.anicloud.bedwars.menu.actions;

public enum FunctionalActionType {

    OPEN_NEW_MENU, RUN_OTHER_ACTION;

    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
