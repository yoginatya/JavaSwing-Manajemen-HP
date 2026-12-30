package DatabaseAkses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public final class Koneksi {

    // URL menunjukkan alamat server MySQL, port, dan nama database.
    // DB_URL dapat diganti melalui environment variable jika diperlukan.
    private static final String URL =
            System.getenv().getOrDefault("DB_URL","jdbc:mysql://localhost:3306/db_hp");

    // Username dan password mengikuti konfigurasi MySQL di komputer masing-masing.
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "");

    // Constructor dibuat private agar class ini digunakan melalui method static.
    private Koneksi() {}

    // Membuka koneksi dan mengembalikan objek Connection untuk digunakan DAO.
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
