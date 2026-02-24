import java.util.ArrayList;

public class UyeService{

    private ArrayList<Uye> uyeler;

    public UyeService(){
        this.uyeler = new ArrayList<>();
    }

    public void uyeEkle(Uye uye){
        uyeler.add(uye);
    }

    public void uyeSil(int id){
        uyeler.removeIf(uye -> uye.getId() == id);
    }

    public void tumUyeleriListele(){
        for(Uye uye : uyeler){
            System.out.println(uye);
        }
    }

    public Uye uyeAra(String ad){
        for(Uye uye : uyeler){
            if(uye.getAd().equals(ad)){
                return uye;
            }
        }
        return null;
    }
}

