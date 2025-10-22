package MODUL1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        //scanner
        Scanner scanner = new Scanner(System.in);
        int[] angka = {0};
        int n = 0;
        System.out.println("Masukkan jumlah angka: ");
        try {

            n = scanner.nextInt();

            angka = new int[n];
            System.out.println("Masukkan angka-angka: ");
            for (int i = 0; i < n; i++) {
                angka[i] = scanner.nextInt();
            }
        }catch (InputMismatchException e){
            System.out.println("Input tidak valid");
            return;
        }

        int total = 0;
        for (int i = 1;i < n; i++){
            total += angka[i];
        }

        double rataRata = (double) total / n;
        System.out.println("Rata-rata adalah: " + rataRata);


        scanner.close();
    }

}
