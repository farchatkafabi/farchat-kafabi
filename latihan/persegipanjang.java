public class persegipanjang {
    private double p;
    private double l;

    public persegipanjang(double p, double l) {
        this.p = p;
        this.l = l;
    }

    public double luas() {
        return p * l;
    }

    public double keliling() {
        return 2 * (p + l);
    }

    public boolean persegi() {
        return p == l;
    }

    public static void main(String[] args) {
        persegipanjang pp = new persegipanjang(5, 5);
        System.out.println("Luas     : " + pp.luas());
        System.out.println("Keliling : " + pp.keliling());
        System.out.println("Persegi? : " + pp.persegi());
    }
}