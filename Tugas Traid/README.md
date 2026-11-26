NOTEPAD MINI
Tugas Thread dan Database pada Java
Nama: Veby Febrian Safitri
NIM: F1D02410025


1. Deskripsi Program
Notepad Mini adalah aplikasi desktop sederhana yang dibuat menggunakan Java Swing dan database MySQL. Aplikasi ini digunakan untuk mengelola catatan, mulai dari menambahkan catatan, melihat daftar catatan, mengubah catatan, hingga menghapus catatan.

Aplikasi menerapkan konsep CRUD (Create, Read, Update, Delete). Proses yang berhubungan dengan database dijalankan menggunakan Thread terpisah agar tampilan aplikasi tetap responsif.

2. Fitur Aplikasi
1. Tambah (Create): menyimpan catatan baru berdasarkan judul dan isi catatan.
2. Daftar (Read): menampilkan seluruh catatan yang tersimpan di database, termasuk ID, judul, dan isi.
3. Edit (Update): memperbarui judul dan isi catatan berdasarkan ID.
4. Hapus (Delete): menghapus catatan berdasarkan ID setelah pengguna memberikan konfirmasi.
3. Teknologi yang Digunakan
- Java
- Java Swing untuk tampilan GUI
- MySQL sebagai database
- JDBC untuk menghubungkan Java dengan MySQL
- MySQL Connector/J sebagai driver database
- Thread untuk menjalankan proses database di background
- SwingUtilities.invokeLater() untuk memperbarui tampilan GUI melalui Event Dispatch Thread

4. Struktur Folder Project
Tugas Traid/
├── .vscode/
│   └── settings.json
├── Assets/
│   ├── Daftar.png
│   ├── Edit.png
│   ├── Hapus.png
│   ├── Screenshot 2026-11-26 225133.png
│   └── Tambah.png
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── src/
│   ├── Catatan.java
│   ├── CatatanDAO.java
│   ├── DBConnection.java
│   └── NotepadMini.java
├── database.sql
└── README.md


5. Penjelasan Class
- DBConnection.java
  Mengatur koneksi aplikasi Java ke database MySQL. Konfigurasi koneksi yang digunakan pada project ini adalah database notepad_mini, username root, dan password kosong. Sesuaikan konfigurasi tersebut jika pengaturan MySQL di komputer berbeda.
- Catatan.java
  Merupakan model untuk merepresentasikan data catatan yang terdiri dari ID, judul, dan isi.
- CatatanDAO.java
  Menangani operasi database, yaitu menyimpan, menampilkan, mencari berdasarkan ID, mengubah, dan menghapus catatan. Operasi SQL menggunakan PreparedStatement, sedangkan hasil query dibaca menggunakan ResultSet.
- NotepadMini.java
  Merupakan class utama yang menampilkan GUI menggunakan Java Swing dan menangani tombol Tambah, Edit, Daftar, dan Hapus. Proses database dijalankan menggunakan Thread terpisah.


6. Penerapan Materi
1. Connection
   Digunakan untuk membuat koneksi antara aplikasi Java dan database MySQL melalui JDBC. Pengaturan koneksi terdapat pada DBConnection.java.
2. DAO (Data Access Object)
   Diterapkan pada class CatatanDAO.java untuk memisahkan proses pengolahan database dari kode tampilan aplikasi.
3. PreparedStatement
   Digunakan untuk menjalankan query SQL dengan parameter, misalnya saat menambahkan, mengubah, dan menghapus catatan berdasarkan ID.
4. Transaction
   Digunakan pada operasi tambah, edit, dan hapus dengan setAutoCommit(false), commit() untuk menyimpan perubahan, serta rollback() untuk membatalkan perubahan ketika terjadi kesalahan.
5. ResultSet
   Digunakan untuk membaca hasil query SELECT, khususnya saat menampilkan daftar catatan dan mencari catatan berdasarkan ID.
6. Thread
   Proses database dijalankan menggunakan new Thread() agar proses tersebut tidak menghambat GUI ketika sedang berlangsung.
7. SwingUtilities.invokeLater()
   Digunakan untuk memperbarui komponen GUI melalui Event Dispatch Thread setelah proses database di background selesai.
8. Event Handling
   Interaksi tombol ditangani menggunakan addActionListener(). Setiap tombol menjalankan fungsi CRUD yang sesuai.
9. Status Proses dan Disable Button
   Selama proses database berjalan, tombol dinonaktifkan sementara menggunakan setEnabled(false) dan label status menampilkan informasi proses. Setelah proses selesai, tombol diaktifkan kembali.

7. Database
Project menggunakan database bernama notepad_mini dengan tabel catatan. Struktur database dapat dibuat dengan menjalankan perintah SQL berikut melalui phpMyAdmin atau MySQL:
CREATE DATABASE IF NOT EXISTS notepad_mini;
USE notepad_mini;

CREATE TABLE IF NOT EXISTS catatan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    judul VARCHAR(255) NOT NULL,
    isi TEXT NOT NULL
);


8. Cara Menjalankan Program
1. Pastikan JDK, Visual Studio Code, dan MySQL sudah terpasang.
2. Jalankan MySQL melalui XAMPP.
3. Buka phpMyAdmin atau MySQL client, kemudian jalankan perintah SQL pada bagian Database di atas.
4. Pastikan file mysql-connector-j-26.10.0.jar berada di folder lib dan sudah terdeteksi sebagai Referenced Libraries di VS Code.
5. Buka src/DBConnection.java. Sesuaikan URL, username, dan password apabila konfigurasi MySQL berbeda.
6. Buka project melalui Visual Studio Code.
7. Jalankan file src/NotepadMini.java.

9. Dokumentasi Aplikasi
Screenshot aplikasi disimpan di folder Assets pada project. Gambar berikut memperlihatkan tampilan utama dan pengujian fitur CRUD.


A. Fitur Tambah
![Fitur Tambah](Assets/Tambah.png)
B. Fitur Daftar
![Fitur Daftar](Assets/Daftar.png)
C. Fitur Edit
![Fitur Edit](Assets/Edit.png)
D. Fitur Hapus
![Fitur Hapus](Assets/Hapus.png)

10. Kesimpulan
Aplikasi Notepad Mini menerapkan pengelolaan data menggunakan konsep CRUD dengan Java Swing dan MySQL. Penggunaan JDBC dan DAO membantu memisahkan koneksi serta proses pengolahan database dari tampilan aplikasi. PreparedStatement, ResultSet, dan transaksi digunakan dalam pengelolaan data. Selain itu, Thread dan SwingUtilities.invokeLater() diterapkan agar proses database dapat berjalan di background dan pembaruan GUI dilakukan melalui Event Dispatch Thread.