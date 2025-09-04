/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w2s3;

/**
 *
 * @author ASUS
 */

import java.util.ArrayList;
import java.util.Arrays;

public class RestoranMain {
    public static void main(String[] args) {
        ArrayList<String> menuAwal = new ArrayList<>(Arrays.asList("Nasi Goreng", "Bakso", "Mie kuah"));

        Restoran restoranSaya = new Restoran(
                "Warung Makan SBB",
                "Jl. Sitoluama. 1 warna oren, Toba, Sumatera Utara",
                2001,
                "Makanan berat untuk anak Del Wellll",
                15,
                5,
                4.8,
                "0881-0808-11110",
                menuAwal
        );

        restoranSaya.tampilkanInfo();
        restoranSaya.bukaRestoran();
        restoranSaya.tambahMenu("Indomie ayam geprek");
        restoranSaya.rekrutPegawai(2);
        restoranSaya.bukaRestoran();
        restoranSaya.tampilkanInfo();
    }
}
