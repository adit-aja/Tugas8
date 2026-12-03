
package Tugas8;

import java.util.Scanner;
public class no4 {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Harga barang: ");
        double harga = in.nextDouble();
        System.out.print("Jumlah barang: ");
        int jumlah = in.nextInt();
        System.out.print("Diskon (%): ");
        double diskon = in.nextDouble();
        System.out.println();

        System.out.println("1) Hanya harga barang");
        new Kasir(harga).tampil();

        System.out.println("2) Harga dan jumlah barang");
        new Kasir(harga, jumlah).tampil();

        System.out.println("3) Data lengkap");
        new Kasir(harga, jumlah, diskon).tampil();
    }
}
class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon;   
    double total;

    Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
        hitungTotal();
    }
    Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
        hitungTotal();
    }
    Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
        hitungTotal();
    }
    private void hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        total = subtotal - (subtotal * diskon / 100);
    }
    void tampil() {
        System.out.println("Harga barang  : Rp" + hargaBarang);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total harga   : Rp" + total);
        System.out.println("-----------------------------");
    }
}
