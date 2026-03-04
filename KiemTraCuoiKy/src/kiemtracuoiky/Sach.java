/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kiemtracuoiky;

/**
 *
 * @author LONG
 */
public class Sach extends AnPham{
    private String author,theLoai;

    public Sach(String ma, String tieuDe, String nxb,String author,String theLoai) {
        super(ma, tieuDe, nxb);
        this.author=author;
        this.theLoai=theLoai;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    @Override
    public String toString() {
        return "Sach: "+super.toString()+" - Tên tác giả: "+author+" - Thể loại: "+theLoai+"\n";
    }

    
    @Override
    void inThongTin() {
        System.out.printf(toString());
    }
    
}
