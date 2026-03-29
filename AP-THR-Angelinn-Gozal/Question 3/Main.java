import java.util.Scanner;

// Kelas Dasar (Base Class)
class Food {
    protected String namaMakanan;
    protected int hargaDasar;
    protected int biayaTenagaKerja = 5000;

    public Food(String namaMakanan, int hargaDasar) {
        this.namaMakanan = namaMakanan;
        this.hargaDasar = hargaDasar;
    }

    // Method untuk menghitung harga (Base Price + Labour Cost)
    public int hitungHarga() {
        return hargaDasar + biayaTenagaKerja;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama: " + namaMakanan);
        System.out.println("Harga: " + hitungHarga());
        System.out.println();
    }
}

// Subclass untuk Menu Reguler
class RegularMenu extends Food {
    private final int pajakReguler = 10000;

    public RegularMenu(String namaMakanan, int hargaDasar) {
        super(namaMakanan, hargaDasar);
    }

    // Method Overriding untuk menambah pajak reguler
    @Override
    public int hitungHarga() {
        return super.hitungHarga() + pajakReguler;
    }
}

// Subclass untuk Menu Spesial
class SpecialMenu extends Food {
    private final int pajakSpesial = 20000;

    public SpecialMenu(String namaMakanan, int hargaDasar) {
        super(namaMakanan, hargaDasar);
    }

    // Method Overriding untuk menambah pajak spesial
    @Override
    public int hitungHarga() {
        return super.hitungHarga() + pajakSpesial;
    }
}

// Main Class 
public class Main
 {
    public static void main(String[] args) {
        try (Scanner inputScanner = new Scanner(System.in)) {
            // Input untuk food biasa
            System.out.println("Masukkan Data Makanan Biasa:");
            System.out.print("Nama Makanan: ");
            String namaFood = inputScanner.nextLine();
            System.out.print("Harga Dasar: ");
            int hargaFood = Integer.parseInt(inputScanner.nextLine());

            // Input untuk regular menu
            System.out.println("\nMasukkan Data Menu Reguler:");
            System.out.print("Nama Makanan: ");
            String namaReguler = inputScanner.nextLine();
            System.out.print("Harga Dasar: ");
            int hargaReguler = Integer.parseInt(inputScanner.nextLine());

            // Input untuk special menu
            System.out.println("\nMasukkan Menu Spesial:");
            System.out.print("Nama Makanan: ");
            String namaSpesial = inputScanner.nextLine();
            System.out.print("Harga Dasar: ");
            int hargaSpesial = Integer.parseInt(inputScanner.nextLine());

            // Validasi batasan harga dasar di bawah 1.000.000
            if (hargaFood >= 1000000 || hargaReguler >= 1000000 || hargaSpesial >= 1000000) {
                System.out.println("\n[Peringatan] Harga dasar harus di bawah 1.000.000!");
            } else {
                // buat Objek
                Food makananBiasa = new Food(namaFood, hargaFood);
                RegularMenu menuReguler = new RegularMenu(namaReguler, hargaReguler);
                SpecialMenu menuSpesial = new SpecialMenu(namaSpesial, hargaSpesial);

                //output
                System.out.println("\n Hasil:");
                makananBiasa.tampilkanInformasi();
                menuReguler.tampilkanInformasi();
                menuSpesial.tampilkanInformasi();
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Input harga harus berupa angka bulat (Integer)!");
        }
    }
}