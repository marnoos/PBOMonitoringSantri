/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.DataController;
import java.util.Scanner;
import model.Santri;

public class AppView {
    private DataController controller =new DataController();
    private Scanner scanner =new Scanner(System.in);
    
    public void jalankanMenu(){
        boolean berjalan=true;
        while (berjalan){
            System.out.println("mmonitoring pelanggaran");
            System.out.println("1. catat pelanggaran baru");
            System.out.println("2. lihat rekap data");
            System.out.println("3. keluar ");
            System.out.println(" pilih menu");
            
            String pilihan = scanner.nextLine();
            
            switch(pilihan){
                case "1":
                    menuInputPelanggaran();
                    break;
                case "2":
                    controller.bacaDataRekap();
                    break;
                case "3":
                    System.out.println("sistem ditutup");
                    berjalan=false;
                    break;
                default:
                    System.out.println("tidak ada pilihann");
               
            }
        }
    }
    
    private void menuInputPelanggaran(){
        try{
            System.out.print("Masukkan NIS Santri = ");
            String nis =scanner.nextLine();
            System.out.println("Nama Santri = ");
            String nama= scanner.nextLine();
            
            Santri santri = new Santri(nis, nama, 0);
            
            System.out.println("Kategori pelanggaran (ringan/sedang/berat): ");
            String kategori =scanner.nextLine();
            
            santri.tambahPelanggaran(kategori);
            
            System.out.println("\n Data yang akan disimpan");
            santri.cetakKartuInformasi();
            
            controller.simpanData(santri);
            
        }catch(Exception e){
            System.err.println("Terjadi kesalahan" + e.getMessage());
        }
    }
    
}
