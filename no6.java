
package Tugas8;
import java.util.Scanner;
public class no6 {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Banyak nilai: ");
        int n = in.nextInt();

        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            data[i] = in.nextDouble();
        }

        KumpulanNilai kn = new KumpulanNilai(data);
        Hasil h = kn.hitungRataRata();

        System.out.println("Jumlah data : " + h.jumlahData);
        System.out.println("Total       : " + h.total);
        System.out.println("Rata-rata   : " + h.rataRata);
        in.close();
    }
}
class Hasil {
    int jumlahData;
    double total;
    double rataRata;

    Hasil(int jumlahData, double total, double rataRata) {
        this.jumlahData = jumlahData;
        this.total = total;
        this.rataRata = rataRata;
    }
}

class KumpulanNilai {
    double[] nilai;
    KumpulanNilai(double... nilai) {
        this.nilai = nilai;
    }
    Hasil hitungRataRata() {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        return new Hasil(nilai.length, total, total / nilai.length);
    }
}
