class PembayaranQris extends pembayaran {

    @Override
    public void bayar(double total) {
        System.out.println("Bayar pake QRIS: " + total);
    }
}