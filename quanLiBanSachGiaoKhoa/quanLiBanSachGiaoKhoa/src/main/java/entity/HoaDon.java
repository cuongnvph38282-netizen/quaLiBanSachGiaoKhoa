/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.Date;

/**
 *
 * @author kaminh
 */
public class HoaDon {
     private int maHD;
    private int maNV;
    private int maKH;
    private Integer maPGG;
    private Date ngayLap;
    private int trangThai;
    
    private String tenKH;
    private Double tongTien;

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public Double getTongTien() {
        return tongTien;
    }

    public void setTongTien(Double tongTien) {
        this.tongTien = tongTien;
    }
    
    

    public HoaDon(int maHD, int maNV, int maKH, Integer maPGG, Date ngayLap, int trangThai) {
        this.maHD = maHD;
        this.maNV = maNV;
        this.maKH = maKH;
        this.maPGG = maPGG;
        this.ngayLap = ngayLap;
        this.trangThai = trangThai;
    }

    public HoaDon() {
    }

    public HoaDon(int maNV, int maKH, Integer maPGG, Date ngayLap, int trangThai) {
        this.maNV = maNV;
        this.maKH = maKH;
        this.maPGG = maPGG;
        this.ngayLap = ngayLap;
        this.trangThai = trangThai;
    }

    public int getMaHD() {
        return maHD;
    }

    public void setMaHD(int maHD) {
        this.maHD = maHD;
    }

    public int getMaNV() {
        return maNV;
    }

    public void setMaNV(int maNV) {
        this.maNV = maNV;
    }

    public int getMaKH() {
        return maKH;
    }

    public void setMaKH(int maKH) {
        this.maKH = maKH;
    }

    public Integer getMaPGG() {
        return maPGG;
    }

    public void setMaPGG(Integer maPGG) {
        this.maPGG = maPGG;
    }

    public Date getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(Date ngayLap) {
        this.ngayLap = ngayLap;
    }

    public int getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(int trangThai) {
        this.trangThai = trangThai;
    }

    
    
    
}
