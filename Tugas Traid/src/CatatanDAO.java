import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CatatanDAO {

    public void simpan(String judul, String isi) throws SQLException {
        String sql = "INSERT INTO catatan (judul, isi) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, judul);
                ps.setString(2, isi);
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Catatan> tampilkanSemua() throws SQLException {
        List<Catatan> daftar = new ArrayList<>();
        String sql = "SELECT id, judul, isi FROM catatan ORDER BY id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Catatan(
                        rs.getInt("id"),
                        rs.getString("judul"),
                        rs.getString("isi")
                ));
            }
        }

        return daftar;
    }

    public Catatan cariById(int id) throws SQLException {
        String sql = "SELECT id, judul, isi FROM catatan WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Catatan(
                            rs.getInt("id"),
                            rs.getString("judul"),
                            rs.getString("isi")
                    );
                }
            }
        }

        return null;
    }

    public boolean ubah(int id, String judul, String isi) throws SQLException {
        String sql = "UPDATE catatan SET judul = ?, isi = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, judul);
                ps.setString(2, isi);
                ps.setInt(3, id);

                int jumlah = ps.executeUpdate();
                conn.commit();
                return jumlah > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public boolean hapus(int id) throws SQLException {
        String sql = "DELETE FROM catatan WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);

                int jumlah = ps.executeUpdate();
                conn.commit();
                return jumlah > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
