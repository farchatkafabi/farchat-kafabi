public class lingkaran {
    private double jariJari;

    public lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    public double keliling() {
        return 2 * Math.PI * jariJari;
    }

    public static void main(String[] args) {
        lingkaran l = new lingkaran(7);
        System.out.printf("Luas     : %.2f%n", l.luas());
        System.out.printf("Keliling : %.2f%n", l.keliling());
    }
}