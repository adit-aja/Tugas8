
package Tugas8;

import java.util.Scanner;
public class no1{
    public static void main(String[] args){
        Scanner n1 = new Scanner(System.in);
        Faktorial f = new Faktorial();
        System.out.print("Masukkan bilangan: ");
        int n = n1.nextInt();

        if (n < 0){
            System.out.println("Faktorial tidak ada karena negatif.");
        } else{
            f.hitung(n);
        }
    }
}

class Faktorial{
    void hitung(int n){
        long hasil = 1;
        for (int i = 2; i <= n; i++){
            hasil *= i;
        }
       System.out.println(n + "! = " + hasil);
    }
}

