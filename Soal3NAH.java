// Class untuk menghitung biaya parkir
public class Soal3NAH {

    // Method untuk menghitung biaya parkir
    public static int hitungBiaya(int jam) {

        // Cek supaya jam parkir tidak nol atau negatif
        if (jam <= 0) {
            // Menghentikan perhitungan jika lama parkir tidak valid
            return 0;
        }

        // Harga parkir untuk jam pertama
        int biaya = 3000;

        // Biaya tambahan dihitung kalau parkir lebih dari satu jam
        if (jam > 1) {

            // Jam berikutnya dikenakan Rp2.000 per jam
            biaya = biaya + (jam - 1) * 2000;
        }

        // Cek apakah biaya sudah lebih dari Rp15.000
        if (biaya > 15000) {

            // Kalau lebih dari Rp15.000, cukup bayar Rp15.000
            biaya = 15000;
        }

        // Hasilnya dikirim kembali supaya bisa dipakai di main
        return biaya;
    }

    // Program mulai dijalankan dari sini
    public static void main(String[] args) {

        // Hitung biaya motor pertama yang parkir satu jam
        int motor1 = hitungBiaya(1);

        // Hitung biaya motor kedua yang parkir empat jam
        int motor2 = hitungBiaya(4);

        // Hitung biaya motor ketiga yang parkir sepuluh jam
        int motor3 = hitungBiaya(10);

        // Jumlahkan biaya dari ketiga motor
        int totalPendapatan = motor1 + motor2 + motor3;

        // Rincian biaya ditampilkan agar pembayaran setiap motor terlihat
        System.out.println("Motor 1 (1 jam) : Rp" + motor1);

        // Biaya motor kedua ditampilkan agar rincian parkirnya terlihat
        System.out.println("Motor 2 (4 jam) : Rp" + motor2);

        // Biaya motor ketiga ditampilkan agar rincian parkirnya terlihat
        System.out.println("Motor 3 (10 jam) : Rp" + motor3);

        // Total ditampilkan untuk mengetahui pendapatan dari ketiga motor
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}