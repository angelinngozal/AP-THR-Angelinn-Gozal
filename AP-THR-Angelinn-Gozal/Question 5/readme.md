Program ini mengelola data buku di perpustakaan menggunakan Stack. User bisa tambah, lihat, dan hapus buku.

Cara Kerja:
1. Program menyimpan semua buku dalam Stack (LIFO).
2. Saat awal, program otomatis menambahkan 5 buku.
3. Menu utama:
- Tambah buku
- Lihat semua buku
- Hapus buku teratas
- Keluar
4. Tambah buku:
- Pilih tipe: Book, GeneralBook, atau ChildrenBook
- Input data sesuai tipe
- Buku dimasukkan ke Stack (push)
5. Lihat buku:
- Menampilkan semua buku dari yang terskhir ditambahkan
- Menggunakan loop dari atas Stack ke bawah
6. Hapus buku:
- Menghapus buku paling atas (pop)

Struktur Class
- Book: judul, penulis, tahun
- GeneralBook: tambah genre
- ChildrenBook: tambah minimal usia dan visualisasi

Konsep yang Dipakai
- Inheritance (pewarisan class)
- Method overriding (getInfo)
- Stack (push, pop, LIFO)

Output
Program menampilkan informasi buku sesuai tipe saat dilihat.

Saya menggunakan bantuan AI pada keseluruhan 