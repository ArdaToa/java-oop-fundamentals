package models;

public class Admin extends Kullanici{

    private double maas;

    public Admin(String id, String isim, String soyisim, String email, double maas) {
        super(id, isim, soyisim, email);
        this.maas = maas;
    }

    public double getMaas() {
        return maas;
    }

    public void setMaas(double maas) {
        this.maas = maas;
    }
}
