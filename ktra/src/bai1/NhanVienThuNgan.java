/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai1;

/**
 *
 * @author LONG
 */
public class NhanVienThuNgan extends NhanVien{
    private Boolean isBietNgoaiNgu;
    
    public NhanVienThuNgan(int so_gio, String name, int tham_nien, String que,Boolean isBietNgoaiNgu) {
        super(so_gio, name, tham_nien, que);
        this.isBietNgoaiNgu = isBietNgoaiNgu;
    }

    @Override
    int getLuong() {
        return so_gio*luong_gio;
    }
    
    @Override
    void inThongTin() {
        System.out.println("Thong tin nhan vien Thu Ngan: ");
        System.out.println("Ho ten: " + name);
        System.out.println("Tham nien: " + tham_nien + "nam");
        System.out.println("Que quan: "+ que);
        System.out.println("So gio lam viec" + so_gio);
        System.out.println("Luong: "+ getLuong()+"d");
        System.out.println("Nhan vien co biet ngoai ngu khong: "+ (isBietNgoaiNgu==true? "co":"khong"));
    }
    
}
