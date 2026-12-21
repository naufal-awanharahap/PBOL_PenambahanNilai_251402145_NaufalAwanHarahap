// biar bisa baca input dari keyboard
import java.util.Scanner;

// class utama
public class Soal1 {

    // program mulai dari sini
    public static void main(String[] args) {

        // Scanner untuk membaca jumlah pesanan
        Scanner input = new Scanner(System.in);

        // harga kopi per gelas
        int hargaKopi = 5000;

        // harga teh per gelas
        int hargaTeh = 3000;

        // Masukkan jumlah kopi yang dibeli
        System.out.print("Jumlah kopi : ");

        // jumlah kopi disimpan untuk menghitung total harga
        int jumlahKopi = input.nextInt();

        // Masukkan jumlah teh
        System.out.print("Jumlah teh  : ");

        // jumlah teh disimpan untuk menghitung total harga
        int jumlahTeh = input.nextInt();

        // Total dihitung dari harga kopi dan teh sesuai jumlah pesanan
        int totalHarga = (hargaKopi * jumlahKopi) + (hargaTeh * jumlahTeh);

        // Belum ada potongan harga
        double diskon = 0;

        // Diskon diberikan kalau total belanja minimal Rp50.000
        if (totalHarga >= 50000) {

            // Potongan sebesar 10% dari total harga
            diskon = totalHarga * 0.10;
        }

        // Total harga setelah dikurangi diskon
        double totalBayar = totalHarga - diskon;

        //  total awal ditampilkan agar pembeli tahu harga sebelum diskon
        System.out.println("Total harga : Rp" + totalHarga);

        // diskon ditampilkan agar pembeli tahu jumlah potongan
        System.out.println("Diskon      : Rp" + (int) diskon);

        // total akhir ditampilkan sebagai jumlah yang perlu dibayar
        System.out.println("Total bayar : Rp" + (int) totalBayar);

        // Input sudah selesai digunakan
        input.close();
    }
}