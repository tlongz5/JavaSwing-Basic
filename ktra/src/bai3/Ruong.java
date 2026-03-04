/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author LONG
 */
abstract public class Ruong {
    protected String ma,name,loai_cay;
    protected int DIEN_TICH_MAX;

    public Ruong(String ma, String name, String loai_cay) {
        this.ma = ma;
        this.name = name;
        this.loai_cay = loai_cay;
        this.DIEN_TICH_MAX = 100;
    }
    
    abstract float getDienTich();
    abstract void inThongTin();
    
}
