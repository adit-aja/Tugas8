
package Tugas8;

public class no7 {
      public static void main(String[] args) {
        int[] angka = new int[5];
        Barisan b = new Barisan();

        System.out.print("Sebelum diisi : ");
        b.tampil(angka);

        b.isi(angka);  

        System.out.print("Sesudah diisi : ");
        b.tampil(angka);
    }
}
class Barisan {
    void isi(int[] arr) {
        arr[0] = 6;
        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i - 1] * 2;
        }
    }

    void tampil(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("}");
    }
}
