
// Encapsulation: Menggunakan private modifier 
public class Game {
    // Atribut 
    private String namaGame;
    private double harga;

    // Constructor 
    public Game(String namaGame, double harga) {
        this.namaGame = namaGame;
        this.harga = harga;
    }

    // Accessor / Getter
    public String getNamaGame() {
        return namaGame;
    }

    public double getHarga() {
        return harga;
    }

    // Mutator / Setter 
    public void setNamaGame(String namaGame) {
        this.namaGame = namaGame;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Polymorphism: Method utama yang akan di-override 
    public void tampilkanInfo() {
        System.out.println("Nama Item : " + namaGame);
        System.out.println("Harga     : Rp " + harga);
    }
}
