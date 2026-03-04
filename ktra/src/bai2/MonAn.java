/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 *
 * @author LONG
 */
public class MonAn extends MatHang{
    private Boolean canTD;

    public MonAn(int so_luong, int gia, String name, String ma_hang,Boolean canTD) {
        super(so_luong, gia, name, ma_hang);
        this.canTD=canTD;
    }
    

    @Override
    float getGiaInMenu() {
        return ((float) gia/TY_LE_GIA_VON+200000);
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin ve mon an:");
        System.out.println("Ten: "+ name);
        System.out.println("Ma hang: "+ma_hang);
        System.out.println("So luong:" + so_luong);
        System.out.println("Gia von: "+ gia);
        System.out.println("Gia tren menu: "+ getGiaInMenu());
        System.out.println("Can trinh dien: "+ (canTD==true? "Yes":"No"));
    }
    
}
