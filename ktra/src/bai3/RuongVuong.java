/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author LONG
 */
public class RuongVuong extends Ruong{
    private float doDaiCanh;
    public RuongVuong(String ma, String name, String loai_cay,float doDaiCanh) {
        super(ma, name, loai_cay);
        this.doDaiCanh = doDaiCanh;
    }

    public float getDoDaiCanh() {
        return doDaiCanh;
    }

    public void setDoDaiCanh(float doDaiCanh) {
        this.doDaiCanh = doDaiCanh;
    }

    @Override
    float getDienTich() {
        return doDaiCanh* doDaiCanh;
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin ruong vuong :");
        System.out.println("Ma ruong: "+ ma);
        System.out.println("Ten chu ho:"+ name);
        System.out.println("Loai cay trong: "+ loai_cay);
        System.out.println("Do dai canh: "+ doDaiCanh+"\n");
    }
    
}
