package models;

public abstract class Kullanici {

    protected String id;

    protected String isim;

    protected  String soyisim;

    protected String email;

    public Kullanici(String id, String isim, String soyisim, String email){
        this.id = id;
        this.isim = isim;
        this.soyisim = soyisim;
        this.email = email;
    }

    public String getId(){
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public String getSoyisim() {
        return soyisim;
    }

    public void setSoyisim(String soyisim) {
        this.soyisim = soyisim;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

