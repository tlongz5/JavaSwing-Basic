/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kiemtracuoiky;

/**
 *
 * @author LONG
 */
public abstract class AnPham {
    protected String ma,tieuDe,nxb;

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public String getNxb() {
        return nxb;
    }

    public void setNxb(String nxb) {
        this.nxb = nxb;
    }

    public AnPham(String ma, String tieuDe, String nxb) {
        this.ma = ma;
        this.tieuDe = tieuDe;
        this.nxb = nxb;
    }

    @Override
    public String toString() {
        return "Mã số: "+ma+" - Tiêu đề: "+tieuDe+" - Nhà xuất bản: "+nxb;
    }
    abstract void inThongTin();
    
}
