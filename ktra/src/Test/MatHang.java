/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

/**
 *
 * @author LONG
 */
public abstract class MatHang {
    protected String name,ma,so_luong;
    protected float gia_von,TY_LE_GIA_VON;

    public MatHang(String name, String ma, String so_luong, float gia_von) {
        this.name = name;
        this.ma = ma;
        this.so_luong = so_luong;
        this.gia_von = gia_von;
        this.TY_LE_GIA_VON = 0.4f;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getSo_luong() {
        return so_luong;
    }

    public void setSo_luong(String so_luong) {
        this.so_luong = so_luong;
    }

    public float getGia_von() {
        return gia_von;
    }

    public void setGia_von(float gia_von) {
        this.gia_von = gia_von;
    }

    @Override
    public String toString() {
        return "Tên Mặt Hàng: "+name+" - Mã Hàng: "+ma+" - Số Lượng: "+so_luong+" - Giá Vốn: "+gia_von;
    }

   abstract void inThongTin();
   abstract float getGiaTrenMenu();
    
    
}
