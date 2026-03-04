/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author LONG
 */
public class SanPhamChinhHang extends SanPham{
    private int baoHanh;
    private String nhaSx;
    public SanPhamChinhHang(int gia, String ma, String name,String nhaSx,int baoHanh) {
        super(gia, ma, name);
        this.nhaSx=nhaSx;
        this.baoHanh=baoHanh;
    }

    public int getBaoHanh() {
        return baoHanh;
    }

    public void setBaoHanh(int baoHanh) {
        this.baoHanh = baoHanh;
    }

    public String getNhaSx() {
        return nhaSx;
    }

    public void setNhaSx(String nhaSx) {
        this.nhaSx = nhaSx;
    }

    @Override
    public void inThongTin() {
        System.out.printf(super.toString());
        System.out.println(",Nha san xuat: "+nhaSx+",Bao hanh: "+baoHanh);
    }
    
}
