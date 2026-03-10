import java.util.List;

public class Buku {
    String judul;
    List<Penulis> penulis;
    Kategori kategori;
    String sinopsis;  // atribut sinopsis

    // constructor lengkap semua atribut
    public Buku(String judul, List<Penulis> penulis, Kategori kategori, String sinopsis) {
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
        this.sinopsis = sinopsis;
    }

    public void tampilkanBuku() {
        System.out.print("- " + judul + " | Penulis: ");
        for (int i = 0; i < penulis.size(); i++) {
            System.out.print(penulis.get(i).nama);
            if (i < penulis.size() - 1) System.out.print(", ");
        }
        System.out.println("\n  Sinopsis: " + sinopsis);
    }

    // Hitung jumlah kata pada sinopsis
    public int hitungJumlahKata() {
        String[] kata = sinopsis.trim().split("\\s+");
        return kata.length;
    }

    // Cek tingkat kesamaan (0 - 100%)
    public double cekKesamaan(Buku bukuLain) {
        int totalAtribut = 4;
        int sama = 0;

        // bandingkan judul
        if (this.judul.equalsIgnoreCase(bukuLain.judul)) sama++;

        // bandingkan kategori
        if (this.kategori.nama.equalsIgnoreCase(bukuLain.kategori.nama)) sama++;

        // bandingkan sinopsis
        if (this.sinopsis.equalsIgnoreCase(bukuLain.sinopsis)) sama++;

        // bandingkan penulis (hanya cek jumlah & nama sama persis)
        if (this.penulis.size() == bukuLain.penulis.size()) {
            boolean semuaSama = true;
            for (int i = 0; i < penulis.size(); i++) {
                if (!this.penulis.get(i).nama.equalsIgnoreCase(bukuLain.penulis.get(i).nama)) {
                    semuaSama = false;
                    break;
                }
            }
            if (semuaSama) sama++;
        }

        // hasil dalam persen
        return (sama * 100.0) / totalAtribut;
    }

    // (5) Method copy
    public Buku copy() {
        return new Buku(
                this.judul,
                this.penulis,
                this.kategori,
                this.sinopsis
        );
    }
}