Program ini membuat dan menampilkan katalog media berupa DVD, Magazine, dan Vinyl. Setiap item memiliki data dan aturan masing-masing.

Cara Kerja

1. Program meminta input untuk 3 jenis media:
- DVD: judul, tahun rilis, harga, durasi
- Magazine: judul, tahun rilis, harga, penulis, jumlah halaman
- Vinyl: judul, tahun rilis, harga, ukuran
2. Program melakukan validasi:
- Judul < 255 karakter
- Tahun rilis antara 1801–2025
- Durasi < 720 menit
- Penulis < 50 karakter
- Ukuran vinyl ≤ 12 inci
3. Program membuat objek:
- Dvd, Magazine, dan Vinyl dari class Media
4. Method overriding digunakan:
- Setiap subclass menambahkan info khusus di getDescription()
5. Program menampilkan hasil:
- Title, releaseYear, price
- Tambahan sesuai jenis media
    - DVD: runtime
    - Magazine: author, number of pages
    - Vinyl: size

Output
Program menampilkan deskripsi lengkap setiap media sesuai data yang diinput.