package TemanNgopi;

public class cContainerTransaksi {

    private cTransaksi[] daftarTransaksi;
    private int jumlahTransaksi;

    cContainerTransaksi(int kapasitas) {
        daftarTransaksi = new cTransaksi[kapasitas];
        jumlahTransaksi = 0;
    }

    public boolean tambahTransaksi(cTransaksi transaksi) {
        if (jumlahTransaksi >= daftarTransaksi.length) {
            return false;
        }

        daftarTransaksi[jumlahTransaksi] = transaksi;
        jumlahTransaksi++;
        return true;
    }

    public int getJumlahTransaksi() {
        return jumlahTransaksi;
    }

    public cTransaksi getTransaksi(int index) {
        if (index < 0 || index >= jumlahTransaksi) {
            return null;
        }
        return daftarTransaksi[index];
    }

    public boolean hapusTransaksi(int index) {
        if (index < 0 || index >= jumlahTransaksi) {
            return false;
        }

        for (int i = index; i < jumlahTransaksi - 1; i++) {
            daftarTransaksi[i] = daftarTransaksi[i + 1];
        }

        daftarTransaksi[jumlahTransaksi - 1] = null;
        jumlahTransaksi--;
        return true;
    }

    public String lihatSemuaTransaksi() {
        if (jumlahTransaksi == 0) {
            return "Data transaksi kosong";
        }

        String hasil = "=== Daftar Transaksi ===\n";
        for (int i = 0; i < jumlahTransaksi; i++) {
            hasil += "Transaksi ke-" + (i + 1) + ": " + daftarTransaksi[i].toString() + "\n";
        }

        return hasil;
    }
}
