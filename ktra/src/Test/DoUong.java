/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

/**
 *
 * @author LONG
 */
public class DoUong extends MatHang{
    private Boolean checkHot;
    public DoUong(String name, String ma, String so_luong, float gia_von, Boolean checkHot) {
        super(name, ma, so_luong, gia_von);
        this.checkHot=checkHot;
    }

    public Boolean getCheckHot() {
        return checkHot;
    }

    public void setCheckHot(Boolean checkHot) {
        this.checkHot = checkHot;
    }

    @Override
    void inThongTin() {
        System.out.println("Do Uong: "+ super.toString()+" - Có nóng không: "+ ((checkHot==true)?"Có":"Không"));
    }

    @Override
    float getGiaTrenMenu() {
        return gia_von/TY_LE_GIA_VON;
    }
    
}
