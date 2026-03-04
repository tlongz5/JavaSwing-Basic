/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 *
 * @author LONG
 */
public class DoUong extends MatHang{
    private Boolean isHot;

    public DoUong(int so_luong, int gia, String name, String ma_hang, boolean isHot) {
        super(so_luong, gia, name, ma_hang);
        this.isHot= isHot;
    }
    

    @Override
    float getGiaInMenu() {
        return ((float) gia/TY_LE_GIA_VON);
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin ve do uong:");
        System.out.println("Ten: "+ name);
        System.out.println("Ma hang: "+ma_hang);
        System.out.println("So luong:" + so_luong);
        System.out.println("Gia von: "+ gia);
        System.out.println("Gia tren menu: "+ getGiaInMenu());
        System.out.println("Co nong khong: "+ (isHot==true? "Yes":"No"));
    }
}
