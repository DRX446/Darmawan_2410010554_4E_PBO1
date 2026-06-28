
import java.util.Scanner;
import java.util.InputMismatchException;

public class TokoGameVirtual {
    public static void main(String[] args) {
        // IO Sederhana: Menggunakan Scanner untuk input user 
        Scanner scanner = new Scanner(System.in);

        // Array: Array of Objects untuk menyimpan daftar game 
        Game[] katalog = new Game[3];
        
        // Object: Instansiasi objek dari class Game dan GamePremium 
        katalog[0] = new Game("Valorant Points (1000 VP)", 150000);
        katalog[1] = new Game("Steam Wallet IDR 250K", 250000);
        katalog[2] = new GamePremium("Elden Ring Deluxe Edition", 800000, "Digital Artbook & Soundtrack");

        boolean isRunning = true;
        System.out.println("===========================================");
        System.out.println("   SELAMAT DATANG DI TOKO GAME VIRTUAL   ");
        System.out.println("===========================================");

        // Perulangan: Menggunakan while loop untuk menu transaksi 
        while (isRunning) {
            System.out.println("\nKatalog Produk:");
            // Perulangan: Menggunakan for loop untuk menampilkan array
            for (int i = 0; i < katalog.length; i++) {
                System.out.println((i + 1) + ". " + katalog[i].getNamaGame());
            }
            System.out.println("4. Keluar");
            System.out.print("Pilih nomor produk yang ingin dibeli (1-4): ");

            // Error Handling: Menggunakan try-catch 
            try {
                int pilihan = scanner.nextInt();

                // Seleksi: Menggunakan if-else 
                if (pilihan >= 1 && pilihan <= 3) {
                    System.out.println("\n--- Struk Pembelian ---");
                    // Memanggil method polymorphism
                    katalog[pilihan - 1].tampilkanInfo();
                    System.out.println("-----------------------");
                    System.out.println("Transaksi Berhasil! Silakan cek inventory Anda.");
                } else if (pilihan == 4) {
                    isRunning = false;
                    System.out.println("\nTerima kasih telah berbelanja di Toko Game Virtual");
                } else {
                    System.out.println("\n[!] Pilihan tidak valid. Silakan masukkan angka 1-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] Input tidak valid! Harap masukkan angka, bukan huruf/teks.");
                scanner.next(); // Membersihkan input yang salah
            }
        }
        scanner.close();
    }
}
