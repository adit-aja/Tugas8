
package Tugas8;
import java.util.Scanner;
public class no2{
     public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int bilangan = in.nextInt();
        System.out.print("Masukkan pangkat: ");
        int pangkat = in.nextInt();

        Pangkat p = new Pangkat();
        System.out.println(bilangan + " ^ " + pangkat + " = " + p.hitung(bilangan, pangkat));
        in.close();
    }
}

class Pangkat {
    double hitung(double bilangan, int pangkat){
        int hasil = 1;
        for (int i = 0; i < Math.abs(pangkat); i++) {
            hasil *= bilangan;
        }
        return pangkat < 0 ? 1 / hasil : hasil;
    }
}

