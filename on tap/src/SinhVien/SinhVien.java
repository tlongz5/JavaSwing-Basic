/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SinhVien;

/**
 *
 * @author LONG
 */
abstract public class SinhVien {
    protected String ma,name;
    protected float diemTB;

    public SinhVien(String ma, String name, float diemTB) {
        this.ma = ma;
        this.name = name;
        this.diemTB = diemTB;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }

    @Override
    public String toString() {
        return "ma Sinh Vien: "+ ma +"\nHo Ten: "+name+"\ndiem TB: "+diemTB;
    }
    
    public void inThongTin(){
        System.out.println(toString());
    };
}
