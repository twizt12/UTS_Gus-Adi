class pembayaranCash extends pembayaran {

    @Override
    public void bayar(double total) {
        System.out.println("Bayar pakai Cash: " + total);
    }
}