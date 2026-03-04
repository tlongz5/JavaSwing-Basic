/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part2;

/**
 *
 * @author LONG
 */
public class QuanLy extends CanBo{
    private int hsChucVu;
    
    public QuanLy(String name, String namSinh, String gioiTinh, String diaChi, float hsLuong,int hsChucVu) {
        super(name, namSinh, gioiTinh, diaChi, hsLuong);
        this.hsChucVu=hsChucVu;
    }

    public int getHsChucVu() {
        return hsChucVu;
    }

    public void setHsChucVu(int hsChucVu) {
        this.hsChucVu = hsChucVu;
    }


    @Override
    public String toString() {
        return "Quan Ly: "+super.toString()+" - He so Chuc Vu: "+hsChucVu+"\n";
    }

    
    @Override
    void inThongTin() {
        System.out.printf(toString());
    }

    @Override
    float getLuong() {
        return (1+hsChucVu)*LUONG_CO_BAN*hsLuong;
    }
    
}
