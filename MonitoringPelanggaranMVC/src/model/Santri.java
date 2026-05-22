/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Santri extends EntitasPesantren implements IPelanggaran{
    private int totalPoinPelanggaran;
    
    public Santri (String id, String nama, int poinAwal){
        super(id, nama);
        this.totalPoinPelanggaran=poinAwal;
    }
    public int getTotalPoin(){return totalPoinPelanggaran;}
    
    //polymorfisme 
    public void tambahPelanggaran(int poin){
        this.totalPoinPelanggaran +=poin;
    }
    
    //poly 
    public void tambahPelanggaran(String kategori){
        if(kategori.equalsIgnoreCase("Ringan")){
            this.totalPoinPelanggaran +=10;
        }else if (kategori.equalsIgnoreCase("sedang")){
            this.totalPoinPelanggaran +=25;
        }else if (kategori.equalsIgnoreCase("berat")){
            this.totalPoinPelanggaran +=50;
        }
    }
    //poly (overriding)
    @Override
    public void cetakKartuInformasi(){
        System.out.println("NIS Santri  : " + getId());
        System.out.println("Nama        : " + getNama());
        System.out.println("Total Point : " + totalPoinPelanggaran);
    }
    
    @Override
    public String formatPenyimpananTxt(){
        return getId()+ "," + getNama() + "," + totalPoinPelanggaran;
    }
    
}
