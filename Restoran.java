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

public class Restoran {
    private String namaRestoran;
    private String alamat;
    private int tahunBerdiri;
    private String jenisMasakan;
    private int jumlahMeja;
    private boolean sedangBuka;
    private double rating;
    private int jumlahPegawai;
    private ArrayList<String> daftarMenu;
    private String nomorTelepon;

    public Restoran(String namaRestoran, String alamat, int tahunBerdiri, String jenisMasakan,
                    int jumlahMeja, int jumlahPegawai, double rating, String nomorTelepon,
                    ArrayList<String> menuAwal) {
        this.namaRestoran = namaRestoran;
        this.alamat = alamat;
        this.tahunBerdiri = tahunBerdiri;
        this.jenisMasakan = jenisMasakan;
        this.jumlahMeja = jumlahMeja;
        this.jumlahPegawai = jumlahPegawai;
        this.rating = rating;
        this.nomorTelepon = nomorTelepon;
        this.daftarMenu = menuAwal;
        this.sedangBuka = false;
    }

    public void tampilkanInfo() {
        System.out.println("\n--- Informasi Restoran SBB ---");
        System.out.println("Nama         : " + this.namaRestoran);
        System.out.println("Alamat       : " + this.alamat);
        System.out.println("Berdiri Sejak: " + this.tahunBerdiri);
        System.out.println("Jenis Masakan: " + this.jenisMasakan);
        System.out.println("Jumlah Meja  : " + this.jumlahMeja);
        System.out.println("Jumlah Pegawai: " + this.jumlahPegawai);
        System.out.println("Rating       : " + this.rating);
        System.out.println("Telepon      : " + this.nomorTelepon);
        String status = this.sedangBuka ? "Buka" : "Tutup";
        System.out.println("Status       : " + status);
        System.out.println("Daftar Menu  : " + this.daftarMenu.toString());
    }

    public void bukaRestoran() {
        this.sedangBuka = true;
    }

    public void tutupRestoran() {
        this.sedangBuka = false;
    }

    public void tambahMenu(String menuBaru) {
        this.daftarMenu.add(menuBaru);
    }

    public void rekrutPegawai(int jumlahBaru) {
        this.jumlahPegawai += jumlahBaru;
    }
}
