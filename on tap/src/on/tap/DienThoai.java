/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package on.tap;

/**
 *
 * @author LONG
 */
public class DienThoai extends HangHoa{
    private int gia_sim_ghep;

    public DienThoai(String name, String ma, int gia_nhap, int gia_ban,int gia_sim_ghep) {
        super(name, ma, gia_nhap, gia_ban);
        this.gia_sim_ghep=gia_sim_ghep;
    }

    public int getGia_sim_ghep() {
        return gia_sim_ghep;
    }

    public void setGia_sim_ghep(int gia_sim_ghep) {
        this.gia_sim_ghep = gia_sim_ghep;
    }

    @Override
    float getProfit() {
        return (gia_ban-gia_nhap)*(1-THUONG_BAN_HANG)-gia_sim_ghep;
    }

    @Override
    void inThongTin() {
        System.out.println("Thong tin dien thoai:");
        System.out.println("Ten: " +name);
        System.out.println("Ma: "+ ma);
        System.out.println("Gia nhap:"+ gia_nhap);
        System.out.println("Gia ban: "+ gia_ban);
        System.out.println("Gia sim ghep: "+ gia_sim_ghep);
    }
    
}
