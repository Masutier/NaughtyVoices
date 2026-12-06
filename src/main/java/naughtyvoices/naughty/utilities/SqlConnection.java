package naughtyvoices.naughty.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqlConnection {

    private static final String URL = "jdbc:mariadb://localhost:3306/naughty";
    private static final String USER = "gabriel";
    private static final String PASSWORD = "621gm848620";

    private SqlConnection() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}