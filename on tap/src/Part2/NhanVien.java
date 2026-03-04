/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part2;

/**
 *
 * @author LONG
 */
public class NhanVien extends CanBo{
    private String nganhDT;
    public NhanVien(String name, String namSinh, String gioiTinh, String diaChi, float hsLuong,String nganhDT) {
        super(name, namSinh, gioiTinh, diaChi, hsLuong);
        this.nganhDT=nganhDT;
    }

    public String getNganhDT() {
        return nganhDT;
    }

    public void setNganhDT(String nganhDT) {
        this.nganhDT = nganhDT;
    }

    @Override
    public String toString() {
        return "Nhan Vien: " + super.toString() + " - Nganh Dao Tao: "+ nganhDT+"\n"; 
    }

    
    @Override
    void inThongTin() {
        System.out.printf(toString());
    }

    @Override
    float getLuong() {
        return hsLuong*LUONG_CO_BAN;
    }
    
}
