package id.ac.polinema.Polimorfisme.Pegawai;

public class ElectriCityBill {
    private int kwh;
    private String category;

    public ElectriCityBill(int kwh, String category) {
        this.kwh = kwh;
        this.category = category;
    }

    public int getKwh() {
        return kwh;
    }
}
