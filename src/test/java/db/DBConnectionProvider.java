package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionProvider {
    private static DBConnectionProvider instance = new DBConnectionProvider();
    private Connection connectione;

    private final String URL = "jdbc:mysql://localhost:3306/restaurant_order_system ";
    private final String USER = "root";
    private final String PASSWORD = "root";


    private DBConnectionProvider() {
        try {
            Class.forName("com.msql.cj.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static DBConnectionProvider getInstance() {
        return instance;
    }





    public Connection getConnection() {
        try {
            if(connectione==null || connectione.isClosed()) {
                connectione = DriverManager.getConnection(URL, USER, PASSWORD );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connectione;
    }
}



