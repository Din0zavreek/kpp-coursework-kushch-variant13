package ua.edu.nupp.kpp.server;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {
    private static String url;
    private static String user;
    private static String password;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Properties props = new Properties();
            try (InputStream is = DBUtil.class.getClassLoader().getResourceAsStream("db.properties")) {
                if (is != null) {
                    props.load(is);
                    url = props.getProperty("db.url");
                    user = props.getProperty("db.user");
                    password = props.getProperty("db.password");
                } else {
                    url = "jdbc:mysql://localhost:3306/hotel_requests?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
                    user = "root";
                    password = "";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}