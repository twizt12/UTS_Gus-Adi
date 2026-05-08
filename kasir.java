import java.util.ArrayList;

public class kasir {

    private ArrayList<menu> menus = new ArrayList<>();
    private double total;

    // ADD menu
    public void addmenu(menu menu) {
        menus.add(menu);
    }

    // SHOW KASIR
    public void showCart() {
        System.out.println("=== Dalam Keranjang ===");

        for (menu menu : menus) {
            System.out.println(menu.getItemMenu() + " - " + menu.getHarga());
        }
    }

    // TOTAL
    public double getTotal() {

        total = 0;

        for (menu menu : menus) {
            total += menu.getHarga();
        }

        return total;
    }
}