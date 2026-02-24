package models;

public abstract class Urun {

    private String id;
    private String isim;
    private double fiyat;
    private int stokMiktari;

    public Urun(String id, String isim, double fiyat, int stokMiktari){

        this.id = id;
        this.isim = isim;
        this.fiyat = fiyat;
        this.stokMiktari = stokMiktari;

    }
    public abstract double kdvliFiyatHesapla();


    public String getId(){
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsim(){
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }

    public int getStokMiktari() {
        return stokMiktari;
    }

    public void setStokMiktari(int stokMiktari) {
        this.stokMiktari = stokMiktari;
    }
}
