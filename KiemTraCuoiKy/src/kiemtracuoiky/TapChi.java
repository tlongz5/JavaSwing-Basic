/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kiemtracuoiky;

/**
 *
 * @author LONG
 */
public class TapChi extends AnPham{
    private int soPH,thangXB;

    public TapChi(String ma, String tieuDe, String nxb,int soPH,int thangXB) {
        super(ma, tieuDe, nxb);
        this.soPH=soPH;
        this.thangXB=thangXB;
    }

    @Override
    public String toString() {
        return "Tạp chí: "+super.toString()+" - Số phát hành: "+soPH+" - Tháng xuất bản: "+thangXB+"\n";
    }
    
    

    @Override
    void inThongTin() {
        System.out.printf(toString());
    }
    
}
