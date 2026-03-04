/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap;

/**
 *
 * @author LONG
 */
public class QuanLi extends CanBo{
    private int hsChucVu;

    public QuanLi(String name, String gioi_tinh, String dia_chi, float hsl, int nam_sinh,int hsChucVu) {
        super(name, gioi_tinh, dia_chi, hsl, nam_sinh);
        this.hsChucVu=hsChucVu;
    }

    public int getHsChucVu() {
        return hsChucVu;
    }

    public void setHsChucVu(int hsChucVu) {
        this.hsChucVu = hsChucVu;
    }
    
    @Override
    float getLuong() {
        return hsl *luongCB*(1+hsChucVu);
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin Quan li:");
        System.out.println("ho ten: " + name);
        System.out.println("nam sinh:" + nam_sinh);
        System.out.println("Gioi tinh: "+ gioi_tinh);
        System.out.println("Dia chỉ: "+dia_chi);
        System.out.println("he so luong: "+ hsl);
        System.out.println("He so chuc vu: "+ hsChucVu);
    }
    
}
