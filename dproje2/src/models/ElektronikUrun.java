package models;

public class ElektronikUrun extends Urun{

    private String garantiSuresi;

    public ElektronikUrun(String id, String isim, double fiyat, int stokMiktari, String garantiSuresi) {
        super(id, isim, fiyat, stokMiktari);
        this.garantiSuresi = garantiSuresi;
    }

    @Override
    public double kdvliFiyatHesapla() {
        return getFiyat() + (getFiyat() * 0.20);
    }
}
