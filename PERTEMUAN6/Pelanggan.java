package PERTEMUAN6;

public class Pelanggan {
    private String namaPelanggan;
    private String noHP;
    protected String tipeMember;

    public Pelanggan(String nama, String no) {
        this.namaPelanggan = nama;
        this.noHP = no;
        this.tipeMember = "Reguler";
    }

    public void setNamaPelanggan(String nama) {
        this.namaPelanggan = nama;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNoHP(String no) {
        this.noHP = no;
    }

    public String getNoHP() {
        return noHP;
    }

    public void setTipeMember(String tipe) {
        this.tipeMember = tipe;
    }

    public String getTipeMember() {
        return tipeMember;
    }
}