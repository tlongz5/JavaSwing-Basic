/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap;

/**
 *
 * @author LONG
 */
public class NhanVien extends CanBo{
    private String nganh;

    public NhanVien(String name, String gioi_tinh, String dia_chi, float hsl, int nam_sinh, String nganh) {
        super(name, gioi_tinh, dia_chi, hsl, nam_sinh);
        this.nganh=nganh;
    }

    public String getNganh() {
        return nganh;
    }

    public void setNganh(String nganh) {
        this.nganh = nganh;
    }

    @Override
    float getLuong() {
        return hsl*luongCB;
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin Nhan vien:");
        System.out.println("ho ten: " + name);
        System.out.println("nam sinh:" + nam_sinh);
        System.out.println("Gioi tinh: "+ gioi_tinh);
        System.out.println("Dia chỉ: "+dia_chi);
        System.out.println("he so luong: "+ hsl);
        System.out.println("Nganh dao tao: "+ nganh);
    }
    
}
