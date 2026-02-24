public class Uye {

    private int id;
    private String ad;
    private String soyad;
    private String telefon;

    public Uye(int id, String ad, String soyad, String telefon){
        this.id=id;
        this.ad=ad;
        this.soyad=soyad;
        this.telefon=telefon;
    }

    public int getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getTelefon() {
        return telefon;
    }

    public String getTamAd() {
        return ad + " " + soyad;
    }

    @Override
    public String toString(){
        return "ID: "+ id + " | " + ad + " - " + soyad + " | " + telefon;
    }
}