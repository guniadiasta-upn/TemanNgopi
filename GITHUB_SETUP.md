# Panduan Push ke GitHub

Repository local sudah siap. Ikuti langkah-langkah berikut untuk share project Anda di GitHub:

## Langkah 1: Buat Repository di GitHub

1. Buka https://github.com/new
2. Isi nama repository (contoh: `TemanNgopi`)
3. Tulis deskripsi: "Coffee Shop Management System - Sistem Manajemen Menu, Pelanggan, dan Transaksi"
4. Pilih **Public** (agar bisa di-share dengan link)
5. Jangan centang "Initialize this repository with a README" (karena sudah punya)
6. Click **Create repository**

## Langkah 2: Push ke GitHub

Setelah repository di GitHub dibuat, akan muncul instruksi. Copy dan paste perintah berikut di terminal:

```bash
cd /Users/guniadiasta/Desktop/kuliah/sem2/bp2/TemanNgopi

# Tambah remote GitHub (ganti USERNAME dengan username GitHub Anda)
git remote add origin https://github.com/USERNAME/TemanNgopi.git

# Rename branch ke main (jika belum)
git branch -M main

# Push ke GitHub
git push -u origin main
```

Contoh dengan username `guniadiasta`:
```bash
git remote add origin https://github.com/guniadiasta/TemanNgopi.git
git branch -M main
git push -u origin main
```

## Langkah 3: Share Link

Setelah berhasil push, link repository Anda adalah:
```
https://github.com/USERNAME/TemanNgopi
```

Contoh: `https://github.com/guniadiasta/TemanNgopi`

Anda bisa share link tersebut kepada siapa saja untuk membuka project di browser.

## Untuk Clone (Download) Project

Orang lain bisa clone project dengan:
```bash
git clone https://github.com/USERNAME/TemanNgopi.git
cd TemanNgopi
cd src
javac TemanNgopi/*.java
java TemanNgopi.AppTemanNgopi
```

## Status Git Local Saat Ini

✅ Repository sudah diinisialisasi
✅ Semua file sudah di-stage dan di-commit
✅ Siap untuk di-push ke GitHub

## Verifikasi Status

Jalankan di terminal:
```bash
cd /Users/guniadiasta/Desktop/kuliah/sem2/bp2/TemanNgopi
git status
git log --oneline
```

Expected output:
```
On branch main
nothing to commit, working tree clean
d97f1ac (HEAD -> main) Initial commit: TemanNgopi Coffee Shop Management System
```

## Tips Tambahan

### Jika Menggunakan Auth Token (Recommended)
GitHub sekarang lebih suka menggunakan personal access token daripada password.
1. Generate token: https://github.com/settings/tokens
2. Gunakan token sebagai password saat git push

### Membuat Commit Baru Setelah Push
```bash
# Edit file yang diperlukan
# Kemudian:
git add .
git commit -m "Deskripsi perubahan"
git push
```

### Setup SSH (Optional, untuk kemudahan)
Jika ingin push tanpa input password setiap kali, setup SSH keys:
https://docs.github.com/en/authentication/connecting-to-github-with-ssh
