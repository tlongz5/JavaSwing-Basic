/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap;

/**
 *
 * @author LONG
 */
abstract public class CanBo {
    protected String name,gioi_tinh,dia_chi;
    protected int luongCB,nam_sinh;
    protected float hsl;

    public CanBo(String name, String gioi_tinh, String dia_chi, float hsl, int nam_sinh) {
        this.name = name;
        this.gioi_tinh = gioi_tinh;
        this.dia_chi = dia_chi;
        this.hsl = hsl;
        this.nam_sinh = nam_sinh;
        this.luongCB=2000000;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGioi_tinh() {
        return gioi_tinh;
    }

    public void setGioi_tinh(String gioi_tinh) {
        this.gioi_tinh = gioi_tinh;
    }

    public String getDia_chi() {
        return dia_chi;
    }

    public void setDia_chi(String dia_chi) {
        this.dia_chi = dia_chi;
    }

    public int getLuongCB() {
        return luongCB;
    }

    public void setLuongCB(int luongCB) {
        this.luongCB = luongCB;
    }

    public int getNam_sinh() {
        return nam_sinh;
    }

    public void setNam_sinh(int nam_sinh) {
        this.nam_sinh = nam_sinh;
    }

    public float getHsl() {
        return hsl;
    }

    public void setHsl(float hsl) {
        this.hsl = hsl;
    }
    
    abstract float getLuong();
    abstract void inThongTin();
    
    
}
