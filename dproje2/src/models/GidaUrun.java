package models;

public class GidaUrun extends Urun{

    private String sonKullanmaTarihi;

    public GidaUrun(String id, String isim, double fiyat, int stokMiktari, String sonKullanmaTarihi) {
        super(id, isim, fiyat, stokMiktari);
        this.sonKullanmaTarihi = sonKullanmaTarihi;
    }

    @Override
    public double kdvliFiyatHesapla(){
        return getFiyat() + (getFiyat() * 0.01);
    }

    public String getSonKullanmaTarihi() {
        return sonKullanmaTarihi;
    }

    public void setSonKullanmaTarihi(String sonKullanmaTarihi) {
        this.sonKullanmaTarihi = sonKullanmaTarihi;
    }
}
