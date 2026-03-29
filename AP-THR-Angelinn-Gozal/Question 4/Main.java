import java.util.Scanner;

//Base Class
class Media {
    protected String judul;
    protected int tahunRilis;
    protected double harga;

    public Media(String judul, int tahunRilis, double harga) {
       
        if (judul.length() < 255) {
            this.judul = judul;
        } else {
            this.judul = "Judul Tidak Valid";
        }

       
        if (tahunRilis > 1800 && tahunRilis < 2026) {
            this.tahunRilis = tahunRilis;
        } else {
            this.tahunRilis = 0;
        }

        this.harga = harga;
    }

    public void getDescription() {
        System.out.println("Title: " + judul);
        System.out.println("releaseYear: " + tahunRilis);
        System.out.println("Price: " + (int) harga); 
    }
}

//mulai dari sini adalah subclasses
class Dvd extends Media {
    private final double durasiMenit;

    public Dvd(String judul, int tahunRilis, double harga, double durasiMenit) {
        super(judul, tahunRilis, harga);
        
        if (durasiMenit < 720) {
            this.durasiMenit = durasiMenit;
        } else {
            this.durasiMenit = 0;
        }
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Runtime: " + (int) durasiMenit + " minutes");
    }
}

class Magazine extends Media {
    private final String penulis;
    private final int jumlahHalaman;

    public Magazine(String judul, int tahunRilis, double harga, String penulis, int jumlahHalaman) {
        super(judul, tahunRilis, harga);

        if (penulis.length() < 50) {
            this.penulis = penulis;
        } else {
            this.penulis = "Penulis Anonim";
        }
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Author: " + penulis);
        System.out.println("Number of Pages: " + jumlahHalaman);
    }
}


class Vinyl extends Media {
    private final int ukuranInci;

    public Vinyl(String judul, int tahunRilis, double harga, int ukuranInci) {
        super(judul, tahunRilis, harga);
       
        if (ukuranInci <= 12) {
            this.ukuranInci = ukuranInci;
        } else {
            this.ukuranInci = 0;
        }
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Size in inches: " + ukuranInci);
    }
}

// Main Class untuk menjalankan program
public class Main {
    public static void main(String[] args) {
        try (Scanner inputUser = new Scanner(System.in)) {

        System.out.println("Bob's Physical Media Store");

        // Input untuk DVD
        System.out.println("\n[Input DVD]");
        System.out.print("Judul: "); String judulDvd = inputUser.nextLine();
        System.out.print("Tahun Rilis: "); int tahunDvd = Integer.parseInt(inputUser.nextLine());
        System.out.print("Harga: "); double hargaDvd = Double.parseDouble(inputUser.nextLine());
        System.out.print("Durasi (Menit): "); double durasiDvd = Double.parseDouble(inputUser.nextLine());

        // Input untuk Magazine
        System.out.println("\n[Input Magazine]");
        System.out.print("Judul: "); String judulMag = inputUser.nextLine();
        System.out.print("Tahun Rilis: "); int tahunMag = Integer.parseInt(inputUser.nextLine());
        System.out.print("Harga: "); double hargaMag = Double.parseDouble(inputUser.nextLine());
        System.out.print("Penulis: "); String penulisMag = inputUser.nextLine();
        System.out.print("Jumlah Halaman: "); int halamanMag = Integer.parseInt(inputUser.nextLine());

        // Input untuk Vinyl
        System.out.println("\n[Input Vinyl]");
        System.out.print("Judul: "); String judulVinyl = inputUser.nextLine();
        System.out.print("Tahun Rilis: "); int tahunVinyl = Integer.parseInt(inputUser.nextLine());
        System.out.print("Harga: "); double hargaVinyl = Double.parseDouble(inputUser.nextLine());
        System.out.print("Ukuran (Inci): "); int ukuranVinyl = Integer.parseInt(inputUser.nextLine());

        // Membuat Objek berdasarkan input
        Dvd dataDvd = new Dvd(judulDvd, tahunDvd, hargaDvd, durasiDvd);
        Magazine dataMag = new Magazine(judulMag, tahunMag, hargaMag, penulisMag, halamanMag);
        Vinyl dataVinyl = new Vinyl(judulVinyl, tahunVinyl, hargaVinyl, ukuranVinyl);

        //Output
        System.out.println("\nHasil Katalog:");
        dataDvd.getDescription();
        System.out.println();
        dataMag.getDescription();
        System.out.println();
        dataVinyl.getDescription();
        }
    }
}
