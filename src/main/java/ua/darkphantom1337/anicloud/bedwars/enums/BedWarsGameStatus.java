package ua.darkphantom1337.anicloud.bedwars.enums;

public enum BedWarsGameStatus {

    LOADING(""),
    ENABLING(""),
    LOADING_MAP(""),
    WAIT_PLAYERS(""),
    STARTING_WAIT_PLAYERS(""),
    STARTING(""),
    IN_THE_GAME(""),
    DEATHMATCH_START(""),
    DISABLING(""),
    RELOADING(""),
    DISABLED("");

    private String textStatus;

    BedWarsGameStatus(String textStatus) {
        this.textStatus = textStatus;
    }

    public String getTextStatus() {
        return textStatus;
    }

}
