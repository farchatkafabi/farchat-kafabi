public class pelanggan {
    static int jumlahObjek = 0;
    private String nama;

    public pelanggan(String nama) {
        this.nama = nama;
        jumlahObjek++;
    }

    public static void main(String[] args) {
        pelanggan p1 = new pelanggan("Ayu");
        pelanggan p2 = new pelanggan("Bima");
        pelanggan p3 = new pelanggan("Cici");

        System.out.println("Jumlah pelanggan: " + pelanggan.jumlahObjek);
    }
}