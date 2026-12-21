// Class untuk menghitung nilai kuis Andi
public class Soal2 {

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

        // Periksa nilai satu per satu
        for (int i = 0; i < nilai.length; i++) {

            // Nilai kuis dijumlahkan supaya rata-ratanya bisa dihitung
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

        // Total nilai dibagi banyaknya data untuk mendapat rata-rata
        double rataRata = (double) total / nilai.length;

        // Menyiapkan tempat untuk status kelulusan
        String status;

        // Andi lulus jika rata-ratanya minimal 70
        if (rataRata >= 70) {

            // Isi status jika nilai memenuhi syarat
            status = "Lulus";
        } else {

            // Jika tidak mencapai 70, statusnya remedial
            status = "Remedial";
        }

        // Rata-rata perlu dilihat untuk mengetahui hasil keseluruhan kuis
        System.out.println("Rata-rata      : " + rataRata);

        // Skor tertinggi menunjukkan nilai terbaik Andi
        System.out.println("Nilai tertinggi: " + tertinggi);

        // Skor terendah juga dicari untuk melihat nilai paling kecil
        System.out.println("Nilai terendah : " + terendah);

        // Status akhir menunjukkan Andi lulus atau harus remedial
        System.out.println("Status         : " + status);
    }
}
