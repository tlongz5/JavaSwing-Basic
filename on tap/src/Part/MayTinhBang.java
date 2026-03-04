/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part;

/**
 *
 * @author LONG
 */
public class MayTinhBang extends HangHoa{
    private int kichThuoc;
    public MayTinhBang(String name, String ma, float giaNhap, float giaBan,int kichThuoc) {
        super(name, ma, giaNhap, giaBan);
        this.kichThuoc=kichThuoc;
    }

    public int getKichThuoc() {
        return kichThuoc;
    }

    public void setKichThuoc(int kichThuoc) {
        this.kichThuoc = kichThuoc;
    }

    @Override
    void inThongTin() {
        System.out.printf(super.toString());
        System.out.println(", Kich Thuoc: "+kichThuoc);
    }

    @Override
    float getLoiNhuan() {
        return (giaBan-giaNhap)*(1-THUONG_BAN_HANG);
    }
    
}
