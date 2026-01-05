package service;

import java.sql.SQLOutput;

public interface Commands {

    String EXIT = "0";
    String ADD_UPDATE_DELETE_DISHES = "1";
    String ADD_SHOW_CUSTOMERS = "2";
    String GREAT_NEW_ORDER = "3";
    String ADD_DISHES_TO_ORDER = "4";
    String SHOW_ALL_ORDERS= "5";
    String SHOW_CUSTUMER_ORDER_HISTORY  ="6";
    String SHOW_ORDER_DETAILS = "7";
    String CHANGE_ORDER_STATUS  = "8";
    String CALCULATE_ORDER_TOTAL_PRICE  ="9";
    String SHOW_MENU_BY_CATEGORY="10";

    static  void printCommands() {
        System.out.println("Please input " + EXIT + "for EXIT");
        System.out.println("Please input" + ADD_UPDATE_DELETE_DISHES + " for  ADD UPDATE_DELETE_DISHES");
        System.out.println("Please input" + ADD_SHOW_CUSTOMERS + "for  ADD SHOW CUSTUMERS");
        System.out.println("Please input" + GREAT_NEW_ORDER + "for GREAT NEW ORDER");
        System.out.println("Please input" +ADD_DISHES_TO_ORDER+ "for  ADD DISHES TO ORDER");
        System.out.println("Please input" +SHOW_ALL_ORDERS + "for SHOW ALL ORDERS");
        System.out.println("Please input" + SHOW_CUSTUMER_ORDER_HISTORY+ " for SHOW CUSTUMER ORDER HISTORY");
        System.out.println("Please input" + SHOW_ORDER_DETAILS+"for  SHOW ORDER DETALIS");
        System.out.println("Please input" + CHANGE_ORDER_STATUS +"for CHANGE ORDER STATUS");
        System.out.println("Please input" + CALCULATE_ORDER_TOTAL_PRICE +" for CALCULATE ORDER TOTAL PRICE");
        System.out.println("Please input"+ SHOW_MENU_BY_CATEGORY+"for SHOW MENU BY CATEGORY");
    }
    }




