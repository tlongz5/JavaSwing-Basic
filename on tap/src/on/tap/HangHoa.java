/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package on.tap;

/**
 *
 * @author LONG
 */
abstract public class HangHoa {
    protected String name,ma;
    protected int gia_nhap,gia_ban;
    protected float THUONG_BAN_HANG;

    public HangHoa(String name, String ma, int gia_nhap, int gia_ban) {
        this.name = name;
        this.ma = ma;
        this.gia_nhap = gia_nhap;
        this.gia_ban = gia_ban;
        this.THUONG_BAN_HANG=0.2f;
    }
    
abstract float getProfit();
abstract void inThongTin();
    
}
