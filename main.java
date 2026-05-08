public class main {
    public static void main(String[] args) {

        // BUAT MENU
        menu coffee = new menu("kopi tomoro", 15000);
        menu bread = new menu("Roti", 12000);
        menu bunga = new menu("blueRose", 500000);

        // BUAT KASIR
        kasir kasir = new kasir();

        // TO ARRAYLIST
        kasir.addmenu(coffee);
        kasir.addmenu(bread);
        kasir.addmenu(bunga);

        // SHOW KASIR
        kasir.showCart();

        // TOTAL
        double total = kasir.getTotal();
        System.out.println("Total: " + total);

        // POLYMORPHISM
        pembayaran ngebayar = new PembayaranQris();

        ngebayar.bayar(total);
    }
}