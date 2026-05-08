public class menu {

    private String itemMenu;
    private double harga;

    // CONSTRUCTOR
    public menu(String itemMenu, double harga) {
        this.itemMenu = itemMenu;
        this.harga = harga;
    }

    // GETTER
    public String getItemMenu() {
        return itemMenu;
    }

    public double getHarga() {
        return harga;
    }
}