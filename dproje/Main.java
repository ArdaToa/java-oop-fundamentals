import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        KitapService kitapService = new KitapService();
        UyeService uyeService = new UyeService();
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("\n=== KÜTÜPHANE YÖNETİM SİSTEMİ ===");
            System.out.println("1. Kitap Ekle");
            System.out.println("2. Kitap Sil");
            System.out.println("3. Kitapları Listele");
            System.out.println("4. Kitap Ara");
            System.out.println("5. Kitap Ödünç Al");
            System.out.println("6. Kitap İade Et");
            System.out.println("7. Üye Ekle");
            System.out.println("8. Üye Sil");
            System.out.println("9. Üyeleri Listele");
            System.out.println("10. Çıkış");
            System.out.print("Seçiminiz: ");

            int secim = scanner.nextInt();

            switch (secim){
                case 1:
                    System.out.print("Kitap ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Başlık: ");
                    String baslik = scanner.nextLine();
                    System.out.print("Yazar: ");
                    String yazar = scanner.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();
                    Kitap kitap = new Kitap(id, baslik, yazar, isbn);
                    kitapService.kitapEkle(kitap);
                    break;

                case 2:
                    System.out.print("Silinecek Kitap ID: ");
                    int silId = scanner.nextInt();
                    scanner.nextLine();
                    kitapService.kitapSil(silId);
                    break;

                case 3:
                    System.out.print("Kitapların Listesi");
                    kitapService.tumKitaplariListele();
                    break;

                case 4:
                    System.out.print("Başlık İsmi Bulma");
                    String araBaslik = scanner.nextLine();
                    Kitap bulunan = kitapService.kitapAra(araBaslik);
                    System.out.print(bulunan);
                    break;

                case 5:
                    System.out.println("Ödünç Alınacak Kitap ID'si: ");
                    int oduncId = scanner.nextInt();
                    scanner.nextLine();
                    kitapService.kitapOduncAl(oduncId);
                    break;

                case 6:
                    System.out.println("İade Edilecek Kitap ID'si: ");
                    int iadeId = scanner.nextInt();
                    scanner.nextLine();
                    kitapService.kitapIadeEt(iadeId);
                    break;

                case 7:
                    System.out.print("Üye ID: ");
                    int uyeId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Üye İsmi: ");
                    String uyeAd = scanner.nextLine();
                    System.out.print("Üye Soyadı: ");
                    String uyeSoyad = scanner.nextLine();
                    System.out.print("Üye Telefon No: ");
                    String telNo = scanner.nextLine();
                    Uye uye = new Uye(uyeId, uyeAd, uyeSoyad, telNo);
                    uyeService.uyeEkle(uye);
                    break;

                case 8:
                    System.out.print("Silinecek Üye ID: ");
                    int uyeSilId = scanner.nextInt();
                    scanner.nextLine();
                    uyeService.uyeSil(uyeSilId);
                    break;

                case 9:
                    System.out.print("Üye Listesi: ");
                    uyeService.tumUyeleriListele();
                    break;

                case 10:
                    System.out.println("Çıkış Yapılıyor...");
                    return;
            }
        }
    }

}