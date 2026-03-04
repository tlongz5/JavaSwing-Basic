/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

/**
 *
 * @author LONG
 */
public class MonAn extends MatHang {
    private Boolean canTD;
    public MonAn(String name, String ma, String so_luong, float gia_von,Boolean canTD) {
        super(name, ma, so_luong, gia_von);
        this.canTD = canTD;
    }

    public Boolean getCanTD() {
        return canTD;
    }

    public void setCanTD(Boolean canTD) {
        this.canTD = canTD;
    }

    @Override
    public String toString() {
        return "Do Uong: "+super.toString()+" - Cần trình diễn: "+ ((canTD==true)? "true" : "false");
    }

    
    @Override
    void inThongTin() {
        System.out.println(toString());
    }

    @Override
    float getGiaTrenMenu() {
        return gia_von/TY_LE_GIA_VON+200000;
    }
    
}
