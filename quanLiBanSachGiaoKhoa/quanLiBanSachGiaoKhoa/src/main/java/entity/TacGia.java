/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.Date;

/**
 *
 * @author Admin
 */
public class TacGia {

    private int maTG ;
    private String tenTacGia;
    private Date ngaySinh;
    private String diaChi; 

    public int getMaTG() {
        return maTG;
    }

    public void setMaTG(int maTG) {
        this.maTG = maTG;
    }

    public String getTenTacGia() {
        return tenTacGia;
    }

    public void setTenTacGia(String tenTacGia) {
        this.tenTacGia = tenTacGia;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public TacGia(int maTG, String tenTacGia, Date ngaySinh, String diaChi) {
        this.maTG = maTG;
        this.tenTacGia = tenTacGia;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public TacGia() {
    }
    
}
