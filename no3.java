
package Tugas8;

import java.util.Scanner;
public class no3 {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int n = in.nextInt();

        Biner b = new Biner();
        System.out.println("Biner dari " + n + " adalah " + b.konversi(n));
    }
}
   
class Biner {
    String konversi(int desimal) {
        if (desimal == 0) return "0";
        String biner = "";
        int n = desimal;
        while (n > 0) {
            biner = (n % 2) + biner;
            n /= 2;
        }
        return biner;
    }
}
