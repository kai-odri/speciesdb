package speciesapp.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/species"; // im using mariadb but this should work for both
    private static final String USER = "species"; //usr
    private static final String PASS = "species"; //pass

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS); // global access
    }
}

