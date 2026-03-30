package TemanNgopi;

public class cContainerPelanggan {

    private cPelanggan[] daftarPelanggan;
    private int jumlahPelanggan;
    private int idOtomatis;

    cContainerPelanggan(int kapasitas) {
        daftarPelanggan = new cPelanggan[kapasitas];
        jumlahPelanggan = 0;
        idOtomatis = 1;
    }

    public boolean tambahPelanggan(cPelanggan pelanggan) {
        if (jumlahPelanggan >= daftarPelanggan.length) {
            return false;
        }

        pelanggan.setIdPembeli(String.valueOf(idOtomatis));
        idOtomatis++;

        daftarPelanggan[jumlahPelanggan] = pelanggan;
        jumlahPelanggan++;
        return true;
    }

    public int getJumlahPelanggan() {
        return jumlahPelanggan;
    }

    public cPelanggan getPelanggan(int index) {
        if (index < 0 || index >= jumlahPelanggan) {
            return null;
        }
        return daftarPelanggan[index];
    }

    public boolean ubahAlamatPelanggan(int index, String alamatBaru) {
        if (index < 0 || index >= jumlahPelanggan) {
            return false;
        }

        daftarPelanggan[index].setAlamatPembeli(alamatBaru);
        return true;
    }

    public boolean ubahDataPelanggan(int index, String namaBaru, String alamatBaru) {
        if (index < 0 || index >= jumlahPelanggan) {
            return false;
        }

        daftarPelanggan[index].setNamaPembeli(namaBaru);
        daftarPelanggan[index].setAlamatPembeli(alamatBaru);
        return true;
    }

    public boolean hapusPelanggan(int index) {
        if (index < 0 || index >= jumlahPelanggan) {
            return false;
        }

        for (int i = index; i < jumlahPelanggan - 1; i++) {
            daftarPelanggan[i] = daftarPelanggan[i + 1];
        }

        daftarPelanggan[jumlahPelanggan - 1] = null;
        jumlahPelanggan--;
        return true;
    }

    public String lihatSemuaPelanggan() {
        if (jumlahPelanggan == 0) {
            return "Data pelanggan kosong";
        }

        String hasil = "=== Daftar Pelanggan ===\n";
        for (int i = 0; i < jumlahPelanggan; i++) {
            hasil += "Pelanggan ke-" + (i + 1) + "\n";
            hasil += daftarPelanggan[i].ToString() + "\n";
            hasil += "--------------------\n";
        }

        return hasil;
    }
}