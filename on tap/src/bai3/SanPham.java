/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author LONG
 */
abstract public class SanPham {
    protected int gia;
    protected String ma,name;

    public SanPham(int gia, String ma, String name) {
        this.gia = gia;
        this.ma = ma;
        this.name = name;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Ma san pham: "+ma+",Ten san pham: "+name+",Gia: "+gia;
    }
    abstract public void inThongTin();
    
}
