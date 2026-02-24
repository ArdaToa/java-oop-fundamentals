public class Kitap {

    private int id;
    private String baslik;
    private String yazar;
    private String isbn;
    private boolean musaitMi;

    public Kitap(int id, String baslik, String yazar, String isbn){

        this.id = id;
        this.baslik = baslik;
        this.yazar = yazar;
        this.isbn = isbn;
        this.musaitMi = true;

    }

    public int getId() {
        return id;
    }

    public String getBaslik() {
        return baslik;
    }

    public String getYazar() {
        return yazar;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isMusaitMi() {
        return musaitMi;
    }

    public void setMusaitMi(boolean musaitMi){
        this.musaitMi=musaitMi;
    }

    @Override
    public String toString(){
        String durum = musaitMi ? "Müsait" : "Ödünçte";
        return "ID: " + id + " | " + baslik + " - " + yazar + " | " + durum;
    }
}
