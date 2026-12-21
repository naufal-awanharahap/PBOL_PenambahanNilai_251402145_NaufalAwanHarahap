// biar Scanner bisa dipakai untuk baca input dari keyboard
import java.util.Scanner;

// class utama kasir
public class Soal1NAH {

    // Method untuk baca jumlah pesanan dan cek angka negatif
    public static int bacaJumlah(Scanner input, String jenis) {

        // Menyimpan jumlah pesanan yang dimasukkan
        int jumlah;

        // Ulangi input selama jumlah yang dimasukkan masih negatif
        do {

            // Meminta pengguna memasukkan jumlah pesanan
            System.out.print("Jumlah " + jenis + " : ");

            // Memeriksa agar input yang dimasukkan berupa angka bulat
            while (!input.hasNextInt()) {

                // Memberi tahu pengguna jika input bukan angka
                System.out.println("Input harus berupa angka bulat.");

                // Menghapus input yang salah agar bisa mencoba lagi
                input.next();

                // Meminta pengguna memasukkan jumlah kembali
                System.out.print("Jumlah " + jenis + " : ");
            }

            // Menyimpan jumlah yang dimasukkan pengguna
            jumlah = input.nextInt();

            // Menolak jumlah pesanan yang negatif
            if (jumlah < 0) {
                // Memberi peringatan jika jumlah pesanan negatif
                System.out.println("Jumlah tidak boleh negatif.");
            }

            // Meminta input kembali jika jumlah masih negatif
        } while (jumlah < 0);

        // Mengembalikan jumlah pesanan untuk digunakan di main
        return jumlah;
    }

    // Program dimulai dari sini
    public static void main(String[] args) {

        // Scanner dipakai untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Harga kopi per gelas
        int hargaKopi = 5000;

        // Harga teh per gelas
        int hargaTeh = 3000;

        // Membaca jumlah kopi menggunakan method validasi
        int jumlahKopi = bacaJumlah(input, "kopi");

        // Membaca jumlah teh menggunakan method validasi
        int jumlahTeh = bacaJumlah(input, "teh");

        // Harga kopi dan teh dijumlahkan sesuai pesanan
        int totalHarga = (hargaKopi * jumlahKopi) + (hargaTeh * jumlahTeh);

        // Belum ada potongan harga
        double diskon = 0;

        // Diskon diberikan kalau total belanja minimal Rp50.000
        if (totalHarga >= 50000) {

            // Diskon dihitung sebesar 10% dari total belanja
            diskon = totalHarga * 0.10;
        }

        // Ini adalah harga akhir setelah diskon
        double totalBayar = totalHarga - diskon;

        // Total harga ditampilkan agar pembeli tahu harga sebelum diskon
        System.out.println("Total harga : Rp" + totalHarga);

        // Diskon ditampilkan agar pembeli tahu jumlah potongan
        System.out.println("Diskon      : Rp" + (int) diskon);

        // Total akhir ditampilkan sebagai jumlah yang perlu dibayar
        System.out.println("Total bayar : Rp" + (int) totalBayar);

        // Input sudah selesai digunakan
        input.close();
    }
}
