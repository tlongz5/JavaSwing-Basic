/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 *
 * @author LONG
 */
public class TaiKhoanTietKiem extends TaiKhoan{
    private float laiSuat;
    private int kyHan;

    public TaiKhoanTietKiem(int soDu, String ma, String name,float laiSuat,int kyHan) {
        super(soDu, ma, name);
        this.kyHan=kyHan;
        this.laiSuat=laiSuat;
    }

    public float getLaiSuat() {
        return laiSuat;
    }

    public void setLaiSuat(float laiSuat) {
        this.laiSuat = laiSuat;
    }

    public int getKyHan() {
        return kyHan;
    }

    public void setKyHan(int kyHan) {
        this.kyHan = kyHan;
    }

    @Override
    void inThongTin() {
        System.out.println(super.toString());
        System.out.println("\nLai suat: "+ laiSuat+"\nKi han: "+kyHan);
    }

}
