package ua.darkphantom1337.anicloud.bedwars.menu;

import ua.darkphantom1337.anicloud.bedwars.menu.patterns.SelectTeamMenuPattern;

public enum MenuID {

    SELECT_TEAM_MENU(SelectTeamMenuPattern.class);

    private Class menuClass;

    MenuID(Class menuClass){
        this.menuClass = menuClass;
    }

    public Class getMenuPatternClass(){
        return menuClass;
    }

}
