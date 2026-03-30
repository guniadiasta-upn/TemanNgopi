package TemanNgopi;

public class cItemTransaksi {

    private cProduk produk;
    private int jumlah;
    private int subtotal;

    cItemTransaksi() {
    }

    cItemTransaksi(cProduk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
        this.subtotal = produk.getHargaProduk() * jumlah;
    }

    public cProduk getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getSubtotal() {
        return subtotal;
    }

    public String toString() {
        return produk.getNamaProduk() + " x " + jumlah + " = Rp. " + subtotal;
    }
}
