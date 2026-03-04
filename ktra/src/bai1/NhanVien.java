/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai1;

/**
 *
 * @author LONG
 */
abstract public class NhanVien {
    protected int so_gio,luong_gio,tham_nien;
    protected String name,que;

    public NhanVien(int so_gio, String name, int tham_nien, String que) {
        this.so_gio = so_gio;
        this.name = name;
        this.tham_nien = tham_nien;
        this.que = que;
        this.luong_gio = 100000;
    }

    public int getSo_gio() {
        return so_gio;
    }

    public void setSo_gio(int so_gio) {
        this.so_gio = so_gio;
    }

    public int getLuong_gio() {
        return luong_gio;
    }

    public void setLuong_gio(int luong_gio) {
        this.luong_gio = luong_gio;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTham_nien() {
        return tham_nien;
    }

    public void setTham_nien(int tham_nien) {
        this.tham_nien = tham_nien;
    }

    public String getQue() {
        return que;
    }

    public void setQue(String que) {
        this.que = que;
    }
    
    abstract int getLuong();
    abstract void inThongTin();
}
