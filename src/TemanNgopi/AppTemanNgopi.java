package TemanNgopi;
import java.util.Scanner;

public class AppTemanNgopi {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        cContainerProduk dataMenu = new cContainerProduk(10);
        cContainerPelanggan dataPelanggan = new cContainerPelanggan(10);
        cContainerTransaksi dataTransaksi = new cContainerTransaksi(100);
        inisialisasiMenuAwal(dataMenu);

        int pilihUtama = 0;

        do {
            System.out.println("\n========================================");
            System.out.println("==== APLIKASI COFFEE SHOP TEMANNGOPI ====");
            System.out.println("========================================");
            System.out.println("1. Owner");
            System.out.println("2. Admin");
            System.out.println("3. Customer");
            System.out.println("4. Exit");
            System.out.print("Pilih role: ");

            pilihUtama = scanner.nextInt();
            scanner.nextLine();

            switch (pilihUtama) {

                case 1:
                    menuOwner();
                    break;

                case 2:
                    menuAdmin(scanner, dataMenu, dataPelanggan);
                    break;

                case 3:
                    menuCustomer(scanner, dataMenu, dataPelanggan, dataTransaksi);
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan aplikasi TemanNgopi!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihUtama != 4);

        scanner.close();
    }

    static void menuOwner() {
        System.out.println("\n=== Menu Owner ===");
        System.out.println("Menu owner sedang dalam pengembangan");
    }

    static void inisialisasiMenuAwal(cContainerProduk dataMenu) {
        dataMenu.tambahProduk(new cProduk("Americano", 20000, 15));
        dataMenu.tambahProduk(new cProduk("Cafe Latte", 23000, 12));
        dataMenu.tambahProduk(new cProduk("Cappuccino", 22000, 10));
    }

    static void menuAdmin(Scanner scanner, cContainerProduk dataMenu, cContainerPelanggan dataPelanggan) {
        int pilihan = 0;

        do {
            System.out.println("\n=== Menu Admin ===");
            System.out.println("1. Edit Data Menu");
            System.out.println("2. Edit Data Pelanggan");
            System.out.println("3. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    menuEditMenu(scanner, dataMenu);
                    break;

                case 2:
                    menuEditPelanggan(scanner, dataPelanggan);
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 3);
    }

    static void menuEditMenu(Scanner scanner, cContainerProduk dataMenu) {
        int pilihan = 0;

        do {
            System.out.println("\n=== Edit Data Menu ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Lihat Menu");
            System.out.println("3. Edit Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih menu: ");

            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.print("Nama Menu = ");
                    String nm = scanner.nextLine();

                    System.out.print("Harga = ");
                    int hr = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Stok = ");
                    int st = scanner.nextInt();
                    scanner.nextLine();

                    cProduk menuBaru = new cProduk(nm, hr, st);
                    boolean berhasilTambahMenu = dataMenu.tambahProduk(menuBaru);

                    if (berhasilTambahMenu) {
                        System.out.println("Menu berhasil ditambahkan");
                    } else {
                        System.out.println("Gagal menambah menu, container penuh");
                    }

                    break;

                case 2:
                    System.out.println(dataMenu.lihatSemuaProduk());
                    break;

                case 3:
                    if (dataMenu.getJumlahProduk() == 0) {
                        System.out.println("Data menu masih kosong");
                        break;
                    }

                    System.out.println(dataMenu.lihatSemuaProduk());
                    System.out.print("Pilih nomor menu yang akan diedit: ");
                    int nomorMenu = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nama baru = ");
                    String namaBaru = scanner.nextLine();

                    System.out.print("Harga Baru = ");
                    hr = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Stok Baru = ");
                    int stokBaru = scanner.nextInt();
                    scanner.nextLine();

                    boolean berhasilUbahMenu = dataMenu.ubahProduk(nomorMenu - 1, namaBaru, hr, stokBaru);

                    if (berhasilUbahMenu) {
                        System.out.println("Menu berhasil diubah");
                    } else {
                        System.out.println("Nomor menu tidak valid");
                    }

                    break;

                case 4:
                    if (dataMenu.getJumlahProduk() == 0) {
                        System.out.println("Data menu masih kosong");
                        break;
                    }

                    System.out.println(dataMenu.lihatSemuaProduk());
                    System.out.print("Pilih nomor menu yang akan dihapus: ");
                    nomorMenu = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Yakin hapus? (Y/N): ");
                    String hapus = scanner.nextLine();

                    if (hapus.equalsIgnoreCase("Y")) {
                        boolean berhasilHapusMenu = dataMenu.hapusProduk(nomorMenu - 1);
                        if (berhasilHapusMenu) {
                            System.out.println("Menu dihapus");
                        } else {
                            System.out.println("Nomor menu tidak valid");
                        }
                    } else {
                        System.out.println("Menu tidak dihapus");
                    }

                    break;

                case 5:
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 5);
    }

    static void menuEditPelanggan(Scanner scanner, cContainerPelanggan dataPelanggan) {
        int pilihan = 0;

        do {
            System.out.println("\n=== Edit Data Pelanggan ===");
            System.out.println("1. Lihat Pelanggan");
            System.out.println("2. Edit Data Pelanggan");
            System.out.println("3. Hapus Pelanggan");
            System.out.println("4. Kembali");
            System.out.print("Pilih menu: ");

            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.println(dataPelanggan.lihatSemuaPelanggan());
                    break;

                case 2:
                    if (dataPelanggan.getJumlahPelanggan() == 0) {
                        System.out.println("Data pelanggan belum ada");
                    } else {
                        System.out.println(dataPelanggan.lihatSemuaPelanggan());
                        System.out.print("Pilih nomor pelanggan yang akan diedit: ");
                        int nomorPelanggan = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Nama baru = ");
                        String namaBaru = scanner.nextLine();

                        System.out.print("Alamat baru = ");
                        String alamatBaru = scanner.nextLine();

                        boolean berhasilUbahData = dataPelanggan.ubahDataPelanggan(nomorPelanggan - 1,
                                namaBaru, alamatBaru);

                        if (berhasilUbahData) {
                            System.out.println("Data pelanggan berhasil diubah");
                        } else {
                            System.out.println("Nomor pelanggan tidak valid");
                        }
                    }

                    break;

                case 3:
                    if (dataPelanggan.getJumlahPelanggan() == 0) {
                        System.out.println("Data pelanggan belum ada");
                    } else {
                        System.out.println(dataPelanggan.lihatSemuaPelanggan());
                        System.out.print("Pilih nomor pelanggan yang akan dihapus: ");
                        int nomorPelanggan = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Yakin hapus? (Y/N): ");
                        String hapus = scanner.nextLine();

                        if (hapus.equalsIgnoreCase("Y")) {
                            boolean berhasilHapusPelanggan = dataPelanggan.hapusPelanggan(nomorPelanggan - 1);
                            if (berhasilHapusPelanggan) {
                                System.out.println("Pelanggan dihapus");
                            } else {
                                System.out.println("Nomor pelanggan tidak valid");
                            }
                        } else {
                            System.out.println("Pelanggan tidak dihapus");
                        }
                    }

                    break;

                case 4:
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 4);
    }

    static void menuCustomer(Scanner scanner, cContainerProduk dataMenu, cContainerPelanggan dataPelanggan,
            cContainerTransaksi dataTransaksi) {
        int pilihan = 0;

        do {
            System.out.println("\n=== Menu Customer ===");
            System.out.println("1. Buat Pelanggan Baru + Transaksi");
            System.out.println("2. Lihat Riwayat Transaksi");
            System.out.println("3. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    buatPelangganDanTransaksi(scanner, dataMenu, dataPelanggan, dataTransaksi);
                    break;

                case 2:
                    System.out.println(dataTransaksi.lihatSemuaTransaksi());
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 3);
    }

    static void buatPelangganDanTransaksi(Scanner scanner, cContainerProduk dataMenu, cContainerPelanggan dataPelanggan,
            cContainerTransaksi dataTransaksi) {

        if (dataMenu.getJumlahProduk() == 0) {
            System.out.println("Data menu belum ada. Silakan buat data menu terlebih dahulu.");
            return;
        }

        System.out.println("=== Data Customer Transaksi ===");
        System.out.print("Nama customer = ");
        String namaCustomer = scanner.nextLine();
        System.out.print("Alamat customer = ");
        String alamatCustomer = scanner.nextLine();

        cPelanggan pelangganTransaksi = new cPelanggan(namaCustomer, alamatCustomer);
        boolean berhasilTambahPelanggan = dataPelanggan.tambahPelanggan(pelangganTransaksi);

        if (!berhasilTambahPelanggan) {
            System.out.println("Gagal membuat data customer, kapasitas pelanggan penuh");
            return;
        }

        System.out.println("Data customer tersimpan dengan ID: " + pelangganTransaksi.getId());
        System.out.println("Lanjut ke proses transaksi...");

        cTransaksi transaksiBaruTransaksi = new cTransaksi(pelangganTransaksi, 20);

        int subPilihan = 0;
        do {
            System.out.println("\n" + transaksiBaruTransaksi.tampilkanRincian());
            System.out.println("\n=== Menu Transaksi ===");
            System.out.println("1. Tambah Item");
            System.out.println("2. Hapus Item");
            System.out.println("3. Selesaikan Transaksi");
            System.out.println("4. Batal Transaksi");
            System.out.print("Pilih menu: ");

            subPilihan = scanner.nextInt();
            scanner.nextLine();

            switch (subPilihan) {
                case 1:
                    System.out.println(dataMenu.lihatSemuaProduk());
                    System.out.print("Pilih nomor menu: ");
                    int nomorMenu = scanner.nextInt();
                    scanner.nextLine();

                    if (nomorMenu < 1 || nomorMenu > dataMenu.getJumlahProduk()) {
                        System.out.println("✗ Nomor menu tidak valid");
                        break;
                    }

                    System.out.print("Jumlah: ");
                    int jumlah = scanner.nextInt();
                    scanner.nextLine();

                    if (jumlah <= 0) {
                        System.out.println("✗ Jumlah harus lebih dari 0");
                        break;
                    }

                    cProduk produkPilihan = dataMenu.getProduk(nomorMenu - 1);
                    cItemTransaksi itemBaru = new cItemTransaksi(produkPilihan, jumlah);

                    if (transaksiBaruTransaksi.tambahItem(itemBaru)) {
                        System.out.println("✓ Item berhasil ditambahkan");
                    } else {
                        System.out.println("✗ Gagal menambah item, kapasitas penuh");
                    }

                    break;

                case 2:
                    if (transaksiBaruTransaksi.getJumlahItem() == 0) {
                        System.out.println("Belum ada item dalam transaksi");
                        break;
                    }

                    System.out.println(transaksiBaruTransaksi.tampilkanRincian());
                    System.out.print("Pilih nomor item yang akan dihapus: ");
                    int nomorItem = scanner.nextInt();
                    scanner.nextLine();

                    if (transaksiBaruTransaksi.hapusItem(nomorItem - 1)) {
                        System.out.println("✓ Item berhasil dihapus");
                    } else {
                        System.out.println("✗ Nomor item tidak valid");
                    }

                    break;

                case 3:
                    if (transaksiBaruTransaksi.getJumlahItem() == 0) {
                        System.out.println("✗ Transaksi tidak bisa diselesaikan, belum ada item");
                        break;
                    }

                    boolean berhasilTambahTransaksi = dataTransaksi.tambahTransaksi(transaksiBaruTransaksi);

                    if (berhasilTambahTransaksi) {
                        System.out.println("\n" + transaksiBaruTransaksi.tampilkanRincian());
                        System.out.println("\n✓ Transaksi berhasil disimpan!");
                        subPilihan = 3;
                    } else {
                        System.out.println("✗ Gagal menyimpan transaksi, kapasitas penuh");
                    }

                    break;

                case 4:
                    System.out.println("Transaksi dibatalkan");
                    subPilihan = 4;
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (subPilihan != 3 && subPilihan != 4);
    }
}