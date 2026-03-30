package TemanNgopi;

public class cPelanggan {

    private String namaPembeli;
    private String idPembeli;
    private String alamatPembeli;

    cPelanggan() {
        System.out.println("Data Pelanggan dibuat");
    }

    cPelanggan(String n, String a) {
        namaPembeli = n;
        alamatPembeli = a;
    }

    cPelanggan(String n, String i, String a) {
        namaPembeli = n;
        idPembeli = i;
        alamatPembeli = a;
        System.out.printf("Data Pelanggan %s dibuat\n", namaPembeli);
    }

    public void setIdPembeli(String id) {
        idPembeli = id;
    }

    public void setNamaPembeli(String n) {
        namaPembeli = n;
    }

    public void setAlamatPembeli(String a) {
        alamatPembeli = a;
    }

    public String getNama() {
        return namaPembeli;
    }

    public String getId() {
        return idPembeli;
    }

    public String getAlamat() {
        return alamatPembeli;
    }

    public String ToString() {
        return "Nama Pelanggan: " + namaPembeli +
               "\nID Pelanggan: " + idPembeli +
               "\nAlamat: " + alamatPembeli;
    }
}