/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SinhVien;

/**
 *
 * @author LONG
 */
public class SinhVienChuyenNganh extends SinhVien{
    private int nam_nhap_hoc;
    private String nganh_hoc;
    
    public SinhVienChuyenNganh(String ma, String name, float diemTB,int nam_nhap_hoc,String nganh_hoc) {
        super(ma, name, diemTB);
        this.nam_nhap_hoc=nam_nhap_hoc;
        this.nganh_hoc=nganh_hoc;
    }

    public void inThongTin() {
        super.inThongTin();
        System.out.println("\nnganh hoc: "+ nganh_hoc +"\nNam nhap hoc: "+nam_nhap_hoc);
    }
    
}
