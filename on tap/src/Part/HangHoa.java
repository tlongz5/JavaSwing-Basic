/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part;

/**
 *
 * @author LONG
 */
abstract public class HangHoa {
    protected String name,ma;
    protected float giaNhap,giaBan,THUONG_BAN_HANG;

    public HangHoa(String name, String ma, float giaNhap, float giaBan) {
        this.name = name;
        this.ma = ma;
        this.giaNhap = giaNhap;
        this.giaBan = giaBan;
        this.THUONG_BAN_HANG=0.2f;
    }

    @Override
    public String toString() {
        return "Ten Hang: "+name+ ", Ma: "+ma+", Gia nhap: "+giaNhap+", Gia ban: "+giaBan;
    }
    
    
    abstract void inThongTin();
    abstract float getLoiNhuan();
    
}
