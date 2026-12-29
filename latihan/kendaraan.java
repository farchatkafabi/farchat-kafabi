public class kendaraan {
    private String merk;
    private String model;
    private int tahunBuat;

    public kendaraan(String merk, String model, int tahunBuat) {
        this.merk = merk;
        this.model = model;
        this.tahunBuat = tahunBuat;
    }

    public int umur(int tahunIni) {
        return tahunIni - tahunBuat;
    }

    @Override
    public String toString() {
        return merk + " " + model + " (" + tahunBuat + ")";
    }

    public static void main(String[] args) {
        kendaraan k = new kendaraan("Toyota", "Avanza", 2020);
        System.out.println(k);
        System.out.println("Umur: " + k.umur(2026) + " tahun");
    }
}