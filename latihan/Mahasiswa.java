public class Mahasiswa {
    private String nama;
    private double ipk;

    public Mahasiswa(String nama, double ipk) {
        this.nama = nama;
        setIpk(ipk);
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK tidak valid: " + ipk);
        }
    }

    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa("Ayu", 3.5);
        m.setIpk(5.2); // ditolak
        m.setIpk(3.9); // diterima
        System.out.println(m.nama + " IPK " + m.getIpk());
    }
}