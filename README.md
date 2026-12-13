# Praktikum PBO 2 Pertemuan 11
## Akses Database dengan JDBC

### 1. Screenshot Output Program

Berikut merupakan dokumentasi hasil pengujian program JDBC dan CRUD:

![Screenshot Output Program](./p11-jdbc-dasar/screenshot/output.png)

---

### 2. Jawaban Eksperimen Praktikum 6

**Eksperimen 1 – Menghentikan MySQL**

Ketika MySQL dihentikan melalui Laragon, kemudian program `UjiKoneksi.java` dijalankan, koneksi database gagal. Hal ini terjadi karena aplikasi Java tidak dapat menghubungi server MySQL yang sedang tidak aktif. Pesan yang muncul umumnya berupa `Communications link failure` atau koneksi ditolak.

**Eksperimen 2 – Mengganti Nama File Konfigurasi**

Ketika file `config.properties` diubah namanya menjadi `config.txt`, kemudian program `UjiKoneksi.java` dijalankan, terjadi `IllegalStateException` dengan pesan bahwa file `config.properties` tidak ditemukan.

Exception tersebut berasal dari method `bacaKonfigurasi()` pada class `KoneksiDatabase`, karena program memeriksa keberadaan file konfigurasi sebelum membaca isinya.

**Eksperimen 3 – Menggunakan Kode Buku yang Sudah Ada**

Ketika kode buku `PBO-101` diubah menjadi `PBO-001`, proses INSERT ditolak oleh MySQL karena kode `PBO-001` sudah digunakan oleh data buku lainnya.

Constraint yang bekerja adalah `UNIQUE` pada kolom `kode` tabel `buku`. Constraint tersebut memastikan setiap buku memiliki kode yang berbeda dan tidak boleh duplikat.

**Eksperimen 4 – Menghapus Parameter Pencarian**

Ketika baris kode `ps.setString(1, "%" + kata + "%")` dihapus dari method `cariJudul`, program mengalami `SQLException`.

Hal ini terjadi karena query SQL masih memiliki parameter `?`, tetapi parameter tersebut belum diberikan nilai. Akibatnya, MySQL Connector/J menolak eksekusi query karena parameter pertama belum diisi.

---

### 3. Deklarasi Penggunaan AI

Dalam pengerjaan Praktikum PBO 2 Pertemuan 11, saya menggunakan:

- **Nama AI:** ChatGPT
- **Penggunaan:** Membantu memahami instruksi modul praktikum, menjelaskan konsep JDBC dan koneksi database MySQL, membantu memperbaiki error kode Java, serta memahami SQL Injection.
