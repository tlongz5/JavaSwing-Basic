/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai1;

/**
 *
 * @author LONG
 */
public class NhanVienBep extends NhanVien{
    private Boolean isBepTruong;
    private int thuong_chuc_vu;
    public NhanVienBep(int so_gio, String name, int tham_nien, String que, Boolean isBepTruong,int thuong) {
        super(so_gio, name, tham_nien, que);
        this.isBepTruong=isBepTruong;
        if(isBepTruong) thuong_chuc_vu = thuong;
    }

    @Override
    int getLuong() {
        if(isBepTruong) return super.so_gio* super.luong_gio + thuong_chuc_vu;
        return super.so_gio* super.luong_gio;
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin nhan vien Bep: ");
        System.out.println("Ho ten: " + name);
        System.out.println("Tham nien: " + tham_nien + "nam");
        System.out.println("Que quan: "+ que);
        System.out.println("So gio lam viec" + so_gio);
        System.out.println("Luong: "+ getLuong()+"d");
        System.out.println("Nhan vien co phai bep truong: "+ (isBepTruong==true? "co":"khong"));
    }
    
}
