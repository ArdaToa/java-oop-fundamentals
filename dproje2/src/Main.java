import models.ElektronikUrun;
import models.GidaUrun;
import models.Musteri;
import models.Sepet;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.print("Lütfen isminizi giriniz: ");
    String musterAd = input.nextLine();

    System.out.print("Lütfen soyisminizi giriniz: ");
    String musteriSoyad = input.nextLine();

    System.out.print("Lütfen emailinizi giriniz: ");
    String musteriEmail = input.nextLine();

    System.out.print("Lütfen cüzdanınızdaki bakiye miktarını giriniz:");
    double bakiye = input.nextDouble();

    input.nextLine();

    Musteri aktifMusteri = new Musteri("M01", musterAd, musteriSoyad, musteriEmail, bakiye);

    System.out.println("\nBaşarıyla giriş yaptınız Sayın " + aktifMusteri.getIsim() + " " + aktifMusteri.getSoyisim());

    System.out.println("Mevcut Bakiyeniz: " + aktifMusteri.getBakiye() + "TL\n");

    Sepet sepet = new Sepet(aktifMusteri);

    ElektronikUrun tv = new ElektronikUrun("E01", "Samsung", 2000, 20, "2 yıl");
    GidaUrun elma = new GidaUrun("G01", "Amasya Elamsı", 50, 100, "12.12.2026");

    boolean alisveriseDevam = true;

    while (alisveriseDevam) {
        System.out.println("Ürünler");
        System.out.println("1 - " + tv.getIsim() + " " + tv.getFiyat() + "TL");
        System.out.println("2 - " + elma.getIsim() + " " + elma.getFiyat() + "TL");
        System.out.println("3 - Sepeti Onayla ve Satın al");
        System.out.println("0 - Çıkış yap");

        int secim = input.nextInt();
        input.nextLine();

        if (secim == 1) {
            sepet.urunEkle(tv);
            System.out.println("Tv sepete eklendi\n");
        } else if (secim == 2) {
            sepet.urunEkle(elma);
            System.out.println("Elma sepete eklendi\n");
        } else if (secim == 3) {
            System.out.println("Saatın Alma İşlemine Geçiliryor...");
            try{
                sepet.siparisiTamamla();
                alisveriseDevam = false;
            }catch (Exception e) {
                System.out.println("Sistem Başarısız!");
                System.out.println(e.getMessage());
            }
        } else if (secim == 0) {
            System.out.println("Çıkış Yapılıyor...");
            alisveriseDevam = false;
        } else {
            System.out.println("Hatalı işlem yaptınız, tekrar deneyiniz...");
        }
    }
    }
}