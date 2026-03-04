/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SinhVien;

/**
 *
 * @author LONG
 */
public class SinhVienTraoDoi extends SinhVien{
    private int thoi_gian_td;
    private String truong;

    public SinhVienTraoDoi(String ma, String name, float diemTB,String truong,int thoi_gian_td) {
        super(ma, name, diemTB);
        this.truong=truong;
        this.thoi_gian_td=thoi_gian_td;
    }
    
    public void inThongTin() {
        super.inThongTin();
        System.out.println("\nTruong trao doi: "+ truong + "\nThoi gian Trao Doi: "+ thoi_gian_td);
    }
}
