package TemanNgopi;

public class cProduk {

    private String namaProduk = "Americano";
    private int hargaProduk = 20000;
    private int stokProduk = 10;

    cProduk() {
        System.out.println("Data Produk dibuat");
    }

    cProduk(String nama, int harga, int stok) {
        this.namaProduk = nama;
        this.hargaProduk = harga;
        this.stokProduk = stok;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getHargaProduk() {
        return hargaProduk;
    }

    public int getStokProduk() {
        return stokProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public void setHargaProduk(int hargaProduk) {
        this.hargaProduk = hargaProduk;
    }

    public void setStokProduk(int stokProduk) {
        this.stokProduk = stokProduk;
    }

    public String ToString() {
        return "Nama Produk: " + namaProduk +
               "\nHarga: " + hargaProduk +
               "\nStok: " + stokProduk;
    }
}