# Dokumentasi Aplikasi Coffee Shop TemanNgopi

## Deskripsi
Aplikasi ini adalah sistem manajemen coffee shop yang memungkinkan pengelolaan menu, pelanggan, dan transaksi pembelian dengan cara yang terstruktur.

## Fitur Utama

### 1. **Menu Owner**
- Placeholder untuk pengembangan lebih lanjut

### 2. **Menu Admin**
Terdiri dari dua submenu:

#### A. Edit Data Menu
- **Tambah Menu** - Menambahkan menu baru dengan nama, harga, dan stok
- **Lihat Menu** - Menampilkan daftar semua menu yang tersedia
- **Edit Harga Menu** - Mengubah harga menu yang sudah ada
- **Hapus Menu** - Menghapus menu dari sistem

#### B. Edit Data Pelanggan
- **Tambah Pelanggan** - Menambahkan pelanggan baru dengan nama, ID, dan alamat
- **Lihat Pelanggan** - Menampilkan daftar semua pelanggan
- **Ubah Alamat Pelanggan** - Mengubah alamat pelanggan
- **Hapus Pelanggan** - Menghapus pelanggan dari sistem

### 3. **Menu Customer**
Fitur transaksi pembelian dengan kemampuan:

#### A. Buat Transaksi Baru
- Memilih pelanggan dari daftar
- Menambahkan item ke keranjang belanja
- Satu transaksi dapat berisi multiple items dengan jumlah berbeda
- Menampilkan rincian belanja real-time:
  - Nama produk dan jumlah
  - Subtotal per item
  - Grand total transaksi
- Opsi untuk menghapus item dari transaksi
- Opsi untuk selesaikan atau batal transaksi

#### B. Lihat Riwayat Transaksi
- Menampilkan daftar semua transaksi yang sudah disimpan
- Menampilkan pelanggan, total, dan jumlah items per transaksi

## Struktur Class

### Master Data Classes
- **cProduk.java** - Menyimpan data produk/menu
- **cPelanggan.java** - Menyimpan data pelanggan

### Container Classes (Provider)
- **cContainerProduk.java** - Mengelola koleksi produk
- **cContainerPelanggan.java** - Mengelola koleksi pelanggan

### Transaction Classes
- **cItemTransaksi.java** - Menyimpan detail satu item dalam transaksi
- **cTransaksi.java** - Menyimpan satu transaksi lengkap dengan multiple items
- **cContainerTransaksi.java** - Mengelola koleksi transaksi

### Main Application
- **AppTemanNgopi.java** - Class utama dengan menu interface

## Cara Menggunakan

### Compile
```bash
cd src
javac TemanNgopi/*.java
```

### Run
```bash
java TemanNgopi.AppTemanNgopi
```

## Workflow Aplikasi

1. **Pertama kali menggunakan**: Admin setup data awal
   - Masuk Menu Admin >> Edit Data Menu >> Tambah menu kopi
   - Masuk Menu Admin >> Edit Data Pelanggan >> Tambah pelanggan

2. **Melakukan transaksi pembelian**: Customer membuat pesanan
   - Pilih Customer >> Buat Transaksi Baru >> Pilih pelanggan
   - Tambahkan items ke keranjang belanja
   - Lihat rincian dan grand total
   - Selesaikan transaksi

3. **Review transaksi**: Customer melihat riwayat
   - Pilih Customer >> Lihat Riwayat Transaksi

## Catatan Teknis

- Aplikasi menggunakan array untuk penyimpanan data
- Scanner untuk input dari user
- Kapasitas default: 10 menu, 10 pelanggan, 100 transaksi (modifiable)
- Semua transaksi disimpan dalam memory selama aplikasi berjalan

## Pengembangan Lebih Lanjut

- Implementasi Owner menu features
- Persistent storage (file/database)
- UI improvement
- Laporan penjualan
- Manajemen stok barang
