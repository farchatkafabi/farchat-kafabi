import java.util.Scanner;

public class tugasweek10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = new int[5];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
            angka[i] = input.nextInt();
        }

        int jumlah = 0;
        int indeksTerbesar = 0;
        int indeksTerkecil = 0;

        for (int i = 0; i < angka.length; i++) {
            jumlah += angka[i];

            if (angka[i] > angka[indeksTerbesar]) {
                indeksTerbesar = i;
            }
            if (angka[i] < angka[indeksTerkecil]) {
                indeksTerkecil = i;
            }
        }

        double rataRata = (double) jumlah / angka.length;
        System.out.println("\nJumlah: " + jumlah);
        System.out.println("Rata-rata: " + rataRata);

        System.out.println("\nElemen genap beserta indeksnya:");
        boolean adaElemenGenap = false;
        for (int i = 0; i < angka.length; i++) {
            if (angka[i] % 2 == 0) {
                System.out.println("Indeks " + i + ": " + angka[i]);
                adaElemenGenap = true;
            }
        }
        if (!adaElemenGenap) {
            System.out.println("Tidak ada elemen genap.");
        }

        System.out.println("\nNilai terbesar: " + angka[indeksTerbesar]
                + " (indeks " + indeksTerbesar + ")");
        System.out.println("Nilai terkecil: " + angka[indeksTerkecil]
                + " (indeks " + indeksTerkecil + ")");

        System.out.print("\nMasukkan angka yang dicari: ");
        int angkaDicari = input.nextInt();
        int indeksDitemukan = -1;

        for (int i = 0; i < angka.length; i++) {
            if (angka[i] == angkaDicari) {
                indeksDitemukan = i;
                break;
            }
        }

        if (indeksDitemukan != -1) {
            System.out.println("Angka " + angkaDicari + " ditemukan pada indeks "
                    + indeksDitemukan + ".");
        } else {
            System.out.println("Angka " + angkaDicari + " tidak ditemukan.");
        }

        input.close();
    }
}
