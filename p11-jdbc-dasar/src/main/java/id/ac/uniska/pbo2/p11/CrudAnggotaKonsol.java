/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author gusti
 */

public class CrudAnggotaKonsol {

    public static void main(String[] args) throws SQLException {

        String npm = "2410099999";

        System.out.println("================================");
        System.out.println("       CRUD DATA ANGGOTA");
        System.out.println("================================");

        // READ: menampilkan seluruh anggota
        tampilkanSemua();

        // CREATE: menambahkan anggota pengujian
        int id = tambah(
                npm,
                "Gusti Muhammad Abdul Ghani",
                "Teknik Informatika",
                "gusti@gmail.com"
        );

        System.out.println("\nAnggota berhasil ditambahkan.");
        System.out.println("ID anggota: " + id);

        // READ: mencari anggota berdasarkan nama
        System.out.println("\n--- PENCARIAN ANGGOTA ---");
        cariNama("Gusti");

        // UPDATE: mengubah email berdasarkan NPM
        System.out.println("\n--- MENGUBAH EMAIL ---");
        ubahEmail(npm, "gusti.baru@example.com");

        // DELETE: menghapus anggota pengujian
        System.out.println("\n--- MENGHAPUS ANGGOTA ---");
        hapusNpm(npm);

        // READ: menampilkan data setelah penghapusan
        System.out.println("\n--- DATA ANGGOTA TERAKHIR ---");
        tampilkanSemua();
    }

    /**
     * CREATE:
     * Menambahkan anggota baru dan mengembalikan ID.
     */
    public static int tambah(
            String npm,
            String nama,
            String prodi,
            String email
    ) throws SQLException {

        String sql = "INSERT INTO anggota "
                + "(npm, nama, prodi, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }

                throw new SQLException(
                        "Gagal mendapatkan ID anggota."
                );
            }
        }
    }

    /**
     * READ:
     * Menampilkan semua anggota berdasarkan urutan NPM.
     */
    public static void tampilkanSemua() throws SQLException {

        String sql = "SELECT npm, nama, prodi "
                + "FROM anggota ORDER BY npm";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- DAFTAR ANGGOTA ---");

            System.out.printf(
                    "%-12s %-25s %-25s%n",
                    "NPM", "NAMA", "PRODI"
            );

            System.out.println(
                    "------------------------------------------------------------"
            );

            while (rs.next()) {

                System.out.printf(
                        "%-12s %-25s %-25s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi")
                );
            }
        }
    }

    /**
     * READ:
     * Mencari anggota berdasarkan sebagian nama.
     */
    public static void cariNama(String kata) throws SQLException {

        String sql = "SELECT npm, nama, prodi, email "
                + "FROM anggota WHERE nama LIKE ? "
                + "ORDER BY npm";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + kata + "%");

            try (ResultSet rs = ps.executeQuery()) {

                boolean ditemukan = false;

                while (rs.next()) {

                    ditemukan = true;

                    System.out.println(
                            "NPM   : " + rs.getString("npm")
                    );

                    System.out.println(
                            "Nama  : " + rs.getString("nama")
                    );

                    System.out.println(
                            "Prodi : " + rs.getString("prodi")
                    );

                    System.out.println(
                            "Email : " + rs.getString("email")
                    );

                    System.out.println();
                }

                if (!ditemukan) {
                    System.out.println(
                            "Anggota tidak ditemukan."
                    );
                }
            }
        }
    }

    /**
     * UPDATE:
     * Mengubah email berdasarkan NPM.
     */
    public static void ubahEmail(
            String npm,
            String emailBaru
    ) throws SQLException {

        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emailBaru);
            ps.setString(2, npm);

            int jumlah = ps.executeUpdate();

            System.out.println(
                    "Jumlah baris yang diubah: " + jumlah
            );
        }
    }

    /**
     * DELETE:
     * Menghapus anggota berdasarkan NPM.
     */
    public static void hapusNpm(String npm) throws SQLException {

        String sql = "DELETE FROM anggota WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npm);

            int jumlah = ps.executeUpdate();

            System.out.println(
                    "Jumlah baris yang dihapus: " + jumlah
            );
        }
    }
}
