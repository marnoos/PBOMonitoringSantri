/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public abstract class EntitasPesantren {
    //terapkan enkapsulasi 
    private String id;
    private String nama;
    
    public EntitasPesantren(String id, String nama){
        this.id=id;
        this.nama=nama;
    }
    
    //setter getter
    public String getId(){
        return id;
    }
    
    public String getNama(){
        return nama;
    }
    
    public void setId(String id){
        this.id=id;
    }
    
    public void setNama(String nama){
        this.nama=nama;
    }
    
    //metode abstrak....
    public  abstract void cetakKartuInformasi();
    
}
