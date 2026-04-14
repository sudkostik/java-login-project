
package app;

import java.sql.*;

public class Database {

    public static Connection connect() {
        Connection conn = null;
        try {
            String url = "jdbc:sqlite:users.db";
            conn = DriverManager.getConnection(url);
            System.out.println("Veritabanına bağlanıldı.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }

    public static void createNewTable() {
        String url = "jdbc:sqlite:users.db";
        String sql = "CREATE TABLE IF NOT EXISTS users (\n"
                   + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                   + " username TEXT NOT NULL UNIQUE,\n"
                   + " password TEXT NOT NULL\n"
                   + ");";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tablo oluşturuldu.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

	public static Connection connect1() {
		// TODO Auto-generated method stub
		return null;
	}

	public static void initilaze() {
		// TODO Auto-generated method stub
		
	}

	
	
}
