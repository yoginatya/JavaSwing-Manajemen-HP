package DatabaseAkses;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Crud {

    // READ: mengambil semua data atau mencari berdasarkan kode/nama hp.
    public List<Hp> findAll(String keyword) throws SQLException {
        String sql = "SELECT kode_hp, nama_hp, harga FROM hp " +
                     "WHERE kode_hp LIKE ? OR nama_hp LIKE ? ORDER BY kode_hp";
        List<Hp> data = new ArrayList<>();

        // try-with-resources menutup koneksi, statement, dan result set otomatis.
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // Tanda % memungkinkan pencarian sebagian teks.
            String key = "%" + keyword.trim() + "%";
            ps.setString(1, key);
            ps.setString(2, key);

            // executeQuery digunakan untuk SELECT karena hasilnya berupa ResultSet.
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // Setiap record hasil query diubah menjadi objek Hp.
                    data.add(new Hp(rs.getString("kode_hp"),
                            rs.getString("nama_hp"), rs.getLong("harga")));
                }
            }
        }
        return data;
    }

    // CREATE: menambahkan satu data hp baru.
    public void insert(Hp hp) throws SQLException {
        String sql = "INSERT INTO hp (kode_hp, nama_hp, harga) VALUES (?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            // Mengisi tanda ? dengan nilai dari objek Hp.
            ps.setString(1, hp.getKode());
            ps.setString(2, hp.getNama());
            ps.setLong(3, hp.getHarga());
            ps.executeUpdate(); // executeUpdate dipakai untuk INSERT/UPDATE/DELETE.
        }
    }

    // UPDATE: mengubah nama dan harga berdasarkan kode HP.
    public void update(Hp hp) throws SQLException {
        String sql = "UPDATE hp SET nama_hp = ?, harga = ? WHERE kode_hp = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, hp.getNama());
            ps.setLong(2, hp.getHarga());
            ps.setString(3, hp.getKode());

            // Jika 0 baris berubah, berarti kode HP tidak ditemukan.
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data dengan kode tersebut tidak ditemukan.");
            }
        }
    }

    // DELETE: menghapus data berdasarkan kode HP sebagai primary key.
    public void delete(String kode) throws SQLException {
        String sql = "DELETE FROM hp WHERE kode_hp = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data dengan kode tersebut tidak ditemukan.");
            }
        }
    }

    // Menghitung jumlah seluruh record untuk label jumlah data pada GUI.
    public int count() throws SQLException {
        try (Connection c = Koneksi.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM hp")) {
            rs.next();
            return rs.getInt(1);
        }
    }
}
