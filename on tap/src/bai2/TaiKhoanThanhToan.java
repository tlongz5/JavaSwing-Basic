/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 *
 * @author LONG
 */
public class TaiKhoanThanhToan extends TaiKhoan{
    private String loaiThe;
    private int soLuongGD;
    public TaiKhoanThanhToan(int soDu, String ma, String name,String loaiThe,int soLuongGD) {
        super(soDu, ma, name);
        this.loaiThe=loaiThe;
        this.soLuongGD=soLuongGD;
    }

    public String getLoaiThe() {
        return loaiThe;
    }

    public void setLoaiThe(String loaiThe) {
        this.loaiThe = loaiThe;
    }

    public int getSoLuongGD() {
        return soLuongGD;
    }

    public void setSoLuongGD(int soLuongGD) {
        this.soLuongGD = soLuongGD;
    }

    @Override
    void inThongTin() {
        System.out.println(super.toString());
        System.out.println("\n Loai The: "+loaiThe+"\nSo luong Giao dich: "+soLuongGD);
    }
    
}
