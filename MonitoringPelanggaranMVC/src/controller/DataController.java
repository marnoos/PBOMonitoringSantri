/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import model.Santri;

public class DataController {
    private final String NAMA_FILE="data_pelanggaran_santri.txt";
    
    //exception
    public void simpanData(Santri santri){
        try (BufferedWriter writer=new BufferedWriter(new FileWriter(NAMA_FILE, true))){
            writer.write(santri.formatPenyimpananTxt());
            writer.newLine();
            System.out.println("Sukses data pelanggaran disimpan");
        } catch(IOException e){
            System.err.println("Gagal terjadi kesalahan saat menyimpan" +e.getMessage());
        }
    }
    
    //exception 
    public void bacaDataRekap(){
        File file =new File(NAMA_FILE);
        if (!file.exists()){
            System.out.println("belum ada data yang tersimpan");
            return;
        }
        try (BufferedReader reader=new BufferedReader(new FileReader(file))){
            String baris;
            System.out.println("\n REKAP POIN PELANGGARAN SANTRI");
            System.out.println("NIS\t| Nama\t\t | Total POIN");
            
            while((baris=reader.readLine()) !=null){
                String[] data=baris.split(",");
                if (data.length == 3){
                System.out.println(data[0] + "\t| " +data [1]+ "\t| "+ data[2]);
            }
            }
            
        } catch (Exception e) {
            System.err.println("Gagal tidak bisa membaca file" + e.getMessage());
        }
    }
}
