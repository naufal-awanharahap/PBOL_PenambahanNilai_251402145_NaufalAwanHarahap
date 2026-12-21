// Class untuk menghitung biaya parkir
public class Soal3 {

    // Menghitung biaya berdasarkan lama parkir
    public static int hitungBiaya(int jam) {

        // Jam pertama kena biaya Rp3.000
        int biaya = 3000;

        // Kalau parkir lebih dari satu jam
        if (jam > 1) {

            // Jam berikutnya dikenakan Rp2.000 per jam
            biaya = biaya + (jam - 1) * 2000;
        }

        // Cek apakah biaya sudah melewati batas maksimal
        if (biaya > 15000) {

            // Kalau lebih dari Rp15.000, cukup bayar Rp15.000
            biaya = 15000;
        }

        // Biaya dikembalikan agar bisa dihitung sebagai pendapatan
        return biaya;
    }

    // Program mulai dijalankan dari sini
    public static void main(String[] args) {

        // Method dipanggil untuk menghitung biaya motor pertama
        int motor1 = hitungBiaya(1);

        // Method dipanggil untuk menghitung biaya motor kedua
        int motor2 = hitungBiaya(4);

        // Method dipanggil untuk menghitung biaya motor ketiga
        int motor3 = hitungBiaya(10);

        // Menjumlahkan biaya dari ketiga motor
        int totalPendapatan = motor1 + motor2 + motor3;

        // Rincian biaya ditampilkan agar pembayaran setiap motor terlihat
        System.out.println("Motor 1 (1 jam) : Rp" + motor1);

        // Pembayaran motor kedua ditampilkan sesuai lama parkirnya
        System.out.println("Motor 2 (4 jam) : Rp" + motor2);

        // Pembayaran motor ketiga ditampilkan sesuai lama parkirnya
        System.out.println("Motor 3 (10 jam) : Rp" + motor3);

        // Total ditampilkan untuk mengetahui pendapatan dari ketiga motor
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}
