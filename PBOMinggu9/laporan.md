|  | Praktikum Pemrograman Berbasis Objek |
|--|--|
| NIM |  254107020031|
| Nama |  Farel Firlando |
| Kelas | TI - 1F |
| Repository | [link] (https://github.com/firlandofarel27-sudo/PRAKTIKUM_PBO) |

# Labs #1 Programming Fundamentals Review
## Jawaban Soal
1. Class adalah blueprint atau prototype yang digunakan sebagai dasar untuk membuat object. Sedangkan object adalah hasil instansiasi dari sebuah class yang memiliki state (atribut) dan behaviour (method). Contohnya, Bike merupakan class, sedangkan sepeda tertentu yang dibuat dari class Bike merupakan object.
2. gear dan brand dapat menjadi atribut karena keduanya merupakan state atau ciri-ciri yang dimiliki oleh object Bike. Brand menunjukkan merek sepeda, sedangkan gear menunjukkan posisi atau jumlah gigi yang dimiliki sepeda. Dalam PBO, state atau ciri-ciri object direpresentasikan sebagai atribut.
3. Salah satu kelebihan utama PBO adalah program lebih fleksibel dan modular. Perubahan atau penambahan fitur pada suatu bagian program tidak selalu mengganggu keseluruhan program. Selain itu, PBO dapat mengurangi penggunaan kode yang berulang
4. Ya, diperbolehkan. Dalam Java, beberapa atribut dengan tipe data yang sama dapat dideklarasikan dalam satu baris menggunakan tanda koma.
5. 
## abstract
# Kode program praktikum!

Kode Hewan
```
package PBOMinggu9.abstractclass;

public abstract class Hewan {
    protected int umur;

    protected Hewan() {
        this.umur = 0;
    }

    public void bertambahUmur() {
        this.umur += 1;
    }

    public abstract void bergerak();
}
```
Kode Ikan
```
package PBOMinggu9.abstractclass;

public class Ikan extends Hewan {
    @Override
    public void bergerak() {
        System.out.println(
            "Berenang dengan SIRIP, \"wush..wush..\""
        );
    }
}
```
Kode Kucing
```
package PBOMinggu9.abstractclass;

public class Kucing extends Hewan {
    @Override
    public void bergerak() {
        System.out.println(
            "Berjalan dengan KAKI, \"tap..tap..\""
        );
    }
}
```
Kode Orang
```
package PBOMinggu9.abstractclass;

public class Orang {
    private String nama;
    private Hewan hewanPeliharaan;

    public Orang(String nama) {
        this.nama = nama;
    }

    public void peliharaHewan(Hewan hewan) {
        this.hewanPeliharaan = hewan;
    }

    public void ajakPeliharaanJalanJalan() {
        System.out.println("Namaku " + this.nama);
        System.out.println(
            "Hewan peliharaanku berjalan dengan cara:"
        );

        this.hewanPeliharaan.bergerak();

        System.out.println("----------------------------------------");
    }
}
```
Kode Program
```
package PBOMinggu9.abstractclass;

public class Program {
     public static void main(String[] args) {

        Kucing kucingKampung = new Kucing();
        Ikan lumbaLumba = new Ikan();

        Orang ani = new Orang("Ani");
        Orang budi = new Orang("Budi");

        ani.peliharaHewan(kucingKampung);
        budi.peliharaHewan(lumbaLumba);

        ani.ajakPeliharaanJalanJalan();
        budi.ajakPeliharaanJalanJalan();
    }
}
```
Hasil Running Percobaan 1
```
Namaku Ani
Hewan peliharaanku berjalan dengan cara:
Berjalan dengan KAKI, "tap..tap.."
----------------------------------------
Namaku Budi
Hewan peliharaanku berjalan dengan cara:
Berenang dengan SIRIP, "wush..wush.."
```

## interfacelatihan
# Kode program praktikum!

Kode ICumlaude
```
package PBOMinggu9.interfacelatihan;

public interface ICumlaude {

    public abstract void lulus();

    public abstract void meraihIPKTinggi();
}
```
Kode Mahasiswa
```
package PBOMinggu9.interfacelatihan;

public class Mahasiswa {
    protected String nama;

    public Mahasiswa(String nama) {
        this.nama = nama;
    }

    public void kuliahDiKampus() {
        System.out.println(
            "Aku mahasiswa, namaku " + this.nama
        );
        System.out.println("Aku berkuliah di kampus.");
    }
}
```
Kode PascaSarjana
```
package PBOMinggu9.interfacelatihan;

public class PascaSarjana extends Mahasiswa implements ICumlaude {

    public PascaSarjana(String nama) {
        super(nama);
    }

    @Override
    public void lulus() {
        System.out.println(
            "Aku sudah menyelesaikan TESIS"
        );
    }

    @Override
    public void meraihIPKTinggi() {
        System.out.println("IPK-ku lebih dari 3,71");
    }
}
```
Kode Sarjana
```
package PBOMinggu9.interfacelatihan;

public class Sarjana extends Mahasiswa implements ICumlaude {

    public Sarjana(String nama) {
        super(nama);
    }

    @Override
    public void lulus() {
        System.out.println(
            "Aku sudah menyelesaikan SKRIPSI"
        );
    }

    @Override
    public void meraihIPKTinggi() {
        System.out.println("IPK-ku lebih dari 3,51");
    }
}
```
Kode Rektor
```
package PBOMinggu9.interfacelatihan;

public class Rektor {
    public void beriSertifikatCumlaude(
        ICumlaude mahasiswaCumlaude
    ) {

        System.out.println(
            "Saya REKTOR, memberikan sertifikat cumlaude."
        );

        System.out.println(
            "Selamat! Silakan perkenalkan diri Anda.."
        );

        mahasiswaCumlaude.lulus();
        mahasiswaCumlaude.meraihIPKTinggi();

        System.out.println("----------------------------------------");
    }
}
```
Kode Program
```
package PBOMinggu9.interfacelatihan;

public class Program {

    public static void main(String[] args) {

        Rektor pakRektor = new Rektor();

        Sarjana sarjanaCumlaude =
            new Sarjana("Dini");

        PascaSarjana masterCumlaude =
            new PascaSarjana("Elok");

        // Memberikan sertifikat Cumlaude
        pakRektor.beriSertifikatCumlaude(sarjanaCumlaude);

        pakRektor.beriSertifikatCumlaude(masterCumlaude);
    }
}
```
Hasil Running Percobaan 2
```
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! Silakan perkenalkan diri Anda..
Aku sudah menyelesaikan SKRIPSI
IPK-ku lebih dari 3,51
----------------------------------------
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! Silakan perkenalkan diri Anda..
Aku sudah menyelesaikan TESIS
IPK-ku lebih dari 3,71
----------------------------------------
```
## Multiple Interface
# Kode program praktikum!

Kode IBerprestasi
```
package PBOMinggu9.interfacelatihan;

public interface IBerprestasi {

    public abstract void menjuaraiKompetisi();
    public abstract void membuatPublikasiIlmiah();
}
```
Kode PascaSarjana
```
package PBOMinggu9.interfacelatihan;

public class PascaSarjana extends Mahasiswa
        implements ICumlaude, IBerprestasi {

    public PascaSarjana(String nama) {
        super(nama);
    }

    @Override
    public void lulus() {
        System.out.println(
            "Aku sudah menyelesaikan TESIS"
        );
    }

    @Override
    public void meraihIPKTinggi() {
        System.out.println("IPK-ku lebih dari 3,71");
    }

    @Override
    public void menjuaraiKompetisi() {
        System.out.println(
            "Saya telah menjuarai kompetisi INTERNASIONAL"
        );
    }

    @Override
    public void membuatPublikasiIlmiah() {
        System.out.println(
            "Saya menerbitkan artikel di jurnal INTERNASIONAL"
        );
    }
}
```
Kode Rektor
```
package PBOMinggu9.interfacelatihan;

public class Rektor {

    public void beriSertifikatCumlaude(
        ICumlaude mahasiswaCumlaude
    ) {

        System.out.println(
            "Saya REKTOR, memberikan sertifikat cumlaude."
        );

        System.out.println(
            "Selamat! Silakan perkenalkan diri Anda.."
        );

        mahasiswaCumlaude.lulus();
        mahasiswaCumlaude.meraihIPKTinggi();

        System.out.println("----------------------------------------");
    }

    public void beriSertifikatMawapres(
        IBerprestasi mahasiswaBerprestasi
    ) {

        System.out.println(
            "Saya REKTOR, memberikan sertifikat MAWAPRES."
        );

        System.out.println(
            "Selamat! Bagaimana Anda bisa berprestasi?"
        );

        mahasiswaBerprestasi.menjuaraiKompetisi();
        mahasiswaBerprestasi.membuatPublikasiIlmiah();

        System.out.println("----------------------------------------");
    }
}
```
Kode Program
package PBOMinggu9.interfacelatihan;

public class Program {

    public static void main(String[] args) {

        Rektor pakRektor = new Rektor();

        Sarjana sarjanaCumlaude =
            new Sarjana("Dini");

        PascaSarjana masterCumlaude =
            new PascaSarjana("Elok");

        // Pemanggilan sertifikat Cumlaude
        // pakRektor.beriSertifikatCumlaude(sarjanaCumlaude);
        // pakRektor.beriSertifikatCumlaude(masterCumlaude);

        // Pemanggilan sertifikat Mawapres
        // Baris ini akan error karena Sarjana
        // belum mengimplementasikan IBerprestasi.

        pakRektor.beriSertifikatMawapres(masterCumlaude);
    }
}
```
Hasil Running Percobaan 3
```
Saya REKTOR, memberikan sertifikat MAWAPRES.
Selamat! Bagaimana Anda bisa berprestasi?
Saya telah menjuarai kompetisi INTERNASIONAL
Saya menerbitkan artikel di jurnal INTERNASIONAL
```