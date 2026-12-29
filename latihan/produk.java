public class produk {
    private String nama;
    private int stok;

    public produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > stok) {
            return false;
        }
        stok -= jumlah;
        return true;
    }

    public void tampil() {
        System.out.println(nama + " | stok " + stok);
    }

    public static void main(String[] args) {
        produk[] daftar = new produk[3];
        daftar[0] = new produk("Susu", 20);
        daftar[1] = new produk("Roti", 15);
        daftar[2] = new produk("Teh", 30);

        System.out.println("Kurangi 5 Susu  : " + daftar[0].kurangiStok(5));
        System.out.println("Kurangi 20 Roti : " + daftar[1].kurangiStok(20));
        System.out.println("Kurangi 10 Teh  : " + daftar[2].kurangiStok(10));

        System.out.println("\nSisa stok:");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampil();
        }
    }
}