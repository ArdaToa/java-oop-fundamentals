package models;

import exceptions.BakiyeYetersizException;
import exceptions.StokYetersizException;

import java.util.ArrayList;
import java.util.List;

public class Sepet {

    private List<Urun> urunler;

    private Musteri musteri;

    public Sepet(Musteri musteri) {
        this.musteri = musteri;
        this.urunler = new ArrayList<>();
    }

    public void urunEkle(Urun urun) {
        this.urunler.add(urun);
    }

    public double toplamKdvliTutarHesapla(){

        double toplam = 0.0;

        for (Urun u : urunler){

            toplam += u.kdvliFiyatHesapla();

        }

        return toplam;

    }

    public List<Urun> getUrunler() {
        return urunler;
    }

    public Musteri getMusteri() {
        return musteri;
    }

    public void siparisiTamamla() {
        double odenecekTutar = toplamKdvliTutarHesapla();
        if (musteri.getBakiye() < odenecekTutar) {
            // Paramız yetmiyorsa kendi yarattığımız hatayı fırlatıyoruz! Yürütme burada durur.
            throw new BakiyeYetersizException("Hata: Bakiyeniz yetersiz! Sepet Tutarı: " + odenecekTutar + " TL, Bakiyeniz: " + musteri.getBakiye() + " TL");
        }
        for (Urun u : urunler) {
            if (u.getStokMiktari() <= 0) {
                // Stok yoksa yine hata fırlat!
                throw new StokYetersizException("Hata: " + u.getIsim() + " isimli ürünün stoğu tükenmiştir!");
            }
        }

        musteri.setBakiye(musteri.getBakiye() - odenecekTutar);
        System.out.println("Tebrikler! Siparişiniz başarıyla alındı. Kalan Bakiyeniz: " + musteri.getBakiye() + " TL");

        urunler.clear();
    }

}

