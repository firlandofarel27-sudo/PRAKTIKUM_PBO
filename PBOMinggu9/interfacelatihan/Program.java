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
