package TemanNgopi;

public class cTransaksi {

    private cPelanggan pelanggan;
    private cItemTransaksi[] daftarItem;
    private int jumlahItem;
    private int grandTotal;

    cTransaksi(cPelanggan pelanggan, int kapasitas) {
        this.pelanggan = pelanggan;
        this.daftarItem = new cItemTransaksi[kapasitas];
        this.jumlahItem = 0;
        this.grandTotal = 0;
    }

    public cPelanggan getPelanggan() {
        return pelanggan;
    }

    public int getJumlahItem() {
        return jumlahItem;
    }

    public int getGrandTotal() {
        return grandTotal;
    }

    public boolean tambahItem(cItemTransaksi item) {
        if (jumlahItem >= daftarItem.length) {
            return false;
        }

        daftarItem[jumlahItem] = item;
        jumlahItem++;
        hitungGrandTotal();
        return true;
    }

    public boolean hapusItem(int index) {
        if (index < 0 || index >= jumlahItem) {
            return false;
        }

        for (int i = index; i < jumlahItem - 1; i++) {
            daftarItem[i] = daftarItem[i + 1];
        }

        daftarItem[jumlahItem - 1] = null;
        jumlahItem--;
        hitungGrandTotal();
        return true;
    }

    private void hitungGrandTotal() {
        grandTotal = 0;
        for (int i = 0; i < jumlahItem; i++) {
            grandTotal += daftarItem[i].getSubtotal();
        }
    }

    public String tampilkanRincian() {
        String hasil = "=== RINCIAN TRANSAKSI ===\n";
        hasil += "Pelanggan: " + pelanggan.getNama() + "\n";
        hasil += "ID: " + pelanggan.getId() + "\n";
        hasil += "--------------------\n";

        if (jumlahItem == 0) {
            hasil += "Belum ada item\n";
        } else {
            for (int i = 0; i < jumlahItem; i++) {
                hasil += (i + 1) + ". " + daftarItem[i].toString() + "\n";
            }
        }

        hasil += "--------------------\n";
        hasil += "GRAND TOTAL: Rp. " + grandTotal + "\n";

        return hasil;
    }

    public String toString() {
        return "Pelanggan: " + pelanggan.getNama() + " | Total: Rp. " + grandTotal + " | Items: " + jumlahItem;
    }
}
