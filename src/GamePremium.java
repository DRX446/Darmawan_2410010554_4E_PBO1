
// Inheritance: Class GamePremium mewarisi sifat dari class Game 
public class GamePremium extends Game {
    private String bonusItem;

    public GamePremium(String namaGame, double harga, String bonusItem) {
        super(namaGame, harga); // Memanggil constructor dari Superclass
        this.bonusItem = bonusItem;
    }

    public String getBonusItem() {
        return bonusItem;
    }

    public void setBonusItem(String bonusItem) {
        this.bonusItem = bonusItem;
    }

    // Polymorphism: Overriding method dari class induk 
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Bonus     : " + bonusItem);
    }
}
