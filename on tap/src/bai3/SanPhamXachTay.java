/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author LONG
 */
public class SanPhamXachTay extends SanPham{
    private String nguon_goc,tinh_trang;
    public SanPhamXachTay(int gia, String ma, String name,String nguon_goc,String tinh_trang) {
        super(gia, ma, name);
        this.nguon_goc=nguon_goc;
        this.tinh_trang=tinh_trang;
    }

    public String getNguon_goc() {
        return nguon_goc;
    }

    public void setNguon_goc(String nguon_goc) {
        this.nguon_goc = nguon_goc;
    }

    public String getTinh_trang() {
        return tinh_trang;
    }

    public void setTinh_trang(String tinh_trang) {
        this.tinh_trang = tinh_trang;
    }

    @Override
    public void inThongTin() {
        System.out.printf(super.toString());
        System.out.println(",Nguon goc: "+nguon_goc+",Tinh trang: "+tinh_trang);
    }
}
