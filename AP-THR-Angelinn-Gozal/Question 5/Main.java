import java.util.Scanner;
import java.util.Stack;

//Base Class
class Book {
    protected String judulBuku;
    protected String penulisBuku;
    protected int tahunTerbit;

    public Book(String judulBuku, String penulisBuku, int tahunTerbit) {
    
        if (judulBuku.length() < 255) {
            this.judulBuku = judulBuku;
        } else {
            this.judulBuku = "Judul Terlalu Panjang";
        }

       
        if (penulisBuku.length() < 50) {
            this.penulisBuku = penulisBuku;
        } else {
            this.penulisBuku = "Penulis Anonim";
        }

        
        if (tahunTerbit > 1800 && tahunTerbit < 2026) {
            this.tahunTerbit = tahunTerbit;
        } else {
            this.tahunTerbit = 2000; // Default kalau salah
        }
    }

    public void getInfo() {
        System.out.println("Title: " + judulBuku);
        System.out.println("Author: " + penulisBuku);
        System.out.println("Year of Publication: " + tahunTerbit);
    }
}

// mulai dari sini adalah subclasses
class GeneralBook extends Book {
    private final String genreBuku;

    public GeneralBook(String judulBuku, String penulisBuku, int tahunTerbit, String genreBuku) {
        super(judulBuku, penulisBuku, tahunTerbit);
        
        if (genreBuku.length() <= 30) {
            this.genreBuku = genreBuku;
        } else {
            this.genreBuku = "General";
        }
    }

    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Genre: " + genreBuku);
    }
}


class ChildrenBook extends Book {
    private final int minimalUsia;
    private final boolean memilikiVisualisasi;

    public ChildrenBook(String judulBuku, String penulisBuku, int tahunTerbit, int minimalUsia, boolean memilikiVisualisasi) {
        super(judulBuku, penulisBuku, tahunTerbit);
        
        if (minimalUsia > 3 && minimalUsia < 12) {
            this.minimalUsia = minimalUsia;
        } else {
            this.minimalUsia = 3; 
        }
        this.memilikiVisualisasi = memilikiVisualisasi;
    }

    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Minimum Age: " + minimalUsia);
        System.out.println("Has Visualisation: " + (memilikiVisualisasi ? "Yes" : "No"));
    }
}

//Min Class: CLI Program
public class Main {
    public static void main(String[] args) {
        // Objek disimpan dalam stack sesuai constraint
        Stack<Book> daftarBuku = new Stack<>();
        try (Scanner inputScanner = new Scanner(System.in)) {

        // list buku-buku yang sudah ada dalam perpustakaannn
        daftarBuku.push(new Book("How to Close the Door", "Ren", 2025));
        daftarBuku.push(new GeneralBook("Kumpulan Soal Kalkulus", "Dr. Isaac Newton", 1945, "Fantasy"));
        daftarBuku.push(new ChildrenBook("Arti Mimpi", "J. K. Rowling", 2026, 5, true));
        daftarBuku.push(new GeneralBook("Sejarah Candi Prambanan", "Anonymous", 1950, "History"));
        daftarBuku.push(new ChildrenBook("The Secret of Roblox", "J. K. Rowling", 1942, 4, true));

        int pilihan = 0;
        do {
            System.out.println("\n=== RESTORASI PERPUSTAKAAN ALEXANDRIA ===");
            System.out.println("1. Tambah Buku Baru");
            System.out.println("2. Lihat Semua Buku");
            System.out.println("3. Hapus Buku Teratas (Pop Stack)");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = Integer.parseInt(inputScanner.nextLine());

            switch (pilihan) {
                case 1:
                    System.out.println("\nPilih Tipe: (1) Biasa, (2) General, (3) Children");
                    int tipe = Integer.parseInt(inputScanner.nextLine());
                    
                    System.out.print("Judul: "); String judul = inputScanner.nextLine();
                    System.out.print("Penulis: "); String penulis = inputScanner.nextLine();
                    System.out.print("Tahun Terbit: "); int tahun = Integer.parseInt(inputScanner.nextLine());

                    switch (tipe) {
                        case 1:
                            daftarBuku.push(new Book(judul, penulis, tahun));
                            break;
                        case 2:
                            System.out.print("Genre: "); String genre = inputScanner.nextLine();
                            daftarBuku.push(new GeneralBook(judul, penulis, tahun, genre));
                            break;
                        case 3:
                            System.out.print("Min Usia (3-12): "); int usia = Integer.parseInt(inputScanner.nextLine());
                            System.out.print("Punya Visualisasi? (true/false): "); boolean visual = Boolean.parseBoolean(inputScanner.nextLine());
                            daftarBuku.push(new ChildrenBook(judul, penulis, tahun, usia, visual));
                            break;
                    }
                    System.out.println("Buku berhasil ditambahkan ke Stack!");
                    break;

                case 2:
                    System.out.println("\n--- DAFTAR BUKU DI PERPUSTAKAAN ---");
                    if (daftarBuku.isEmpty()) {
                        System.out.println("Perpustakaan kosong.");
                    } else {
                        // Menampilkan dari yang terbaru ditambahkan (Stack logic)
                        for (int i = daftarBuku.size() - 1; i >= 0; i--) {
                            daftarBuku.get(i).getInfo();
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 3:
                    if (!daftarBuku.isEmpty()) {
                        Book bukuDihapus = daftarBuku.pop();
                        System.out.println("Buku '" + bukuDihapus.judulBuku + "' telah dihapus.");
                    } else {
                        System.out.println("Tidak ada buku untuk dihapus.");
                    }
                    break;
            }
        } while (pilihan != 4);

        System.out.println("Program selesai. Keamanan perpustakaan terjamin.");
        }
    }
}