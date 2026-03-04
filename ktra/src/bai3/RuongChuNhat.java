/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

/**
 *
 * @author LONG
 */
public class RuongChuNhat extends Ruong{
    private float cdai,crong;
    public RuongChuNhat(String ma, String name, String loai_cay,float cdai,float crong) {
        super(ma, name, loai_cay);
        this.cdai=cdai;
        this.crong= crong;
    }

    @Override
    float getDienTich() {
        return cdai*crong;
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin ruong chu nhat :");
        System.out.println("Ma ruong: "+ ma);
        System.out.println("Ten chu ho:"+ name);
        System.out.println("Loai cay trong: "+ loai_cay);
        System.out.println("Do dai chieu dai: "+ cdai);
        System.out.println("Do dai chieu rong: "+ crong);
    }
}
