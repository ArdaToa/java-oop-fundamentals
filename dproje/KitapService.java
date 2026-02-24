import java.util.ArrayList;

public class KitapService {

    private ArrayList<Kitap> kitaplar;

    public KitapService(){
        this.kitaplar = new ArrayList<>();
    }

    public void kitapEkle(Kitap kitap){
        kitaplar.add(kitap);
    }

    public void kitapSil(int id) {
    kitaplar.removeIf(kitap -> kitap.getId() == id);
    }

    public void tumKitaplariListele(){
        for(Kitap kitap : kitaplar){
            System.out.println(kitap);
        }
    }

    public Kitap kitapAra(String baslik){
        for(Kitap kitap : kitaplar){
            if(kitap.getBaslik().equals(baslik)){
                return kitap;
            }
        }
        return null;
    }

    public void kitapOduncAl(int id){
        for (Kitap kitap : kitaplar){
            if(kitap.getId() == id && kitap.isMusaitMi() == true){
                kitap.setMusaitMi(false);
                System.out.println("Kitap Başarıyla Ödünç Alındı.");
                return;
            } else if (kitap.getId() == id && kitap.isMusaitMi() == false) {
                System.out.println("Bu Kitap başkasında!");
                return;
            }
        }
        System.out.println("Bu ID'ye sahip kitap bulunamadı!");
    }

    public void kitapIadeEt(int id){
        for (Kitap kitap : kitaplar){
            if(kitap.getId() == id && kitap.isMusaitMi() == false){
                kitap.setMusaitMi(true);
                System.out.println("Kitap Başarıyla İade Edildi.");
                return;
            } else if (kitap.getId() == id && kitap.isMusaitMi() == true) {
                System.out.println("Bu Kitap Zaten Kütüphanede!");
                return;
            }
        }
        System.out.println("Bu ID'ye sahip kitap bulunamadı!");
    }

}