public class Peminjaman {

    // ============================================
    // KODE INI MENGANDUNG 1 BUG (LOGIC ERROR)
    // Tugas: temukan baris mana yang seharusnya
    // berada DI DALAM blok if, tapi ternyata di luar.
    // ============================================

    public void pinjamBuku(Anggota anggota, Buku buku) {
        if (buku.getStok() > 0) {
            buku.kurangiStok(); 
            anggota.tambahPinjam();
            System.out.println(anggota.getNama() + " meminjam '" + buku.getJudul() + "'");

        }else {
            System.out.println("Stok habis, '" + buku.getJudul() + "' tidak bisa dipinjam oleh " + anggota.getNama());
        }
    }
}