/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part;

/**
 *
 * @author LONG
 */
public class DienThoai extends HangHoa{
    private float giaSim;

    public DienThoai(String name, String ma, float giaNhap, float giaBan,float giaSim) {
        super(name, ma, giaNhap, giaBan);
        this.giaSim=giaSim;
    }

    public float getGiaSim() {
        return giaSim;
    }

    public void setGiaSim(float giaSim) {
        this.giaSim = giaSim;
    }

    @Override
    void inThongTin() {
        System.out.printf(super.toString());
        System.out.println(", Gia sim: "+ giaSim);
    }

    @Override
    float getLoiNhuan() {
        return (giaBan-giaNhap)*(1-THUONG_BAN_HANG)-giaSim;
    } 
}
