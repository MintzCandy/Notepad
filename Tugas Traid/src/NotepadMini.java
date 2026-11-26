import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class NotepadMini extends JFrame {

    private final JTextField txtId = new JTextField();
    private final JTextField txtJudul = new JTextField();
    private final JTextArea txtIsi = new JTextArea();
    private final JLabel lblStatus = new JLabel("Siap digunakan.");

    private final JButton btnTambah = new JButton("Tambah");
    private final JButton btnEdit = new JButton("Edit");
    private final JButton btnDaftar = new JButton("Daftar");
    private final JButton btnHapus = new JButton("Hapus");

    private final CatatanDAO dao = new CatatanDAO();

    public NotepadMini() {
        setTitle("Notepad Mini - CRUD");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel utama = new JPanel(new BorderLayout(10, 10));
        utama.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(utama);

        JLabel judulAplikasi = new JLabel("NOTEPAD MINI", SwingConstants.CENTER);
        judulAplikasi.setFont(new Font("Georgia", Font.BOLD, 22));
        utama.add(judulAplikasi, BorderLayout.NORTH);

        JPanel form = new JPanel(new BorderLayout(8, 8));

        JPanel input = new JPanel(new GridLayout(2, 2, 8, 8));
        input.add(new JLabel("ID Catatan (untuk Edit/Hapus):"));
        input.add(txtId);
        input.add(new JLabel("Judul:"));
        input.add(txtJudul);

        txtIsi.setFont(new Font("Georgia", Font.PLAIN, 14));
        txtIsi.setLineWrap(true);
        txtIsi.setWrapStyleWord(true);

        form.add(input, BorderLayout.NORTH);
        form.add(new JScrollPane(txtIsi), BorderLayout.CENTER);
        utama.add(form, BorderLayout.CENTER);

        JPanel tombol = new JPanel(new GridLayout(1, 4, 8, 8));
        tombol.add(btnTambah);
        tombol.add(btnEdit);
        tombol.add(btnDaftar);
        tombol.add(btnHapus);

        JPanel bawah = new JPanel(new BorderLayout(5, 5));
        bawah.add(tombol, BorderLayout.CENTER);
        bawah.add(lblStatus, BorderLayout.SOUTH);
        utama.add(bawah, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahCatatan());
        btnEdit.addActionListener(e -> editCatatan());
        btnDaftar.addActionListener(e -> daftarCatatan());
        btnHapus.addActionListener(e -> hapusCatatan());

        setVisible(true);
    }

    private int ambilId() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            if (id <= 0) throw new NumberFormatException();
            return id;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan ID berupa angka yang benar.");
            return -1;
        }
    }

    private void aturTombol(boolean aktif) {
        btnTambah.setEnabled(aktif);
        btnEdit.setEnabled(aktif);
        btnDaftar.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
    }

    private void tambahCatatan() {
        String judul = txtJudul.getText().trim();
        String isi = txtIsi.getText().trim();

        if (judul.isEmpty() || isi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul dan isi catatan harus diisi.");
            return;
        }

        aturTombol(false);
        lblStatus.setText("Menyimpan data...");

        new Thread(() -> {
            try {
                dao.simpan(judul, isi);
                SwingUtilities.invokeLater(() -> {
                    aturTombol(true);
                    lblStatus.setText("Catatan berhasil ditambahkan.");
                    JOptionPane.showMessageDialog(this, "Catatan berhasil ditambahkan.");
                    bersihkanForm();
                });
            } catch (SQLException e) {
                tampilkanError("Gagal menambahkan catatan", e);
            }
        }).start();
    }

    private void daftarCatatan() {
        aturTombol(false);
        lblStatus.setText("Mengambil daftar catatan...");

        new Thread(() -> {
            try {
                List<Catatan> daftar = dao.tampilkanSemua();
                SwingUtilities.invokeLater(() -> {
                    aturTombol(true);
                    lblStatus.setText("Daftar catatan ditampilkan.");
                    if (daftar.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Belum ada catatan.");
                        return;
                    }

                    StringBuilder hasil = new StringBuilder();
                    for (Catatan c : daftar) {
                        hasil.append("ID: ").append(c.getId())
                             .append("\nJudul: ").append(c.getJudul())
                             .append("\nIsi: ").append(c.getIsi())
                             .append("\n\n--------------------------\n\n");
                    }

                    JTextArea areaHasil = new JTextArea(hasil.toString(), 18, 45);
                    areaHasil.setEditable(false);
                    areaHasil.setLineWrap(true);
                    areaHasil.setWrapStyleWord(true);
                    JOptionPane.showMessageDialog(
                        this, new JScrollPane(areaHasil),
                        "Daftar Catatan", JOptionPane.INFORMATION_MESSAGE
                    );
                });
            } catch (SQLException e) {
                tampilkanError("Gagal menampilkan daftar catatan", e);
            }
        }).start();
    }

    private void editCatatan() {
        int id = ambilId();
        if (id == -1) return;

        String judul = txtJudul.getText().trim();
        String isi = txtIsi.getText().trim();
        if (judul.isEmpty() || isi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Isi ID, judul, dan catatan yang akan diperbarui.");
            return;
        }

        aturTombol(false);
        lblStatus.setText("Memperbarui catatan...");

        new Thread(() -> {
            try {
                boolean berhasil = dao.ubah(id, judul, isi);
                SwingUtilities.invokeLater(() -> {
                    aturTombol(true);
                    lblStatus.setText(berhasil ? "Catatan berhasil diedit." : "ID catatan tidak ditemukan.");
                    JOptionPane.showMessageDialog(this,
                        berhasil ? "Catatan berhasil diperbarui." : "ID catatan tidak ditemukan.");
                    if (berhasil) bersihkanForm();
                });
            } catch (SQLException e) {
                tampilkanError("Gagal mengedit catatan", e);
            }
        }).start();
    }

    private void hapusCatatan() {
        int id = ambilId();
        if (id == -1) return;

        int konfirmasi = JOptionPane.showConfirmDialog(
            this, "Yakin ingin menghapus catatan dengan ID " + id + "?",
            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION
        );
        if (konfirmasi != JOptionPane.YES_OPTION) return;

        aturTombol(false);
        lblStatus.setText("Menghapus catatan...");

        new Thread(() -> {
            try {
                boolean berhasil = dao.hapus(id);
                SwingUtilities.invokeLater(() -> {
                    aturTombol(true);
                    lblStatus.setText(berhasil ? "Catatan berhasil dihapus." : "ID catatan tidak ditemukan.");
                    JOptionPane.showMessageDialog(this,
                        berhasil ? "Catatan berhasil dihapus." : "ID catatan tidak ditemukan.");
                    if (berhasil) bersihkanForm();
                });
            } catch (SQLException e) {
                tampilkanError("Gagal menghapus catatan", e);
            }
        }).start();
    }

    private void tampilkanError(String pesan, SQLException e) {
        SwingUtilities.invokeLater(() -> {
            aturTombol(true);
            lblStatus.setText(pesan);
            JOptionPane.showMessageDialog(this,
                pesan + "\n" + e.getMessage(),
                "Kesalahan Database", JOptionPane.ERROR_MESSAGE);
        });
    }

    private void bersihkanForm() {
        txtId.setText("");
        txtJudul.setText("");
        txtIsi.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NotepadMini::new);
    }
}
