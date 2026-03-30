package TemanNgopi;

public class cContainerProduk {

    private cProduk[] daftarProduk;
    private int jumlahProduk;

    cContainerProduk(int kapasitas) {
        daftarProduk = new cProduk[kapasitas];
        jumlahProduk = 0;
    }

    public boolean tambahProduk(cProduk produk) {
        if (jumlahProduk >= daftarProduk.length) {
            return false;
        }

        daftarProduk[jumlahProduk] = produk;
        jumlahProduk++;
        return true;
    }

    public int getJumlahProduk() {
        return jumlahProduk;
    }

    public cProduk getProduk(int index) {
        if (index < 0 || index >= jumlahProduk) {
            return null;
        }
        return daftarProduk[index];
    }

    public boolean ubahProduk(int index, String namaBaru, int hargaBaru, int stokBaru) {
        if (index < 0 || index >= jumlahProduk) {
            return false;
        }

        daftarProduk[index].setNamaProduk(namaBaru);
        daftarProduk[index].setHargaProduk(hargaBaru);
        daftarProduk[index].setStokProduk(stokBaru);
        return true;
    }

    public boolean ubahHargaProduk(int index, int hargaBaru) {
        if (index < 0 || index >= jumlahProduk) {
            return false;
        }

        daftarProduk[index].setHargaProduk(hargaBaru);
        return true;
    }

    public boolean hapusProduk(int index) {
        if (index < 0 || index >= jumlahProduk) {
            return false;
        }

        for (int i = index; i < jumlahProduk - 1; i++) {
            daftarProduk[i] = daftarProduk[i + 1];
        }

        daftarProduk[jumlahProduk - 1] = null;
        jumlahProduk--;
        return true;
    }

    public String lihatSemuaProduk() {
        if (jumlahProduk == 0) {
            return "Data menu kosong";
        }

        String hasil = "=== Daftar Menu ===\n";
        for (int i = 0; i < jumlahProduk; i++) {
            hasil += "Menu ke-" + (i + 1) + "\n";
            hasil += daftarProduk[i].ToString() + "\n";
            hasil += "--------------------\n";
        }

        return hasil;
    }
}