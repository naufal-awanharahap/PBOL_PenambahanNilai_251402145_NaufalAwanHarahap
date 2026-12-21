// Class untuk menghitung nilai kuis Andi
public class Soal2NAH {

    // Program dimulai dari sini
    public static void main(String[] args) {

        // Nilai kuis Andi disimpan dalam array
        int[] nilai = {70, 85, 90, 60, 75};

        // Jumlah nilai dimulai dari nol
        int total = 0;

        // Anggap nilai pertama paling tinggi dulu
        int tertinggi = nilai[0];

        // Nilai pertama juga jadi yang paling rendah sementara
        int terendah = nilai[0];

        // Cek semua nilai untuk mencari jumlah, tertinggi, dan terendah
        for (int i = 0; i < nilai.length; i++) {

            // Semua nilai dijumlahkan buat mencari rata-rata
            total += nilai[i];

            // Cek apakah ada nilai yang lebih tinggi
            if (nilai[i] > tertinggi) {

                // Simpan nilai ini sebagai tertinggi yang baru
                tertinggi = nilai[i];
            }

            // Cek apakah ada nilai yang lebih rendah
            if (nilai[i] < terendah) {

                // Simpan nilai ini sebagai terendah yang baru
                terendah = nilai[i];
            }
        }

        // Total nilai dibagi jumlah kuis untuk mendapatkan rata-rata
        double rataRata = (double) total / nilai.length;

        // Variabel ini dipakai untuk menyimpan status Andi
        String status;

        // Andi lulus jika rata-ratanya minimal 70
        if (rataRata >= 70) {

            // Kalau rata-ratanya mencapai 70, statusnya Lulus
            status = "Lulus";
        } else {

            // Jika tidak mencapai 70, statusnya remedial
            status = "Remedial";
        }

        // Rata-rata ditampilkan supaya kelihatan hasil semua kuis
        System.out.println("Rata-rata      : " + rataRata);

        // Nilai paling tinggi ditampilkan sebagai skor terbaik Andi
        System.out.println("Nilai tertinggi: " + tertinggi);

        // Nilai terendah ditampilkan supaya Andi tahu skor paling kecil dari kuisnya
        System.out.println("Nilai terendah : " + terendah);

        // Status ditampilkan supaya Andi tahu lulus atau remedial
        System.out.println("Status         : " + status);
    }
}
