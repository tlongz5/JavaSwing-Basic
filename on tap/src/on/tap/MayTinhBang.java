/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package on.tap;

/**
 *
 * @author LONG
 */
public class MayTinhBang extends HangHoa{
    private int kich_thuoc;

    public MayTinhBang(String name, String ma, int gia_nhap, int gia_ban,int kich_thuoc) {
        super(name, ma, gia_nhap, gia_ban);
        this.kich_thuoc=kich_thuoc;
    }

    @Override
    float getProfit() {
        return (gia_ban-gia_nhap)*(1-THUONG_BAN_HANG);
    }

    public int getKich_thuoc() {
        return kich_thuoc;
    }

    public void setKich_thuoc(int kich_thuoc) {
        this.kich_thuoc = kich_thuoc;
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin May tinh bang:");
        System.out.println("Ten: " +name);
        System.out.println("Ma: "+ ma);
        System.out.println("Gia nhap:"+ gia_nhap);
        System.out.println("Gia ban: "+ gia_ban);
        System.out.println("Kich thuoc man hinh: "+ kich_thuoc);
    }
}
