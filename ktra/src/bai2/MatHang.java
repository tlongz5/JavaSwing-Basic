/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 
 * @author LONG
 */
abstract public class MatHang {
    protected int so_luong,gia;
    protected float TY_LE_GIA_VON;
    protected String name,ma_hang;

    public MatHang(int so_luong, int gia, String name, String ma_hang) {
        this.so_luong = so_luong;
        this.gia = gia;
        this.name = name;
        this.ma_hang = ma_hang;
        this.TY_LE_GIA_VON=0.4f;
    }

    public int getSo_luong() {
        return so_luong;
    }

    public void setSo_luong(int so_luong) {
        this.so_luong = so_luong;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }

    public float getTY_LE_GIA_VON() {
        return TY_LE_GIA_VON;
    }

    public void setTY_LE_GIA_VON(float TY_LE_GIA_VON) {
        this.TY_LE_GIA_VON = TY_LE_GIA_VON;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMa_hang() {
        return ma_hang;
    }

    public void setMa_hang(String ma_hang) {
        this.ma_hang = ma_hang;
    }
    
    abstract float getGiaInMenu();
    abstract void inThongTin();
}
