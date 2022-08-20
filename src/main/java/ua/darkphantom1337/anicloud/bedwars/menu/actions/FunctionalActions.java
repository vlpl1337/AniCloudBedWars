package ua.darkphantom1337.anicloud.bedwars.menu.actions;

public enum FunctionalActions {

    CLOSE_INVENTORY(""),
    BACK_TO_HUB("/hub"),
    RUN_COMMAND("/"),
    JOIN_TO_TEAM("TeamName"),
    QUIT_FROM_TEAM("TeamName");

    private String description;

    FunctionalActions(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

}
