/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part2;

/**
 *
 * @author LONG
 */
public abstract class CanBo {
    protected String name,namSinh,gioiTinh,diaChi;
    protected float hsLuong;
    protected int LUONG_CO_BAN;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(String namSinh) {
        this.namSinh = namSinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public float getHsLuong() {
        return hsLuong;
    }

    public void setHsLuong(float hsLuong) {
        this.hsLuong = hsLuong;
    }


    public CanBo(String name, String namSinh, String gioiTinh, String diaChi, float hsLuong) {
        this.name = name;
        this.namSinh = namSinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.hsLuong = hsLuong;
        this.LUONG_CO_BAN=2000000;
    }

    @Override
    public String toString() {
        return "Ho ten: "+ name+" - Nam sinh: "+ namSinh+" - Gioi tinh: "+gioiTinh+" - Dia chi: "+diaChi+" - He so Luong: "+hsLuong;
    }
    
    abstract void inThongTin();
    abstract float getLuong();
    
    
}
