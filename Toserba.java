/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package toserba;

/**
 *
 * @author Fauziyah
 */
import java.util.Scanner;

public class Toserba {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jmlItem;
        String[] kode = new String[100];
        String[] nama = new String[100];
        int[] harga = new int[100];
        int[] jumlahBeli = new int[100];
        int[] jumlahBayar = new int[100];
        
        System.out.println("TOKO SERBA ADA");
        System.out.println("=====================================");
        System.out.print("Masukkan Item Barang : ");
        jmlItem = input.nextInt();
        
        for (int i = 0; i < jmlItem; i++) {
            System.out.println("\nData ke " + (i + 1));

            System.out.print("Masukkan Kode : ");
            kode[i] = input.next();

            System.out.print("Masukkan Jumlah Beli : ");
            jumlahBeli[i] = input.nextInt();

            if (kode[i].equalsIgnoreCase("a001")) {
                nama[i] = "Buku  ";
                harga[i] = 3000;
            } else if (kode[i].equalsIgnoreCase("a002")) {
                nama[i] = "Pensil";
                harga[i] = 4000;
            } else if (kode[i].equalsIgnoreCase("a003")) {
                nama[i] = "Pulpen";
                harga[i] = 5000;
            } else {
                nama[i] = "Tidak Ada";
                harga[i] = 0;
            }

            jumlahBayar[i] = harga[i] * jumlahBeli[i];
        }

        System.out.println("\nTOKO SERBA ADA");
        System.out.println("=====================================================================");
        System.out.println("No\tKode\tNama Barang\tHarga\tJumlah\tBayar");
        System.out.println("=====================================================================");

        int total = 0;

        for (int i = 0; i < jmlItem; i++) {
            System.out.println(
                (i + 1) + "\t" +
                kode[i] + "\t" +
                nama[i] + "\t\t" +
                harga[i] + "\t" +
                jumlahBeli[i] + "\t" +
                jumlahBayar[i]
            );

            total += jumlahBayar[i];
        }

        System.out.println("=====================================================================");
        System.out.println("Total Bayar :\t\t\t\t\t" + total);
        System.out.println("=====================================================================");
    }
}
