package models;

public class Musteri extends Kullanici{

    private double bakiye;

    public Musteri(String id, String isim, String soyisim, String email, double bakiye){
        super(id, isim, soyisim, email);
        this.bakiye = bakiye;

    }

    public double getBakiye(){
        return bakiye;
    }

    public void setBakiye(double bakiye){
        this.bakiye = bakiye;
    }

}
