# P10 – Class Diagram dan Struktur Proyek MVC

## Identitas Proyek

- Nama Aplikasi: SiPerpus – Data Buku
- Mata Kuliah: Pemrograman Berbasis Objek 2
- Nama: Gusti Muhammad Abdul Ghani
- NPM: 2410010188
- Kelas: 5A TI Reg BJM

## Deskripsi

Aplikasi SiPerpus merupakan aplikasi pengelolaan data buku menggunakan Java Swing dengan pola MVC (Model, View, Controller) dan DAO (Data Access Object). Aplikasi memiliki fitur menampilkan, menambahkan, mengubah, menghapus, dan mencari data buku. Penyimpanan data menggunakan memori sehingga data akan hilang ketika aplikasi ditutup.

## Jawaban Eksperimen Praktikum 6

### 1. Mengganti BukuDaoMemori.denganContoh() menjadi new BukuDaoMemori()

Jika kode diganti menjadi `new BukuDaoMemori()`, aplikasi akan menampilkan tabel kosong karena tidak ada data buku contoh yang dimasukkan.

Kelas yang perlu diubah hanya AplikasiBuku.java karena perubahan hanya dilakukan pada proses pembuatan objek DAO.

### 2. Menambahkan buku dengan kode PBO-001

Ketika menambahkan buku dengan kode PBO-001 yang sudah digunakan, aplikasi akan menampilkan pesan kesalahan bahwa kode tersebut sudah dipakai buku lain.

Setelah pesan kesalahan muncul, dialog tambah buku akan terbuka kembali dengan isian sebelumnya sehingga pengguna tidak perlu mengetik ulang seluruh data.

### 3. Memindahkan pemanggilan dao.hapus ke dalam PanelBuku

PanelBuku harus mengimpor interface BukuDao agar dapat mengakses fungsi penghapusan data.

Hal tersebut melanggar pola MVC karena View seharusnya hanya mengatur tampilan, sedangkan proses pengolahan data dilakukan oleh Controller melalui DAO.

### 4. Menambahkan method stokHabis() pada interface BukuDao

Kelas BukuDaoMemori akan mengalami error kompilasi karena belum memiliki implementasi method stokHabis() yang ditambahkan pada interface BukuDao.

Agar tidak terjadi error, method tersebut harus dibuat pada kelas yang mengimplementasikan interface BukuDao.

## Deklarasi Penggunaan AI

Alat AI yang digunakan: ChatGPT.

Penggunaan AI bertujuan untuk membantu memahami materi praktikum, menjelaskan struktur MVC dan DAO, membantu mengidentifikasi serta memperbaiki kesalahan konfigurasi program, dan membantu menyusun kalimat pada jawaban eksperimen serta dokumentasi README.
