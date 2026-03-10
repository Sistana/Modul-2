import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Kategori teknologi = new Kategori("Teknologi");
        Kategori filsafat  = new Kategori("Filsafat");
        Kategori sejarah   = new Kategori("Sejarah");
        Kategori agama     = new Kategori("Agama");
        Kategori psikologi = new Kategori("Psikologi");
        Kategori politik   = new Kategori("Politik");
        Kategori fiksi     = new Kategori("Fiksi");

        teknologi.tambahBuku(new Buku(
                "Algoritma dan Pemrograman Modern",
                List.of(new Penulis("Andi Setiawan")),
                teknologi,
                "Buku ini membahas konsep algoritma modern dan penerapannya dalam dunia pemrograman komputer masa kini."
        ));

        teknologi.tambahBuku(new Buku(
                "Kecerdasan Buatan Dasar",
                List.of(new Penulis("Budi Raharja"), new Penulis("Sinta Lestari")),
                teknologi,
                "Materi dalam buku ini menjelaskan dasar kecerdasan buatan serta contoh implementasi sederhana yang mudah dipahami."
        ));

        teknologi.tambahBuku(new Buku(
                "Jaringan Komputer Terapan",
                List.of(new Penulis("Rendi Pratama")),
                teknologi,
                "Pembahasan pada buku ini mencakup konsep jaringan komputer modern dan berbagai teknik penerapannya di industri."
        ));

        teknologi.tambahBuku(new Buku(
                "Sistem Operasi: Konsep Inti",
                List.of(new Penulis("Haris Nugroho")),
                teknologi,
                "Buku ini menjelaskan konsep inti sistem operasi serta bagaimana proses komputer dikelola secara efisien."
        ));

        teknologi.tambahBuku(new Buku(
                "Pemrograman Berbasis Objek dengan Java",
                List.of(new Penulis("Lina Maharani")),
                teknologi,
                "Penjelasan lengkap pemrograman berorientasi objek dengan Java disertai contoh program yang mudah diikuti pemula."
        ));


        filsafat.tambahBuku(new Buku(
                "Pengantar Filsafat Umum",
                List.of(new Penulis("Gendis Prameswari")),
                filsafat,
                "Buku pengantar yang membahas berbagai aliran filsafat dan pemikiran tokoh penting sepanjang sejarah manusia."
        ));

        filsafat.tambahBuku(new Buku(
                "Etika dan Moral Modern",
                List.of(new Penulis("Dharma Wijaya")),
                filsafat,
                "Isi buku ini membahas nilai moral, etika, dan dilema kemanusiaan dalam konteks kehidupan modern dan kontemporer."
        ));

        filsafat.tambahBuku(new Buku(
                "Filsafat Ilmu",
                List.of(new Penulis("Rizal Mutaqin")),
                filsafat,
                "Sebuah buku yang menguraikan hakikat ilmu pengetahuan serta proses lahirnya pengetahuan ilmiah yang valid."
        ));

        filsafat.tambahBuku(new Buku(
                "Logika Dasar",
                List.of(new Penulis("Satria Hutama")),
                filsafat,
                "Pembahasan logika dasar, cara berpikir kritis, dan struktur argumen yang benar dalam kajian ilmiah."
        ));

        filsafat.tambahBuku(new Buku(
                "Eksistensialisme",
                List.of(new Penulis("Dewi Larasati")),
                filsafat,
                "Buku ini menggali pemikiran eksistensialisme tentang makna hidup manusia, kebebasan, dan tanggung jawab pribadi."
        ));


        // === SEJARAH ===
        sejarah.tambahBuku(new Buku(
                "Sejarah Indonesia Modern",
                List.of(new Penulis("Elang Mahendra")),
                sejarah,
                "Buku ini membahas perjalanan sejarah Indonesia masa modern lengkap dengan peristiwa penting yang membentuk bangsa."
        ));

        sejarah.tambahBuku(new Buku(
                "Peradaban Dunia Kuno",
                List.of(new Penulis("Sukma Putri")),
                sejarah,
                "Isi buku menjelaskan berbagai peradaban kuno dunia serta kontribusinya terhadap perkembangan manusia modern."
        ));

        sejarah.tambahBuku(new Buku(
                "Nusantara dari Masa ke Masa",
                List.of(new Penulis("Bagas Wirawan")),
                sejarah,
                "Buku ini membahas perkembangan wilayah Nusantara dari masa kerajaan hingga era reformasi yang modern."
        ));

        sejarah.tambahBuku(new Buku(
                "Revolusi Industri dan Pengaruhnya",
                List.of(new Penulis("Imam Suryanto")),
                sejarah,
                "Pembahasan mendalam mengenai revolusi industri dan berbagai dampak sosial ekonomi yang dihasilkannya."
        ));

        sejarah.tambahBuku(new Buku(
                "Sejarah Perang Dunia II",
                List.of(new Penulis("Richard Santoso")),
                sejarah,
                "Buku sejarah yang mengulas penyebab, jalannya, dan akibat besar dari Perang Dunia Kedua secara komprehensif."
        ));


        agama.tambahBuku(new Buku(
                "Etika dan Nilai dalam Kehidupan Beragama",
                List.of(new Penulis("Hafidz Ramadhan")),
                agama,
                "Buku ini membahas nilai moral dalam kehidupan beragama serta pentingnya toleransi antarumat manusia."
        ));

        agama.tambahBuku(new Buku(
                "Pemikiran Tokoh Agama Dunia",
                List.of(new Penulis("Rahma Ahmad")),
                agama,
                "Berisi berbagai pemikiran tokoh agama dunia yang memberikan pandangan luas tentang nilai dan ajaran moral."
        ));

        agama.tambahBuku(new Buku(
                "Harmoni Antarumat Beragama",
                List.of(new Penulis("Yusuf Hanif")),
                agama,
                "Buku ini memaparkan pentingnya toleransi dan kerja sama antarumat beragama dalam kehidupan sosial."
        ));

        agama.tambahBuku(new Buku(
                "Dasar-dasar Ibadah",
                List.of(new Penulis("Nur Aulia")),
                agama,
                "Penjelasan dasar praktik ibadah dan makna spiritual yang terkandung dalam setiap amalan keagamaan."
        ));

        agama.tambahBuku(new Buku(
                "Sejarah Peradaban Islam",
                List.of(new Penulis("Ilham Saefullah")),
                agama,
                "Buku ini menguraikan perkembangan peradaban Islam dari masa awal hingga kemajuan ilmu pengetahuan."
        ));


        psikologi.tambahBuku(new Buku(
                "Psikologi Kepribadian",
                List.of(new Penulis("Intan Surya")),
                psikologi,
                "Buku ini menjelaskan teori kepribadian manusia dan faktor-faktor yang memengaruhi pembentukan karakter individu."
        ));

        psikologi.tambahBuku(new Buku(
                "Perkembangan Manusia",
                List.of(new Penulis("Yohan Setiadi")),
                psikologi,
                "Materi buku membahas perkembangan manusia dari masa bayi, remaja, dewasa hingga tahap lanjut usia."
        ));

        psikologi.tambahBuku(new Buku(
                "Psikologi Sosial",
                List.of(new Penulis("Farid Maulana")),
                psikologi,
                "Pembahasan mengenai perilaku sosial manusia serta pengaruh lingkungan terhadap tindakan individu."
        ));

        psikologi.tambahBuku(new Buku(
                "Dasar-dasar Konseling",
                List.of(new Penulis("Nadia Mutiara")),
                psikologi,
                "Buku ini memberikan dasar teknik konseling dan komunikasi efektif dalam membantu klien."
        ));

        psikologi.tambahBuku(new Buku(
                "Kesehatan Mental Remaja",
                List.of(new Penulis("Salsa Amanda")),
                psikologi,
                "Penjelasan tentang pentingnya menjaga kesehatan mental remaja dan faktor-faktor yang mempengaruhinya."
        ));


        politik.tambahBuku(new Buku(
                "Sistem Politik Indonesia",
                List.of(new Penulis("Rangga Kusuma")),
                politik,
                "Buku ini membahas struktur sistem politik Indonesia dan perkembangan demokrasi sejak masa reformasi."
        ));

        politik.tambahBuku(new Buku(
                "Demokrasi dan Kebijakan Publik",
                List.of(new Penulis("Vera Oktaviani")),
                politik,
                "Pembahasan mengenai proses pembuatan kebijakan publik berdasarkan prinsip demokrasi modern."
        ));

        politik.tambahBuku(new Buku(
                "Geopolitik Asia Tenggara",
                List.of(new Penulis("Dedi Prakoso")),
                politik,
                "Isi buku membahas dinamika geopolitik Asia Tenggara dan hubungan antarnegara di kawasan."
        ));

        politik.tambahBuku(new Buku(
                "Dasar Ilmu Pemerintahan",
                List.of(new Penulis("Alya Permadi")),
                politik,
                "Materi buku ini menguraikan dasar-dasar ilmu pemerintahan dan perannya dalam sistem kenegaraan."
        ));

        politik.tambahBuku(new Buku(
                "Hubungan Internasional Modern",
                List.of(new Penulis("Dimas Pratomo")),
                politik,
                "Buku ini mengulas hubungan internasional dan berbagai isu global yang memengaruhi dunia modern."
        ));


        fiksi.tambahBuku(new Buku(
                "Langit Malam yang Hilang",
                List.of(new Penulis("Sena Laksana")),
                fiksi,
                "Sebuah kisah yang bercerita tentang pencarian jati diri melalui perjalanan panjang penuh misteri."
        ));

        fiksi.tambahBuku(new Buku(
                "Senandung di Ujung Kota",
                List.of(new Penulis("Naira Puspita")),
                fiksi,
                "Novel ini menggambarkan perjalanan hidup seorang gadis yang mencari arti kebahagiaan sejati."
        ));

        fiksi.tambahBuku(new Buku(
                "Kisah di Balik Awan",
                List.of(new Penulis("Pramudya Herlambang")),
                fiksi,
                "Cerita penuh imajinasi tentang persahabatan anak muda yang menemukan rahasia tersembunyi di balik awan."
        ));

        fiksi.tambahBuku(new Buku(
                "Jejak yang Tertinggal",
                List.of(new Penulis("Laras Arum")),
                fiksi,
                "Novel ini menggambarkan jejak masa lalu yang membawa tokoh utama menuju petualangan penuh keajaiban."
        ));

        fiksi.tambahBuku(new Buku(
                "Gerbang Waktu",
                List.of(new Penulis("Rafi Gunawan")),
                fiksi,
                "Kisah petualangan melintasi waktu yang membawa pembaca ke dunia penuh misteri dan kejutan tak terduga."
        ));


        ArrayList<Kategori> semuaKategori = new ArrayList<>();
        semuaKategori.add(teknologi);
        semuaKategori.add(filsafat);
        semuaKategori.add(sejarah);
        semuaKategori.add(agama);
        semuaKategori.add(psikologi);
        semuaKategori.add(politik);
        semuaKategori.add(fiksi);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Menu Perpustakaan ===");
            for (int i = 0; i < semuaKategori.size(); i++) {
                System.out.println((i + 1) + ". " + semuaKategori.get(i).nama);
            }
            System.out.println("8. Keluar");
            System.out.print("Pilih: ");

            int pilih = Integer.parseInt(sc.nextLine()); 

            if (pilih == 8) {
                System.out.println("Terima kasih!");
                break;
            }

            Kategori k = semuaKategori.get(pilih - 1);

            System.out.println("\nBuku di kategori " + k.nama + ":");
            for (Buku b : k.bukuList) {
                b.tampilkanBuku();
            }
        }

        sc.close();
    }
}