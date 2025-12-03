import java.util.Scanner;  // Mengimpor Scanner untuk membaca input dari pengguna

public class NomorEnam {  // Nama kelas utama
    public static void main(String[] args) {  // Fungsi utama yang dijalankan pertama
        // Membuat objek Scanner untuk membaca input
        Scanner scanner = new Scanner(System.in);
        
        // Meminta input dari pengguna
        System.out.print("Masukkan nama peminjam: ");
        String namaPeminjam = scanner.nextLine();  // Membaca nama sebagai string
        
        System.out.print("Masukkan judul buku: ");
        String judulBuku = scanner.nextLine();  // Membaca judul sebagai string
        
        System.out.print("Masukkan kategori buku (A(Buku Pelajaran / Referensi), B(Novel / Komik), atau C(Majalah / Buku Umum)): ");
        char kategori = scanner.next().charAt(0);  // Membaca kategori sebagai karakter
        
        System.out.print("Masukkan lama peminjaman (hari): ");
        int lamaPeminjaman = scanner.nextInt();  // Membaca lama peminjaman sebagai integer
        
        // Variabel untuk tarif per hari berdasarkan kategori
        int tarifPerHari = 0;
        if (kategori == 'A') {
            tarifPerHari = 2000;  // Kategori A: Rp 2.000 per hari
        } else if (kategori == 'B') {
            tarifPerHari = 1500;  // Kategori B: Rp 1.500 per hari
        } else if (kategori == 'C') {
            tarifPerHari = 1000;  // Kategori C: Rp 1.000 per hari
        } else {
            System.out.println("Kategori tidak valid! Program berhenti.");
            scanner.close();
            return;  // Keluar dari program jika kategori salah
        }
        
        // Hitung biaya peminjaman awal
        int biayaAwal = tarifPerHari * lamaPeminjaman;
        
        // Hitung denda jika lama peminjaman lebih dari 7 hari
        int denda = 0;
        if (lamaPeminjaman > 7) {
            int hariTerlambat = lamaPeminjaman - 7;  // Hari setelah 7
            denda = hariTerlambat * 500;  // Denda Rp 500 per hari
        }
        
        // Hitung total biaya akhir
        int totalBiaya = biayaAwal + denda;
        
        // Tampilkan output
        System.out.println("\n--- Rincian Biaya Peminjaman ---");
        System.out.println("Nama peminjam: " + namaPeminjam);
        System.out.println("Judul buku: " + judulBuku);
        System.out.println("Kategori buku: " + kategori);
        System.out.println("Lama peminjaman: " + lamaPeminjaman + " hari");
        System.out.println("Biaya peminjaman awal: Rp " + biayaAwal);
        System.out.println("Denda keterlambatan: Rp " + denda);
        System.out.println("Total biaya akhir: Rp " + totalBiaya);
        
        // Tutup scanner untuk membersihkan sumber daya
        scanner.close();
    }
}

