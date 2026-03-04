/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 *
 * @author LONG
 */
abstract public class TaiKhoan {
    protected int soDu;
    protected String ma,name;

    public TaiKhoan(int soDu, String ma, String name) {
        this.soDu = soDu;
        this.ma = ma;
        this.name = name;
    }

    
    public int getSoDu() {
        return soDu;
    }

    public void setSoDu(int soDu) {
        this.soDu = soDu;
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

    @Override
    public String toString() {
        return "Ma TK: "+ ma + "\nTen chu TK: "+name + "\nSo du: "+soDu;
    }
    abstract void inThongTin();
}
